--liquibase formatted sql

--changeset nthn:010-seed-rbac labels:seed,iam context:dev failOnError:true
--comment: Seed dữ liệu mặc định cho bảng role
INSERT INTO role (code, name, description, created_at)
VALUES ('ADMIN', 'Quản trị viên', 'Toàn quyền quản trị hệ thống',
        CURRENT_TIMESTAMP),
       ('EMPLOYEE', 'Nhân viên / Đại lý',
        'Quản lý tour, đợt khởi hành, vé và đơn đặt chỗ', CURRENT_TIMESTAMP),
       ('CUSTOMER', 'Khách hàng',
        'Đặt vé tour, xem đơn hàng, bình luận và đánh giá', CURRENT_TIMESTAMP);
--rollback DELETE FROM role WHERE code IN ('ADMIN', 'EMPLOYEE', 'CUSTOMER');