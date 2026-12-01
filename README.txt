-Họ và tên sinh viên: Huỳnh Ngọc Phúc
-Mã số sinh viên: 1150070035
-Tên bài Lab: Trao đổi khóa Diffie-Hellman và TCP Socket (Lab 4)

-Nội dung đã thực hiện:

-Bài thực hành xây dựng ứng dụng trao đổi khóa Diffie-Hellman (2048-bit) và truyền thông điệp an toàn qua TCP Socket trên môi trường Windows, sử dụng Java (JDK 17), Maven (dự án LAB4_DHSocket, package week_04) và Microsoft SQL Server (cổng 1433) kèm SSMS.
-Về cơ sở dữ liệu, chạy ba file script trong thư mục 03_SQL_SERVER/: 01_Tao_CSDL.sql để tạo database LAB4_DHSocket cùng bảng dbo.EventHistory, 02_Tao_User_SQL.sql để tạo tài khoản lab4_user với quyền tối thiểu (SELECT, INSERT trên dbo.EventHistory), và 03_Kiem_Tra.sql để đối chiếu nhật ký sự kiện. Thông tin mật khẩu SQL Server không lưu cứng trong mã nguồn Java mà được nhập khi chạy và giữ tạm trong bộ nhớ RAM (DbConfig).
-Phần 4.1 (Giao thức Diffie-Hellman và mã hóa DES): gồm frm_Alice và frm_Bob thực hiện sinh cặp khóa DH 2048-bit, trao đổi khóa công khai qua thư mục data_lab4 (A.pub, B.pub), tính bí mật chung, đối chiếu vân tay SHA-256 và dẫn xuất khóa DES 8 byte (A.txt, B.txt); kết hợp form frm_DESCS để mã hóa/giải mã DES/CBC/PKCS5Padding và lưu/mở tệp bản mã .txt.
-Phần 4.2 (Diffie-Hellman với TCP Socket): gồm SocketProtocol thực hiện bắt tay Diffie-Hellman trên cổng TCP 12345 để dẫn xuất khóa phiên AES-128 và mã hóa xác thực toàn vẹn dữ liệu bằng AES/GCM/NoPadding; hỗ trợ cả chế độ dòng lệnh CLI (socket_Server, socket_Client) và giao diện Swing chạy luồng nền (ServerWorker, frm_socket_Server, frm_socket_Client).
-Phần điều hướng và quản trị nhật ký: cửa sổ chính frm_Menu cho phép mở đồng thời tất cả màn hình chức năng, frm_KetNoiSQL kiểm tra kết nối SQL Server và frm_LichSu hiển thị 50 dòng nhật ký mới nhất từ dbo.EventHistory bằng PreparedStatement. Chương trình có thể khởi chạy trực tiếp trên Visual Studio Code hoặc qua Maven CLI (mvn clean compile exec:java).