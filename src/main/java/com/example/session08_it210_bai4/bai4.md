* Phần 1 - Phân tích & Đề xuất đa giải pháp:
- Xác định Input: đối tượng có các trường gồm: name, password, confirmPassword
            output: nếu passửod hợp lệ thì thông báo thành công/ không hợp lệ thì thông báo thất bại
- Đưa ra 2 giải pháp kỹ thuật để giải quyết bài toán này:
+ Giải pháp 1: Xử lý thủ công bên trong Controller hoặc Service (sử dụng if-else).
+ Giải pháp 2: Viết một Custom Validation áp dụng ở Cấp độ Class (Class-Level Annotation) gắn lên trên đầu class DTO.

  * Phần 2 - So sánh & Lựa chọn: Lập bảng so sánh 2 giải pháp trên về các tiêu chí: Số lượng boilerplate code, khả năng tái sử dụng cho các form đổi mật khẩu khác, nguyên tắc Separation of Concerns. Chốt giải pháp tốt nhất.

                           |   Giải pháp 1  | Giải Pháp 2|
Boilerplate code           |  lặp lại nhiều | viết 1 lần dùng nhiều nơi

Tái sử dụng                | không cao      | cao

Separation of Concerns     | phức tạp code  |  tách biệt logic kiểm tra -> code đỡ phức tạp

--> chọn giải pháp 2