package vn.axonactive.onlineexaminationapplication.service.implement;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.axonactive.onlineexaminationapplication.dto.request.UserRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.UserResponse;
import vn.axonactive.onlineexaminationapplication.entity.User;
import vn.axonactive.onlineexaminationapplication.repository.UserRepository;
import vn.axonactive.onlineexaminationapplication.service.UserService;
import vn.axonactive.onlineexaminationapplication.utils.IDGeneratorUtils;
import vn.axonactive.onlineexaminationapplication.utils.PasswordUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImplement implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserResponse findById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Người dùng không tồn tại với ID: " + id));
        return convertToUserResponse(user);
    }

    @Override
    @Transactional
    public UserResponse createUser(UserRequest userRequest) {
        User user = convertToUser(userRequest);

        String prefix = switch (userRequest.getRole()) {
            case ADMIN -> "AD";
            case TEACHER -> "TE";
            case STUDENT -> "ST";
            default -> throw new IllegalArgumentException("Vai trò không hợp lệ: " + userRequest.getRole());
        };

        user.setId(IDGeneratorUtils.generateId(prefix));
        user.setPassword(PasswordUtils.generatePassword(userRequest.getPassword()));

        user = userRepository.save(user);
        return convertToUserResponse(user);
    }

    @Override
    public UserResponse updateUser(String id, UserRequest userRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Người dùng không tồn tại với ID: " + id));

        user.setUsername(userRequest.getUsername());
        user.setPassword(userRequest.getPassword());
        user.setFullname(userRequest.getFullname());
        user.setGender(userRequest.getGender());
        user.setAddress(userRequest.getAddress());
        user.setPhone(userRequest.getPhone());
        user.setEmail(userRequest.getEmail());
        user.setRole(userRequest.getRole());

        user = userRepository.save(user);
        return convertToUserResponse(user);
    }

    @Override
    public void deleteUser(String id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Người dùng không tồn tại với ID: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();

        if (users.isEmpty()) {
            throw new RuntimeException("Không có người dùng nào trong hệ thống.");
        }

        return users.stream()
                .map(this::convertToUserResponse)
                .collect(Collectors.toList());
    }

    private User convertToUser(UserRequest userRequest) {
        return User.builder()
                .username(userRequest.getUsername())
                .password(userRequest.getPassword())
                .fullname(userRequest.getFullname())
                .gender(userRequest.getGender())
                .address(userRequest.getAddress())
                .phone(userRequest.getPhone())
                .email(userRequest.getEmail())
                .role(userRequest.getRole())
                .build();
    }


    private UserResponse convertToUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullname(user.getFullname())
                .gender(user.getGender())
                .address(user.getAddress())
                .phone(user.getPhone())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}
