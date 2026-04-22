# Quizcraft - Đồ án quản lý và thi trắc nghiệm

Quizcraft là ứng dụng desktop Java Swing hỗ trợ quản lý câu hỏi trắc nghiệm, tạo đề thi, làm bài, lưu kết quả và thống kê. Dự án được tổ chức theo mô hình BLL/DAL/UI để tách biệt giao diện, nghiệp vụ và truy cập dữ liệu.

## 1. Mục tiêu đồ án

- Xây dựng hệ thống thi trắc nghiệm có giao diện trực quan.
- Hỗ trợ người dùng đăng nhập, làm bài thi và xem kết quả.
- Hỗ trợ quản trị/cán bộ tạo câu hỏi, tạo đề thi, quản lý người dùng và theo dõi thống kê.

## 2. Chức năng chính

- Đăng nhập và xác thực người dùng.
- Quản lý người dùng.
- Quản lý chủ đề (topic) dạng cây cha-con.
- Quản lý câu hỏi, đáp án và mức độ (dễ, trung bình, khó).
- Tạo cấu trúc bài thi và sinh đề thi.
- Làm bài thi trên giao diện desktop.
- Lưu kết quả, lịch sử và thống kê.
- Hỗ trợ import/export dữ liệu đề thi (Excel) và một số thành phần giao diện mở rộng.

## 3. Công nghệ sử dụng

- Ngôn ngữ: Java 20
- Giao diện: Java Swing + FlatLaf
- CSDL: MySQL
- Build tool: Maven
- Thư viện chính:
	- mysql-connector-java
	- flatlaf
	- apache poi, poi-ooxml
	- jcalendar
	- jfreechart
	- log4j-api, log4j-core

## 4. Cấu trúc thư mục

```text
quizcraft/
|- pom.xml
|- src/
|  |- main/
|  |  |- java/quizcraft/
|  |  |  |- UI/   (giao diện)
|  |  |  |- BLL/  (xử lý nghiệp vụ)
|  |  |  |- DAL/  (truy cập CSDL)
|  |  |- resources/
|  |     |- tracnghiem.sql
|  |     |- images/
|  |- test/
|- target/
```

## 5. Kiến trúc hệ thống

- UI: Các màn hình như đăng nhập, trang chủ, quản lý đề thi, làm bài, kết quả, thống kê.
- BLL: Thực hiện quy tắc nghiệp vụ, kiểm tra dữ liệu, xử lý tính điểm, xử lý danh sách.
- DAL: Làm việc trực tiếp với MySQL thông qua JDBC.

Luồng tổng quát: UI -> BLL -> DAL -> MySQL.

## 6. Cơ sở dữ liệu

File khởi tạo CSDL nằm ở:

- src/main/resources/tracnghiem.sql

Một số bảng chính:

- users
- topics
- questions
- answers
- test
- exams
- result
- logs

## 7. Hướng dẫn cài đặt và chạy dự án

### Bước 1: Yêu cầu môi trường

- JDK 20
- Maven 3.8+
- MySQL 8+

### Bước 2: Tạo database

1. Tạo CSDL tên tracnghiem.
2. Import file src/main/resources/tracnghiem.sql vào MySQL.

### Bước 3: Cấu hình kết nối DB

Chỉnh sửa thông tin kết nối trong file:

- src/main/java/quizcraft/DAL/ConnectDatabase.java

Giá trị mặc định trong mã nguồn hiện tại:

- host: localhost:3306
- database: tracnghiem
- username: root
- password: 

Cần đổi password theo máy của bạn trước khi chạy.

### Bước 4: Build dự án

Chạy trong thư mục gốc quizcraft:

```bash
mvn clean package
```

### Bước 5: Chạy ứng dụng

Do pom.xml đang để exec.mainClass là quizcraft.UI.Quizcraft, cách an toàn là chỉ định lớp Main khi chạy:

```bash
mvn exec:java -Dexec.mainClass=quizcraft.UI.Main
```

Hoặc mở project bằng IDE (IntelliJ/NetBeans) và run lớp:

- src/main/java/quizcraft/UI/Main.java

## 8. Tài khoản mẫu trong dữ liệu import

