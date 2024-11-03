package vn.axonactive.onlineexaminationapplication.exception;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import vn.axonactive.onlineexaminationapplication.dto.response.APIResponse;
import vn.axonactive.onlineexaminationapplication.utils.MessageUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    MessageUtils messageUtils;
    /**
     * Handle validation errors for objects marked with @Valid.
     *
     * @param ex The exception related to validation errors.
     * @return A response containing information about validation errors with a status code of 400 (Bad Request).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIResponse<Map<String, String>>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        // Duyệt qua các lỗi xác thực và thêm vào Map
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        // Tạo ApiResponse.fail với statusCode và lỗi cụ thể
        APIResponse<Map<String, String>> apiResponse = APIResponse.fail(
                HttpStatus.BAD_REQUEST.value(),
                messageUtils.getMessage("validation.failed"), // Thông báo tổng quan về lỗi xác thực
                errors // Chi tiết lỗi dưới dạng Map
        );

        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }



}
