Hệ thống cần quản lý Task (Công việc) và User (Người dùng), mỗi công việc thuộc về một người dùng.

Các Endpoint sau (đảm bảo dùng danh từ số nhiều, đúng Method):
    Lấy toàn bộ danh sách công việc, người dùng.
        GET /api/tasks
        GET /api/users
    Tạo mới công việc, tạo mới người dùng.
        POST /api/tasks
        POST /api/users
    Cập nhật trạng thái một công việc, cập nhật vai trò của người dùng.
        PUT /api/tasks/{id}
        PUT /api/users/{id}
    Xóa một công việc, xóa một người dùng khỏi hệ thống.
        DELETE /api/tasks/{id}
        DELETE /api/users/{id}
    Tìm các công việc có mức độ ưu tiên là "high".
        GET /api/tasks?priority=high
    Tìm các công việc có độ ưu tiên là "high" và được giao cho người dùng với id là 1.
        GET /api/tasks?priority=high&userId=1
    Liệt kê toàn bộ công việc của 1 người dùng.
        GET /api/users/{id}/tasks
    Gắn công việc cho người dùng.
        POST /api/users/{id}/tasks