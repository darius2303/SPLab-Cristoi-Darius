package filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.*;

@Component
public class RequestLoggingFilter implements Filter {

    private final Path logPath = Paths.get("requests.log");

    @Override
    public void init(FilterConfig filterConfig) {}

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;

        String before = "BEFORE " + request.getMethod() + " " + request.getRequestURI();
        append(before);

        try {
            chain.doFilter(req, res);
        } finally {
            String after = "AFTER " + request.getMethod() + " " + request.getRequestURI();
            append(after);
        }
    }

    private void append(String text) {
        try {
            Files.writeString(
                    logPath,
                    text + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException ignored) {}
    }

    @Override
    public void destroy() {}
}
