package vn.axonactive.onlineexaminationapplication.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.time.Instant;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class APIResponse<T> {
    private int statusCode;
    private boolean success;
    private String timestamp;
    private String message;
    private T data;


    /**
     * Tạo phản hồi thành công với thông tin về mã trạng thái, thông điệp và dữ liệu.
     *
     * @param statusCode Mã trạng thái HTTP (ví dụ: 200, 201, v.v.) cho phản hồi.
     * @param message Thông điệp mô tả cho phản hồi (ví dụ: "Tạo vai trò thành công").
     * @param data Dữ liệu trả về, có thể là bất kỳ loại đối tượng nào.
     * @param <T> Kiểu của đối tượng trả về.
     * @return Đối tượng ApiResponse chứa thông tin về mã trạng thái, thông điệp và dữ liệu.
     */
    public static <T> APIResponse<T> success(int statusCode, String message, T data) {
        return APIResponse.<T>builder()
                .statusCode(statusCode)
                .timestamp(Instant.now().toString())
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    /**
     * Tạo phản hồi thất bại với thông tin về mã trạng thái và thông điệp.
     *
     * @param statusCode Mã trạng thái HTTP (ví dụ: 400, 404, v.v.) cho phản hồi thất bại.
     * @param message Thông điệp mô tả cho phản hồi thất bại (ví dụ: "Không tìm thấy vai trò").
     * @param <T> Kiểu của đối tượng trả về.
     * @param code Mã tự định nghĩa cho lỗi.
     * @return Đối tượng ApiResponse chứa thông tin về mã trạng thái và thông điệp thất bại.
     */
    public static <T> APIResponse<T> fail(int statusCode, String code, String message) {
        return APIResponse.<T>builder()
                .statusCode(statusCode)
                .success(false)
                .timestamp(Instant.now().toString())
                .message(message)
                .build();
    }

    /**
     * Tạo phản hồi thất bại với thông tin về mã trạng thái và thông điệp.
     *
     * @param statusCode Mã trạng thái HTTP (ví dụ: 400, 404, v.v.) cho phản hồi thất bại.
     * @param message Thông điệp mô tả cho phản hồi thất bại (ví dụ: "Không tìm thấy vai trò").
     * @param <T> Kiểu của đối tượng trả về.
     * @return Đối tượng ApiResponse chứa thông tin về mã trạng thái và thông điệp thất bại.
     */
    public static <T> APIResponse<T> fail(int statusCode, String message) {
        return APIResponse.<T>builder()
                .statusCode(statusCode)
                .success(false)
                .timestamp(Instant.now().toString())
                .message(message)
                .build();
    }

    /**
     * Tạo phản hồi thất bại với mã trạng thái, thông điệp và dữ liệu lỗi kèm theo.
     *
     * @param statusCode Mã trạng thái HTTP đại diện cho lỗi.
     * @param message Thông điệp mô tả chi tiết lỗi.
     * @param dataError Dữ liệu lỗi bổ sung, có thể là bất kỳ loại đối tượng nào (T).
     * @param <T> Kiểu của dữ liệu lỗi được bao gồm trong phản hồi.
     * @return Đối tượng ApiResponse chứa mã trạng thái, thông điệp thất bại, và chi tiết lỗi.
     */
    public static <T> APIResponse<T> fail(int statusCode, String message, T dataError) {
        return APIResponse.<T>builder()
                .statusCode(statusCode)
                .success(false)
                .timestamp(Instant.now().toString())
                .message(message)
                .data(dataError)
                .build();
    }
}
