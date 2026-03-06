package gateway.rest.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import gateway.rest.dto.ApiResponse;
import model.User;

public class DeliveryGuardFilter implements Filter {

    private static final String DELIVERY_PATH_PREFIX = "/api/delivery/";

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // No initialization needed
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        String context = httpRequest.getContextPath();
        String contextPath = httpRequest.getRequestURI();
        String path = contextPath.substring(context.length());

        if (path != null && path.startsWith(DELIVERY_PATH_PREFIX)) {
            User user = (User) httpRequest.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);
            if (user == null || user.getRole() == null || !User.ROLE_DELIVERY.equals(user.getRole())) {
                httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
                httpResponse.setContentType("application/json");

                ObjectMapper mapper = new ObjectMapper();
                ApiResponse<Object> apiResponse = new ApiResponse<>(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Delivery privileges required"
                );
                mapper.writeValue(httpResponse.getOutputStream(), apiResponse);
                return;
            }
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // No cleanup needed
    }
}
