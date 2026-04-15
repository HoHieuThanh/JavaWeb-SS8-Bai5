1.Thiết kế Kiến trúc & Logic
Nghiệp vụ	    Giải pháp
tourCode format	@Pattern (built-in)
adultPrice > 0	@Positive
childPrice > 0	@Positive
child ≤ adult	Custom Class-level
startDate ≥ today	@FutureOrPresent
endDate > startDate	Custom Class-level

Annotation sử dụng
Loại	    Annotation
Built-in	@NotBlank, @Pattern, @Positive, @FutureOrPresent
Custom	    @PriceValid, @DateValid

Flow:
User submit form
Controller (@Valid)
Bean Validation chạy
Có lỗi -> BindingResult chứa lỗi
return "create-tour"
Thymeleaf hiển thị lỗi + giữ dữ liệu cũ

3. Kịch bản Test rủi ro
Case 1: Hack mã tour
tourCode = ABC_999
-> Bị chặn bởi @Pattern

Case 2: Giá sai logic
adult = 100
child = 200
-> Bị chặn bởi @PriceValid

Case 3: Ngày ngược
start = 2025-05-10
end = 2025-05-01
-> Bị chặn bởi @DateValid