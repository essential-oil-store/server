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

import util.PropertiesUtil;

public class CorsFilter implements Filter {
    
    private static final String PROPERTIES_FILE = "cors/cors";
    
    private String allowedOrigins;
    private String allowedMethods;
    private String allowedHeaders;
    private String exposedHeaders;
    private boolean allowCredentials;
    private long maxAge;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Load CORS configuration from properties file
        allowedOrigins = PropertiesUtil.getProperty(PROPERTIES_FILE, "cors.allowed.origins", "*");
        allowedMethods = PropertiesUtil.getProperty(PROPERTIES_FILE, "cors.allowed.methods", "GET,POST,PUT,DELETE,OPTIONS,PATCH");
        allowedHeaders = PropertiesUtil.getProperty(PROPERTIES_FILE, "cors.allowed.headers", "Content-Type,Authorization,X-Requested-With");
        exposedHeaders = PropertiesUtil.getProperty(PROPERTIES_FILE, "cors.exposed.headers", "Authorization");
        allowCredentials = Boolean.parseBoolean(PropertiesUtil.getProperty(PROPERTIES_FILE, "cors.allow.credentials", "true"));
        maxAge = Long.parseLong(PropertiesUtil.getProperty(PROPERTIES_FILE, "cors.max.age", "3600"));
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // Get origin from request
        String origin = httpRequest.getHeader("Origin");

        // Set CORS headers
        if (allowedOrigins.equals("*")) {
            // Allow all origins
            if (origin != null) {
                // If credentials are allowed, use the request origin instead of *
                // (browsers don't allow * with credentials)
                httpResponse.setHeader("Access-Control-Allow-Origin", allowCredentials ? origin : "*");
            } else {
                httpResponse.setHeader("Access-Control-Allow-Origin", "*");
            }
        } else if (origin != null && allowedOrigins.contains(origin)) {
            // Allow specific origin
            httpResponse.setHeader("Access-Control-Allow-Origin", origin);
        }

        httpResponse.setHeader("Access-Control-Allow-Methods", allowedMethods);
        httpResponse.setHeader("Access-Control-Allow-Headers", allowedHeaders);
        httpResponse.setHeader("Access-Control-Expose-Headers", exposedHeaders);
        httpResponse.setHeader("Access-Control-Max-Age", String.valueOf(maxAge));

        if (allowCredentials) {
            httpResponse.setHeader("Access-Control-Allow-Credentials", "true");
        }

        // Handle preflight OPTIONS request
        if ("OPTIONS".equalsIgnoreCase(httpRequest.getMethod())) {
            httpResponse.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        // Continue with the filter chain
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // No cleanup needed
    }
}
