# Phân tích bài toán bảo mật OTP bằng Custom Annotation

## Input / Output

### Input
Các hàm giao dịch nhận:
- amount
- toUser
- otp

Ví dụ:
withdraw(double amount, String otp)
transfer(String toUser, double amount, String otp)

---

### Output

Nếu OTP hợp lệ:
- trả về kết quả giao dịch thành công

Nếu OTP null hoặc rỗng:
- ném RuntimeException
- chặn method ngay lập tức

---

# Vấn đề của cách kiểm tra thủ công

Code:

if (!verifyOtp(otp)) {
return "Sai OTP";
}

đang bị:
- lặp lại ở nhiều method
- trộn logic bảo mật với business logic
- khó bảo trì
- dễ quên khi thêm method mới

Đây là:
- Code Duplication
- Code Tangling
- Vi phạm Separation of Concerns

---

# Vì sao Custom Annotation tối ưu hơn Pointcut theo tên hàm?

## Cách cũ (quét theo tên method)

Ví dụ:

execution(* *withdraw(..))
execution(* *transfer(..))

Nhược điểm:
- phụ thuộc vào tên method
- đổi tên hàm sẽ lỗi
- khó mở rộng
- không linh hoạt
- method mới dễ quên cấu hình

---

## Cách dùng Custom Annotation

Ví dụ:

@RequiresOTP

Ưu điểm:
- đánh dấu trực tiếp method cần bảo mật
- rõ ràng về mặt nghiệp vụ
- không phụ thuộc tên method
- dễ mở rộng
- dễ bảo trì
- tránh cấu hình sai

Aspect chỉ cần:
@annotation(RequiresOTP)

=> Method nào có annotation sẽ tự động được bảo vệ.