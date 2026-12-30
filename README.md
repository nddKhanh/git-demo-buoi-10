# Thực hành Git: Git Flow, conflict và sự cố lộ file .env

Chương trình quản lý sinh viên nhỏ, chạy trên console. Code Java chỉ là cái cớ, trọng tâm là Git.

| Nhánh | Vai trò |
|---|---|
| `main` | Bản ổn định |
| `develop` | Nơi tích hợp chức năng, **bắt đầu làm bài từ đây** |
| `feature/menu-dong-nghiep` | Đồng nghiệp cũng viết menu, dùng để tạo conflict ở bài 2 |
| `feature/gioi-thieu-a`, `feature/gioi-thieu-b` | Giảng viên demo conflict |

## Chuẩn bị

1. Bấm **Fork**, **bỏ chọn** "Copy the `main` branch only" để lấy đủ các nhánh.
2. Clone bản fork của bạn, mở bằng IntelliJ IDEA:

```bash
git clone https://github.com/<tài-khoản-của-bạn>/git-demo-buoi-10.git
cd git-demo-buoi-10
git switch develop
git log --oneline --graph --all
```

> **Chú ý:** khi tạo pull request, GitHub thường chọn sẵn **base repository** là repo gốc. Hãy đổi thành repo fork của bạn và base là `develop`.

## Bài 1: Phát triển chức năng trên nhánh riêng

1. Từ `develop`, tạo nhánh `feature/menu`.
2. Trong `src/Main.java`, hoàn thành method `showMenu()`: in menu, đọc lựa chọn, gọi các method có sẵn. Không viết lại các method đó.
3. Chạy thử, rồi `git add src/Main.java`, commit và push nhánh.

**Chưa merge vào `develop`.**

## Bài 2: Merge và xử lý conflict

Trong lúc bạn làm, đồng nghiệp đã viết xong menu và được merge trước.

1. Trên GitHub của bạn, tạo PR từ `feature/menu-dong-nghiep` vào `develop` rồi merge.
2. Tạo PR từ `feature/menu` vào `develop`. GitHub báo có conflict.
3. Trên máy, đưa `develop` mới nhất vào nhánh của bạn:

```bash
git switch feature/menu
git fetch origin
git merge origin/develop
```

4. Mở `src/Main.java`, đọc hai phiên bản, viết **một** `showMenu()` cuối cùng rồi xóa các dòng `<<<<<<<`, `=======`, `>>>>>>>`.
5. Chạy lại chương trình, sau đó `git add`, `git commit`, `git push`.
6. Kiểm tra PR hết báo conflict rồi merge.

## Bài 3: Lộ file .env

Nhánh `develop` đang chứa file `.env` có mật khẩu database (mật khẩu giả). Repo public thì ai cũng đọc được.

### Bước 1: Đổi mật khẩu — luôn làm đầu tiên

Mật khẩu đã push phải coi là **đã lộ**. Trong thực tế, đổi ngay trên MySQL hoặc trang quản lý dịch vụ. Trong bài này, coi như bạn đã đổi.

### Bước 2: Cho Git ngừng theo dõi .env

Sao lưu `.env` ra **ngoài** thư mục project trước, vì file sẽ bị xóa khỏi máy khi bạn pull ở cuối bước này.

1. Từ `develop` mới nhất, tạo nhánh `chore/ignore-env`.
2. Tạo `.gitignore` có dòng `.env`.
3. Tạo `.env.example` có đủ tên biến nhưng giá trị là dữ liệu mẫu.
4. Ngừng theo dõi và commit:

```bash
git rm --cached .env
git add .gitignore .env.example
git status
git commit -m "chore: stop tracking .env"
```

5. Push, tạo PR vào `develop`, merge, rồi `git switch develop` và `git pull`.
6. Chép `.env` từ bản sao lưu về và điền mật khẩu **mới**. `git status` không được nhắc đến `.env`.

### Bước 3: Mật khẩu cũ còn trong lịch sử không?

```bash
git log --oneline --all -- .env
git show <mã commit thêm .env>:.env
```

### Bước 4: Có cần xóa khỏi lịch sử không?

| | Chỉ đổi mật khẩu | Đổi mật khẩu **và** xóa khỏi lịch sử |
|---|---|---|
| Mật khẩu cũ | Vẫn đọc được nhưng vô dụng | Không còn trong các nhánh |
| Mã commit | Giữ nguyên | Đổi từ commit thêm `.env` trở đi |
| Ảnh hưởng nhóm | Không | Phải `push --force`, mọi người clone lại |
| Phù hợp khi | Bí mật thay được: mật khẩu, API key | File chứa thứ không thay được: dữ liệu cá nhân, tài liệu mật |

**Chỉ xóa lịch sử mà không đổi mật khẩu là chưa an toàn:** người khác có thể đã clone hoặc fork, và GitHub vẫn có thể giữ commit cũ trong các pull request.

### Bước 5 (tùy chọn): Xóa khỏi toàn bộ lịch sử

Làm trên một bản clone **mới**, khi cả nhóm đã push hết code:

```bash
pip install git-filter-repo
git clone https://github.com/<tài-khoản-của-bạn>/git-demo-buoi-10.git clean-repo
cd clean-repo
git filter-repo --invert-paths --path .env
git log --oneline --all -- .env      # không in ra gì là đúng
git remote add origin https://github.com/<tài-khoản-của-bạn>/git-demo-buoi-10.git
git push --force --all origin
```

Sau đó bỏ bản clone cũ, vì push từ bản cũ có thể đưa `.env` trở lại.

### Phòng tránh

- Tạo `.gitignore` ngay từ commit đầu tiên.
- Đọc `git status` trước khi commit, cẩn thận với `git add .`.
- Chỉ commit `.env.example`, không commit `.env`.
- Người review kiểm tra PR có chứa mật khẩu hay không.

## Câu hỏi

1. Vì sao thêm `.env` vào `.gitignore` mà Git vẫn theo dõi file này?
2. Vì sao pull xong thì `.env` biến mất khỏi máy?
3. Vì sao xóa file khỏi lịch sử làm đổi mã của các commit phía sau?
4. Ở bài 2, nếu chọn toàn bộ một phía thì mất gì?
