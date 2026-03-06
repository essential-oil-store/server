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

public class AuthGuardFilter implements Filter {
    
    private static final String[] PROTECTED_PATHS = {
        "/api/auth/me",
        "/api/user/update-info",
        "/api/user/update-avatar",
        "/api/user/change-password",
        "/api/cart",
        "/api/cart/add",
        "/api/cart/update",
        "/api/cart/remove",
        "/api/cart/clear",
        "/api/wishlist",
        "/api/wishlist/add",
        "/api/wishlist/remove",
        "/api/wishlist/clear",
        "/api/wishlist/check",
        "/api/orders",
        "/api/orders/create",
        "/api/orders/detail",
        "/api/orders/update-status"
    };
    private static final String ADMIN_PATH_PREFIX = "/api/admin/";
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

        // Check if this path requires authentication
        if (isProtectedPath(path)) {
            // Get user from request attribute (set by JwtAuthenticationFilter)
            User user = (User) httpRequest.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);
            
            if (user == null) {
                // User is not authenticated, return 401
                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                httpResponse.setContentType("application/json");
                
                ObjectMapper mapper = new ObjectMapper();
                ApiResponse<Object> apiResponse = new ApiResponse<>(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Authentication required"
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
     * Check if the request path requires authentication
     */
    private boolean isProtectedPath(String path) {
        if (path != null && path.startsWith(ADMIN_PATH_PREFIX)) {
            return true;
        }
        if (path != null && path.startsWith(DELIVERY_PATH_PREFIX)) {
            return true;
        }

        for (String protectedPath : PROTECTED_PATHS) {
            if (path.equals(protectedPath)) {
                return true;
            }
        }
        
        return false;
    }
}
