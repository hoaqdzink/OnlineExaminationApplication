package vn.axonactive.onlineexaminationapplication.controller.rest;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import vn.axonactive.onlineexaminationapplication.constant.Common;
import vn.axonactive.onlineexaminationapplication.dto.request.UserRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.APIResponse;
import vn.axonactive.onlineexaminationapplication.dto.response.UserResponse;
import vn.axonactive.onlineexaminationapplication.service.UserService;

import java.util.List;

@Slf4j
@CrossOrigin(origins = "*")
@RestController
@RequestMapping(Common.API_PATH + Common.API_VERSION)
public class UserRestController {
    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public APIResponse<List<UserResponse>> getAllUsers() {
        APIResponse<List<UserResponse>> response = new APIResponse<>();
        try {
            List<UserResponse> userRepository = userService.getAllUsers();
            response = APIResponse.success(HttpStatus.OK.value(), "Danh sách các user",userRepository);
        }catch (Exception e) {
            response = APIResponse.fail(HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage());
        }
        return response;
    }

    @GetMapping("/user/{id}")
    public APIResponse<UserResponse> getUserById(@PathVariable String id) {
        APIResponse<UserResponse> response;
        try {
            UserResponse user = userService.findById(id);
            response = APIResponse.success(HttpStatus.OK.value(), "Thông tin chi tiết user", user);
            log.info("");
        } catch (Exception e) {
            response = APIResponse.fail(HttpStatus.NOT_FOUND.value(), e.getMessage());
        }
        return response;
    }

    @PostMapping("/user")
    public APIResponse<UserResponse> createUser(@RequestBody UserRequest userRequest) {
        APIResponse<UserResponse> response;
        try {
            UserResponse user = userService.createUser(userRequest);
            response = APIResponse.success(HttpStatus.CREATED.value(), "User được tạo thành công", user);
        } catch (Exception e) {
            response = APIResponse.fail(HttpStatus.BAD_REQUEST.value(), e.getMessage());
        }
        return response;
    }

    @PutMapping("/user/{id}")
    public APIResponse<UserResponse> updateUser(@PathVariable String id, @RequestBody UserRequest userRequest) {
        APIResponse<UserResponse> response;
        try {
            UserResponse updatedUser = userService.updateUser(id, userRequest);
            response = APIResponse.success(HttpStatus.OK.value(), "User được cập nhật thành công", updatedUser);
        } catch (Exception e) {
            response = APIResponse.fail(HttpStatus.NOT_FOUND.value(), e.getMessage());
        }
        return response;
    }

    @DeleteMapping("/users/{id}")
    public APIResponse<Void> deleteUserById(@PathVariable String id) {
        APIResponse<Void> response;
        try {
            userService.deleteUser(id);
            response = APIResponse.success(HttpStatus.NO_CONTENT.value(), "User đã được xóa thành công", null);
        } catch (Exception e) {
            response = APIResponse.fail(HttpStatus.NOT_FOUND.value(), e.getMessage());
        }
        return response;
    }
}
