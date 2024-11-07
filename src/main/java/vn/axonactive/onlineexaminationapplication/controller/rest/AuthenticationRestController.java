package vn.axonactive.onlineexaminationapplication.controller.rest;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import vn.axonactive.onlineexaminationapplication.constant.Common;
import vn.axonactive.onlineexaminationapplication.dto.request.AuthenticationRequest;
import vn.axonactive.onlineexaminationapplication.dto.request.IntrospecRequest;
import vn.axonactive.onlineexaminationapplication.dto.request.LogoutRequest;
import vn.axonactive.onlineexaminationapplication.dto.request.RefreshTokenRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.APIResponse;
import vn.axonactive.onlineexaminationapplication.dto.response.AuthenticationResponse;
import vn.axonactive.onlineexaminationapplication.dto.response.IntrospecResponse;
import vn.axonactive.onlineexaminationapplication.exception.AuthenticationNotFoundException;
import vn.axonactive.onlineexaminationapplication.service.AuthenticationService;

@CrossOrigin("*")
@RestController
@Slf4j
@RequestMapping(Common.API_PATH + Common.API_VERSION)
public class AuthenticationRestController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/login")
    public APIResponse<AuthenticationResponse> login(@RequestBody AuthenticationRequest request) {
        try {
            AuthenticationResponse authenticationResponse = authenticationService.login(request);
            return APIResponse.success(HttpStatus.CREATED.value(), "Đăng nhập thành công", authenticationResponse);
        } catch (AuthenticationNotFoundException ex) {
            log.error("Đăng nhập thất bại, lý do={}", ex.getMessage());
            return APIResponse.fail(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
        } catch (Exception ex) {
            log.error("Lỗi không mong muốn trong quá trình đăng nhập, lý do={}", ex.getMessage());
            return APIResponse.fail(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Đã xảy ra lỗi không mong muốn trong quá trình đăng nhập.");
        }
    }

    @PostMapping("/introspect")
    public APIResponse<IntrospecResponse> introspect(@RequestBody IntrospecRequest request) {
        try {
            boolean isValid = authenticationService.introspect(request);
            IntrospecResponse introspecResponse = IntrospecResponse.builder()
                    .valid(isValid)
                    .build();
            String message = isValid ? "Kiểm tra hợp lệ token thành công" : "Kiểm tra hợp lệ token thất bại";
            return APIResponse.success(HttpStatus.CREATED.value(), message, introspecResponse);
        } catch (AuthenticationNotFoundException ex) {
            log.error("Kiểm tra hợp lệ token thất bại, lý do={}", ex.getMessage());
            IntrospecResponse introspecResponse = IntrospecResponse.builder()
                    .valid(false)
                    .build();
            return APIResponse.fail(HttpStatus.BAD_REQUEST.value(), "Kiểm tra hợp lệ token thất bại: " + ex.getMessage());
        } catch (Exception ex) {
            log.error("Lỗi không mong muốn trong quá trình kiểm tra hợp lệ token, lý do={}", ex.getMessage());
            return APIResponse.fail(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Đã xảy ra lỗi không mong muốn trong quá trình kiểm tra hợp lệ token.");
        }
    }

    @PostMapping("/refresh")
    public APIResponse<AuthenticationResponse> refresh(@RequestBody RefreshTokenRequest request) {
        try {
            AuthenticationResponse authenticationResponse = authenticationService.refreshToken(request);
            return APIResponse.success(HttpStatus.CREATED.value(), "Làm mới token thành công", authenticationResponse);
        } catch (AuthenticationNotFoundException ex) {
            log.error("Làm mới token thất bại, lý do={}", ex.getMessage());
            return APIResponse.fail(HttpStatus.BAD_REQUEST.value(), "Làm mới token thất bại: " + ex.getMessage());
        } catch (Exception ex) {
            log.error("Lỗi không mong muốn trong quá trình làm mới token, lý do={}", ex.getMessage());
            return APIResponse.fail(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Đã xảy ra lỗi không mong muốn trong quá trình làm mới token.");
        }
    }

    @PostMapping("/logout")
    public APIResponse<Void> logout(@RequestBody LogoutRequest request) {
        try {
            authenticationService.logout(request);
            return APIResponse.success(HttpStatus.CREATED.value(), "Đăng xuất thành công", null);
        } catch (Exception ex) {
            log.error("Đăng xuất thất bại, lý do={}", ex.getMessage());
            return APIResponse.fail(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Đã xảy ra lỗi không mong muốn trong quá trình đăng xuất.");
        }
    }
}
