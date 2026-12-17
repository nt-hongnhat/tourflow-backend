--liquibase formatted sql

--changeset nthn:012-seed-role-permissions labels:seed,iam context:dev,staging,prod failOnError:true
--comment: Gán tập quyền mặc định cho các role ADMIN, EMPLOYEE và CUSTOMER
-- ADMIN: toàn bộ permission hiện có
INSERT INTO role_permission (role_id, permission_id, created_at)
SELECT r.id, p.id, CURRENT_TIMESTAMP
FROM role r
         CROSS JOIN permission p
WHERE r.code = 'ADMIN'
  AND r.deleted_at IS NULL
  AND p.deleted_at IS NULL;

-- EMPLOYEE: vận hành tour, lịch khởi hành, vé, phụ thu, đơn đặt chỗ, tin tức & kiểm duyệt
INSERT INTO role_permission (role_id, permission_id, created_at)
SELECT r.id, p.id, CURRENT_TIMESTAMP
FROM role r
         JOIN permission p ON p.code IN (
                                         'customer:read_all', 'customer:manage',
                                         'agency:read',
                                         'location:read', 'location:create',
                                         'location:update',
                                         'tour:read', 'tour:create',
                                         'tour:update',
                                         'departure:read', 'departure:manage',
                                         'ticket:read', 'ticket:manage',
                                         'surcharge:read', 'surcharge:manage',
                                         'booking:read_all',
                                         'booking:update_status',
                                         'news:read', 'news:create',
                                         'news:update',
                                         'comment:read', 'comment:create',
                                         'comment:moderate',
                                         'feedback:read', 'feedback:moderate',
                                         'report:read'
    )
WHERE r.code = 'EMPLOYEE'
  AND r.deleted_at IS NULL
  AND p.deleted_at IS NULL;

-- CUSTOMER: xem dữ liệu công khai, đặt vé nhiều tour, quản lý đơn/bình luận/đánh giá của mình
INSERT INTO role_permission (role_id, permission_id, created_at)
SELECT r.id, p.id, CURRENT_TIMESTAMP
FROM role r
         JOIN permission p ON p.code IN (
                                         'customer:read_own',
                                         'customer:update_own',
                                         'location:read',
                                         'tour:read',
                                         'departure:read',
                                         'ticket:read',
                                         'surcharge:read',
                                         'booking:create', 'booking:read_own',
                                         'booking:cancel_own',
                                         'news:read',
                                         'comment:read', 'comment:create',
                                         'comment:update_own',
                                         'comment:delete_own',
                                         'feedback:read', 'feedback:create',
                                         'feedback:update_own',
                                         'feedback:delete_own'
    )
WHERE r.code = 'CUSTOMER'
  AND r.deleted_at IS NULL
  AND p.deleted_at IS NULL;
--rollback DELETE FROM role_permission WHERE role_id IN (SELECT id FROM role WHERE code IN ('ADMIN', 'EMPLOYEE', 'CUSTOMER'));