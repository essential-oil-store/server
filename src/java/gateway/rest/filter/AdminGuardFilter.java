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

public class AdminGuardFilter implements Filter {
    
    private static final String ADMIN_PATH_PREFIX = "/api/admin/";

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

        // Check if this path requires admin privileges
        if (isProtectedPath(path)) {
            // Get user from request attribute (set by JwtAuthenticationFilter)
            User user = (User) httpRequest.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            if (user == null || user.getRole() == null || !User.ROLE_ADMIN.equals(user.getRole())) {
                // User is not admin, return 403
                httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
                httpResponse.setContentType("application/json");

                ObjectMapper mapper = new ObjectMapper();
                ApiResponse<Object> apiResponse = new ApiResponse<>(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Admin privileges required"
                );
                mapper.writeValue(httpResponse.getOutputStream(), apiResponse);
                return;
            }
        }

        // Continue with the filter chain
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // No cleanup needed
    }

    /**
     * Check if the request path requires admin privileges
     */
    private boolean isProtectedPath(String path) {
        return path != null && path.startsWith(ADMIN_PATH_PREFIX);
    }
}
