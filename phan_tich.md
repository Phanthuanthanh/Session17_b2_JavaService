# Phần 1 - Phân tích logic: Lỗi xác thực hệ thống hàng tồn kho

## 1. Điểm không nhất quán gây lỗi
Trong lớp `JwtAuthenticationFilter`, hệ thống gọi hàm kiểm tra:
```java
tokenProvider.validateToken(jwt, null)