Sau khi import SQL, có sẵn một số tài khoản trong bảng users (dữ liệu mẫu). Bạn có thể đăng nhập bằng dữ liệu này hoặc tạo tài khoản mới trong hệ thống.

Lưu ý: Dữ liệu mẫu có thể chưa đồng bộ về kiểu mã hóa mật khẩu giữa các bản ghi. Nên tạo tài khoản mới để test ổn định luồng đăng nhập.

## 9. Màn hình/chức năng tiêu biểu

- Đăng nhập: SignIn
- Trang chủ: HomeScreen, CenterHome, WestMenu
- Quản lý đề thi: ExamGUI, AddExamGUI, ExamListGUI, ShowExamGUI
- Làm bài: QuizGUI
- Kết quả: ResultGUI
- Quản lý chủ đề: TopicGUI
- Quản lý người dùng: UsersGUI
- Thống kê: StatisticUI

## 10. Hạn chế hiện tại và hướng phát triển

- Một số câu lệnh SQL được nối chuỗi trực tiếp, cần chuyển sang PreparedStatement đồng bộ để tăng bảo mật.
- Nên tách cấu hình DB ra file config/env thay vì hard-code trong mã nguồn.
- Bổ sung unit test cho BLL/DAL.
- Bổ sung CI và tài liệu API/nội bộ cho quá trình bảo trì.

## 11. Phần tôi thực hiện trong dự án

Trong đồ án này, phần tôi tập trung triển khai gồm 3 nhóm chức năng chính:

### 11.1 Quản lý câu hỏi, đáp án và mức độ (Dễ, Trung bình, Khó)

- Xây dựng luồng thêm/sửa/xóa mềm câu hỏi kèm danh sách đáp án.
- Thiết kế cấu trúc dữ liệu câu hỏi có thuộc tính độ khó (`qLevel`) để phục vụ tạo đề theo tỷ lệ mức độ.
- Tổ chức logic nghiệp vụ ở tầng BLL và thao tác dữ liệu ở tầng DAL để đồng bộ câu hỏi - đáp án.
- Hỗ trợ tìm kiếm câu hỏi theo mã câu hỏi, nội dung câu hỏi và chủ đề.

Kết quả đạt được:

- Quản lý câu hỏi và đáp án theo chủ đề dạng cây.
- Cập nhật đáp án đồng bộ khi sửa câu hỏi.
- Đảm bảo dữ liệu phục vụ sinh đề thi theo mức độ.

### 11.2 Import câu hỏi từ file Excel

- Xây dựng chức năng import câu hỏi qua giao diện quản lý chủ đề.
- Hỗ trợ đọc file `.xlsx` bằng Apache POI.
- Kiểm tra dữ liệu đầu vào trước khi ghi vào hệ thống:
	- Không thiếu trường bắt buộc (nội dung câu hỏi, chủ đề, độ khó, vị trí đáp án đúng).
	- Chỉ chọn một loại đáp án: chữ hoặc hình.
	- Danh sách đáp án đúng định dạng, số lượng từ 2 đến 5.
	- Chủ đề phải tồn tại trong CSDL và là chủ đề lá.
- Tổng hợp và hiển thị danh sách dòng lỗi để người dùng chỉnh sửa file import.

Kết quả đạt được:

- Rút ngắn thời gian nhập liệu số lượng lớn câu hỏi.
- Giảm lỗi thủ công nhờ cơ chế validate trước khi lưu.

### 11.3 Thống kê kết quả thi

- Xây dựng module thống kê theo từng bài thi/mã đề.
- Truy vấn và tổng hợp dữ liệu kết quả thi để hiển thị biểu đồ.
- Triển khai dashboard thống kê với nhiều dạng biểu đồ:
	- Biểu đồ cột: tổng số lượt thi theo mã đề.
	- Biểu đồ cột chồng: số lượng đạt/không đạt.
	- Biểu đồ đường: số lần thi trung bình.
	- Biểu đồ tròn: tỷ lệ đạt/không đạt.

Kết quả đạt được:

- Giúp giáo viên/quản trị theo dõi nhanh chất lượng đề và kết quả học tập.
- Hỗ trợ đánh giá xu hướng thi lại và mức độ hoàn thành bài thi.
