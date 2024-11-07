package vn.axonactive.onlineexaminationapplication.configure;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import vn.axonactive.onlineexaminationapplication.dto.response.APIResponse;

import java.io.IOException;

public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(
            HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException {

        // Đặt status code cho response
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401 Unauthorized
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        // Tạo đối tượng APIResponse để phản hồi
        APIResponse<?> apiResponse = APIResponse.builder()
                .statusCode(HttpStatus.UNAUTHORIZED.value()) // Mã lỗi tùy chỉnh
                .message("You do not have access to this resource.") // Thông báo lỗi tùy chỉnh
                .build();

        // Sử dụng ObjectMapper để ghi JSON vào response
        ObjectMapper objectMapper = new ObjectMapper();
        response.getWriter().write(objectMapper.writeValueAsString(apiResponse));
        response.flushBuffer();
    }
}