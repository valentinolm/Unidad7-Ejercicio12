package com.prog4u7.ejercicio12.filter;

import com.prog4u7.ejercicio12.repository.AplicacionRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
@RequiredArgsConstructor
public class ApiKeyFilter implements Filter {
    private final AplicacionRepository aplicacionRepository;

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String path = req.getRequestURI();

        if (path.endsWith("/api/logs") && req.getMethod().equals("POST")) {
            String apiKey = req.getHeader("X-API-KEY");

            if (apiKey == null || aplicacionRepository.findByApiKey(apiKey).isEmpty()) {
                resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                resp.setContentType("application/json");
                resp.getWriter().write(
                        "{\"title\":\"API Key inválida\",\"status\":401,\"detail\":\"X-API-KEY ausente o inválida\"}"
                );
                return;
            }
        }
        chain.doFilter(request, response);
    }
}
