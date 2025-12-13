package uit.csbu112.sbdemo;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        
        System.out.println("[LogFilter] Request to " + req.getRequestURI());

        // allow login
        if (req.getRequestURI().equals("/login")) {
            chain.doFilter(request, response); // continue filter chain
            return;
        }

        String encryptedToken = req.getHeader("Authorization");
        try {
            String username = CipherHelper.decrypt(encryptedToken, "SUPERSECRET" );
        } catch (Exception e) {
            res.setStatus(403);
            res.getWriter().write("NOT AUTHORIZED");
            return;
        }

        chain.doFilter(request, response); // continue filter chain
    }
}
