# BookStore MVP

Ứng dụng mẫu bán sách dựa trên **SalesPoint Framework** (giống VideoShop – TU Dresden).

## Yêu cầu môi trường

- **JDK 25** (bắt buộc – SalesPoint 11 / parent `st-lab-parent` 6.1.0 biên dịch với Java 25, giống VideoShop)
- Maven 3.9+ (hoặc dùng `./mvnw` có sẵn)
- Internet (tải dependency từ Maven Central + repository SalesPoint)

## Chạy bằng Eclipse

1. **File → Import → Existing Maven Projects** → chọn thư mục `bookstore-main`
2. Đợi Maven download dependencies
3. Mở `bookstore.BookStore` → Run As → Java Application (hoặc Spring Boot App)
4. Mở trình duyệt: http://localhost:8080

## Chạy command line

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

## Tài khoản mặc định

| Username | Password | Role     |
|----------|----------|----------|
| boss     | 123      | BOSS     |
| hans     | 123      | CUSTOMER |
| dextermorgan / earlhickey / mclovinfogell | 123 | CUSTOMER |

## Chức năng MVP

- Xem catalog Hardcover / Paperback
- Tìm kiếm sách theo tên (ô tìm trên menu)
- Chi tiết sách + tồn kho + đánh giá
- Đăng ký / Đăng nhập / Đăng xuất
- Giỏ hàng: thêm, xóa, thanh toán (cần đăng nhập)
- Boss: đơn hàng, kho, danh sách khách

## Lỗi thường gặp

**`release version 25 not supported`**  
→ Cài JDK 25 và trỏ Eclipse/JAVA_HOME tới JDK 25 (giống yêu cầu VideoShop).

**Không tải được SalesPoint**  
→ Kiểm tra internet; repository: `https://www.st.inf.tu-dresden.de/SalesPoint/repository`
