Báo cáo phân tích (I/O) và Thiết kế giải pháp:

1. Input / Output
Input:
- withdrawAmount (kiểu Long hoặc Integer)
- Có thể nhận các giá trị: null, âm, không phải bội số
Output:
- Hợp lệ → cho phép xử lý rút tiền
- Không hợp lệ → trả về lỗi validation (400 + message)

2. Giải pháp
- Không viết if-else trong Controller
- Tạo Custom Annotation: @MultipleOfTenThousand
- Kết hợp với:
   @NotNull
   @Min(50000)
→ Tách logic:
- Annotation built-in → kiểm tra null + min
- Custom annotation → kiểm tra bội số

3. Pseudocode (logic Validator)
   function isValid(value):
   if value == null:
   return true   // để @NotNull xử lý

   if value % 10000 != 0:
   return false

   return true