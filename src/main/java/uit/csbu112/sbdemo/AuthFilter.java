package uit.csbu112.sbdemo;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        
        System.out.println("[LogFilter] Request to " + req.getRequestURI());


        chain.doFilter(request, response); // continue filter chain
    }
}
