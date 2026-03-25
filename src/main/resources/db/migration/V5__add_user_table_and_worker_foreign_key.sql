CREATE TABLE IF NOT EXISTS `user` (
    id BINARY(16) NOT NULL,
    username VARCHAR(120) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(40) NOT NULL DEFAULT 'STAFF',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT chk_user_username_nonempty CHECK (LENGTH(TRIM(username)) > 0),
    CONSTRAINT chk_user_role CHECK (role IN ('ADMIN', 'MANAGER', 'STAFF')),
    KEY idx_user_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

ALTER TABLE worker ADD COLUMN user_id BINARY(16) NULL;
ALTER TABLE worker ADD CONSTRAINT fk_worker_user FOREIGN KEY (user_id) REFERENCES `user`(id) ON DELETE CASCADE;
ALTER TABLE worker ADD KEY idx_worker_user (user_id);


