package gateway.rest.filter;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

import exception.AuthenticationException;
import model.User;
import service.auth.me.GetCurrentUserCommand;
import service.auth.me.GetCurrentUserResult;
import service.auth.me.GetCurrentUserService;
import util.JwtTokenUtil;

public class JwtAuthenticationFilter implements Filter {
    
    public static final String USER_ATTRIBUTE = "user";

    @Inject
    private GetCurrentUserService getCurrentUserService;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // No initialization needed
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        try {
            // Try to extract token from Authorization header
            String accessToken = JwtTokenUtil.extractToken(httpRequest);

            // If token exists, verify and get user
            if (accessToken != null && !accessToken.trim().isEmpty()) {
                try {
                    GetCurrentUserResult result = getCurrentUserService.execute(new GetCurrentUserCommand(accessToken));
                    User user = result.getUser();
                    // Attach user to request
                    httpRequest.setAttribute(USER_ATTRIBUTE, user);
                } catch (AuthenticationException e) {
                    // Token is invalid, but don't block the request
                    // Some endpoints might be public
                    // Just don't set user attribute
                } catch (Exception e) {
                    // Other errors, don't block the request
                    // Just don't set user attribute
                }
            }
        } catch (AuthenticationException e) {
            // Invalid format, but don't block the request
            // Some endpoints might be public
            // Just don't set user attribute
        }

        // Continue with the filter chain
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // No cleanup needed
    }
}
