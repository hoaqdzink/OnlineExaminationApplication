package vn.axonactive.onlineexaminationapplication.service;

import vn.axonactive.onlineexaminationapplication.dto.request.UserRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    // Tìm kiếm người dùng theo ID
    UserResponse findById(String id);

    // Tạo mới người dùng
    UserResponse createUser(UserRequest userRequest);

    // Cập nhật thông tin người dùng
    UserResponse updateUser(String id, UserRequest userRequest);

    // Xóa người dùng theo ID
    void deleteUser(String id);

    // Lấy danh sách tất cả người dùng
    List<UserResponse> getAllUsers();

    UserResponse getMyUser();
}
