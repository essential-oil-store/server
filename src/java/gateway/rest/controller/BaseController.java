package gateway.rest.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Enumeration;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import exception.AuthenticationException;
import exception.BusinessException;
import exception.ValidationException;
import gateway.rest.dto.ApiResponse;

public class BaseController extends HttpServlet {
    protected final ObjectMapper mapper = new ObjectMapper();

    /**
     * Reads the request body as JSON and returns the deserialized object.
     * 
     * @param req
     * @param clazz
     * @return Deserialized object of type T
     * @throws IOException
     * @throws ValidationException if JSON is invalid or cannot be mapped to the
     *                             specified class
     */
    protected <T> T input(HttpServletRequest req, Class<T> clazz) throws IOException, ValidationException {
        try {
            return mapper.readValue(req.getInputStream(), clazz);
        } catch (JsonMappingException e) {
            // Extract short error message from Jackson exception
            String errorMessage = extractShortErrorMessage(e);
            throw new ValidationException("Invalid request data: " + errorMessage);
        } catch (JsonProcessingException e) {
            // Handle general JSON processing errors
            throw new ValidationException("Invalid JSON format: " + e.getOriginalMessage());
        }
    }

    /**
     * Parse query parameters from request URL and map to DTO object
     * 
     * @param req   HttpServletRequest
     * @param clazz DTO class to map query parameters to
     * @return DTO object with query parameters mapped
     * @throws ValidationException if query parameters cannot be parsed
     */
    protected <T> T query(HttpServletRequest req, Class<T> clazz) throws ValidationException {
        try {
            // Create instance of DTO
            T dto;
            try {
                dto = clazz.getDeclaredConstructor().newInstance();
            } catch (NoSuchMethodException | InstantiationException | IllegalAccessException
                    | InvocationTargetException e) {
                throw new ValidationException("Cannot instantiate DTO class: " + e.getMessage());
            }

            // Get all parameter names
            Enumeration<String> paramNames = req.getParameterNames();

            // Use reflection to set fields
            while (paramNames.hasMoreElements()) {
                String paramName = paramNames.nextElement();
                String paramValue = req.getParameter(paramName);

                if (paramValue != null && !paramValue.trim().isEmpty()) {
                    try {
                        Field field = clazz.getField(paramName);
                        Class<?> fieldType = field.getType();

                        // Convert string value to appropriate type
                        Object convertedValue = convertStringToType(paramValue, fieldType);
                        field.set(dto, convertedValue);
                    } catch (NoSuchFieldException e) {
                        // Ignore fields that don't exist in DTO
                    } catch (Exception e) {
                        throw new ValidationException(
                                "Invalid value for parameter '" + paramName + "': " + e.getMessage());
                    }
                }
            }

            return dto;
        } catch (Exception e) {
            if (e instanceof ValidationException) {
                throw e;
            }
            throw new ValidationException("Invalid query parameters: " + e.getMessage());
        }
    }

    /**
     * Convert string value to appropriate type
     */
    private Object convertStringToType(String value, Class<?> targetType) throws ValidationException {
        try {
            if (targetType == String.class) {
                return value;
            } else if (targetType == Integer.class || targetType == int.class) {
                return Integer.parseInt(value);
            } else if (targetType == Long.class || targetType == long.class) {
                return Long.parseLong(value);
            } else if (targetType == Double.class || targetType == double.class) {
                return Double.parseDouble(value);
            } else if (targetType == Float.class || targetType == float.class) {
                return Float.parseFloat(value);
            } else if (targetType == Boolean.class || targetType == boolean.class) {
                return Boolean.parseBoolean(value);
            } else if (targetType == BigDecimal.class) {
                return new BigDecimal(value);
            } else {
                // For other types, try to use ObjectMapper
                return mapper.convertValue(value, targetType);
            }
        } catch (Exception e) {
            throw new ValidationException("Cannot convert '" + value + "' to " + targetType.getSimpleName());
        }
    }

    /**
     * Extract short error message from Jackson JsonMappingException
     */
    private String extractShortErrorMessage(JsonMappingException e) {
        String message = e.getOriginalMessage();

        // Extract field name if available
        if (e.getPath() != null && !e.getPath().isEmpty()) {
            String fieldName = e.getPath().get(e.getPath().size() - 1).getFieldName();
            if (fieldName != null) {
                return "Invalid value for field '" + fieldName + "'";
            }
        }

        // Return simplified message
        if (message != null && message.length() > 100) {
            return message.substring(0, 100) + "...";
        }

        return message != null ? message : "Invalid request format";
    }

    protected void success(HttpServletResponse res, int status, String message) throws IOException {
        success(res, status, message, null);
    }

    protected <T> void success(HttpServletResponse res, int status, String message, T data) throws IOException {
        res.setStatus(status);
        res.setContentType("application/json");
        mapper.writeValue(res.getOutputStream(), new ApiResponse<T>(status, message, data));
    }

    protected void error(HttpServletResponse res, Exception e) throws IOException {
        if (e == null) {
            error(res, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unexpected server error");
            return;
        }

        if (e instanceof ValidationException) {
            String message = e.getMessage() != null ? e.getMessage() : "Validation failed";
            error(res, HttpServletResponse.SC_BAD_REQUEST, message);
            return;
        }

        if (e instanceof AuthenticationException) {
            String message = e.getMessage() != null ? e.getMessage() : "Authentication required";
            error(res, HttpServletResponse.SC_UNAUTHORIZED, message);
            return;
        }

        if (e instanceof BusinessException) {
            String message = e.getMessage() != null ? e.getMessage() : "";
            String lower = message.toLowerCase();
            if (lower.contains("not found")) {
                error(res, HttpServletResponse.SC_NOT_FOUND, message);
                return;
            }
            if (lower.contains("already exists") || lower.contains("duplicate")) {
                error(res, HttpServletResponse.SC_CONFLICT, message);
                return;
            }
            error(res, HttpServletResponse.SC_BAD_REQUEST, message);
            return;
        }

        String details = e.getMessage();
        if (details == null || details.trim().isEmpty()) {
            error(res, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unexpected server error");
            return;
        }
        error(res, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unexpected server error: " + details);
    }

    protected void error(HttpServletResponse res, int status, String message) throws IOException {
        res.setStatus(status);
        res.setContentType("application/json");
        mapper.writeValue(res.getOutputStream(), new ApiResponse<>(status, message));
    }
}
