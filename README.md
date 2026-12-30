# Quản lý sinh viên

Chương trình quản lý sinh viên chạy trên console, viết bằng Java.

## Chức năng

- Xem danh sách sinh viên
- Thêm sinh viên
- Sửa thông tin sinh viên
- Xóa sinh viên

Dữ liệu được lưu trong bộ nhớ và mất khi tắt chương trình.

## Yêu cầu

- JDK 17 trở lên

## Cách chạy

Mở project bằng IntelliJ IDEA và chạy `src/Main.java`. Nếu IntelliJ không nhận code, bấm chuột phải vào thư mục `src`, chọn **Mark Directory as → Sources Root**.

## Cấu trúc

```text
├── docs/
│   └── gioi-thieu.txt        Giới thiệu chương trình
└── src/
    ├── Main.java             Menu và các chức năng
    ├── model/
    │   └── Student.java      Thông tin một sinh viên
    └── util/
        ├── InputUtil.java    Đọc dữ liệu từ bàn phím
        └── StudentUtil.java  Tìm sinh viên trong danh sách
```
