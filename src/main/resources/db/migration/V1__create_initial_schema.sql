CREATE TABLE IF NOT EXISTS restaurant (
    id BINARY(16) NOT NULL,
    name VARCHAR(120) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT chk_restaurant_name_nonempty CHECK (LENGTH(TRIM(name)) > 0),
    KEY idx_restaurant_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS opening_hour (
    id BINARY(16) NOT NULL,
    restaurant_id BINARY(16) NOT NULL,
    day_of_week SMALLINT NOT NULL,
    open_time TIME NOT NULL,
    close_time TIME NOT NULL,
    is_closed BIT NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    CONSTRAINT uq_opening_hour_restaurant_day UNIQUE (restaurant_id, day_of_week),
    CONSTRAINT chk_day_of_week_range CHECK (day_of_week BETWEEN 1 AND 7),
    CONSTRAINT chk_open_close_when_open CHECK (is_closed = 1 OR close_time > open_time),
    CONSTRAINT fk_opening_hour_restaurant FOREIGN KEY (restaurant_id) REFERENCES restaurant(id) ON DELETE CASCADE,
    KEY idx_opening_hour_restaurant (restaurant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS worker (
    id BINARY(16) NOT NULL,
    restaurant_id BINARY(16) NOT NULL,
    name VARCHAR(120) NOT NULL,
    role VARCHAR(40) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT chk_worker_name_nonempty CHECK (LENGTH(TRIM(name)) > 0),
    CONSTRAINT chk_worker_role_nonempty CHECK (LENGTH(TRIM(role)) > 0),
    CONSTRAINT fk_worker_restaurant FOREIGN KEY (restaurant_id) REFERENCES restaurant(id) ON DELETE CASCADE,
    KEY idx_worker_restaurant (restaurant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS floor (
    id BINARY(16) NOT NULL,
    restaurant_id BINARY(16) NOT NULL,
    name VARCHAR(120) NOT NULL,
    width INT DEFAULT NULL,
    height INT DEFAULT NULL,
    canvas_zoom DECIMAL(5,2) NOT NULL DEFAULT 1.00,
    canvas_pos_x INT NOT NULL DEFAULT 160,
    canvas_pos_y INT NOT NULL DEFAULT 90,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT chk_floor_name_nonempty CHECK (LENGTH(TRIM(name)) > 0),
    CONSTRAINT chk_floor_width_positive CHECK (width IS NULL OR width > 0),
    CONSTRAINT chk_floor_height_positive CHECK (height IS NULL OR height > 0),
    CONSTRAINT chk_floor_zoom_range CHECK (canvas_zoom >= 0.40 AND canvas_zoom <= 2.50),
    CONSTRAINT fk_floor_restaurant FOREIGN KEY (restaurant_id) REFERENCES restaurant(id) ON DELETE CASCADE,
    KEY idx_floor_restaurant (restaurant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS floor_object (
    id BINARY(16) NOT NULL,
    floor_id BINARY(16) NOT NULL,
    type VARCHAR(50) NOT NULL,
    x INT NOT NULL,
    y INT NOT NULL,
    width INT NOT NULL,
    height INT NOT NULL,
    rotation DECIMAL(6,2) NOT NULL DEFAULT 0,
    scale_x DECIMAL(6,3) NOT NULL DEFAULT 1,
    scale_y DECIMAL(6,3) NOT NULL DEFAULT 1,
    metadata LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL DEFAULT '{}' CHECK (JSON_VALID(metadata)),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT chk_floor_object_size_positive CHECK (width > 0 AND height > 0),
    CONSTRAINT chk_floor_object_scale_range CHECK (scale_x BETWEEN 0.4 AND 5 AND scale_y BETWEEN 0.4 AND 5),
    CONSTRAINT chk_floor_object_type_nonempty CHECK (LENGTH(TRIM(type)) > 0),
    CONSTRAINT fk_floor_object_floor FOREIGN KEY (floor_id) REFERENCES floor(id) ON DELETE CASCADE,
    KEY idx_floor_object_floor (floor_id),
    KEY idx_floor_object_type (type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS menu_folder (
    id BINARY(16) NOT NULL,
    restaurant_id BINARY(16) NOT NULL,
    parent_folder_id BINARY(16) DEFAULT NULL,
    name VARCHAR(120) NOT NULL,
    sort_order INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT chk_menu_folder_name_nonempty CHECK (LENGTH(TRIM(name)) > 0),
    CONSTRAINT chk_menu_folder_not_self_parent CHECK (parent_folder_id IS NULL OR parent_folder_id <> id),
    CONSTRAINT fk_menu_folder_restaurant FOREIGN KEY (restaurant_id) REFERENCES restaurant(id) ON DELETE CASCADE,
    CONSTRAINT fk_menu_folder_parent FOREIGN KEY (parent_folder_id) REFERENCES menu_folder(id) ON DELETE CASCADE,
    KEY idx_menu_folder_restaurant (restaurant_id),
    KEY idx_menu_folder_parent (parent_folder_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS menu_item (
    id BINARY(16) NOT NULL,
    folder_id BINARY(16) NOT NULL,
    name VARCHAR(120) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    sort_order INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT chk_menu_item_name_nonempty CHECK (LENGTH(TRIM(name)) > 0),
    CONSTRAINT chk_menu_item_price_nonnegative CHECK (price >= 0),
    CONSTRAINT fk_menu_item_folder FOREIGN KEY (folder_id) REFERENCES menu_folder(id) ON DELETE CASCADE,
    KEY idx_menu_item_folder (folder_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS reservation (
    id BINARY(16) NOT NULL,
    table_object_id BINARY(16) NOT NULL,
    guest_name VARCHAR(120) NOT NULL,
    party_size INT NOT NULL,
    start_at DATETIME(6) NOT NULL,
    end_at DATETIME(6) NOT NULL,
    note TEXT DEFAULT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT chk_reservation_party_size_positive CHECK (party_size > 0),
    CONSTRAINT chk_reservation_interval_valid CHECK (end_at > start_at),
    CONSTRAINT fk_reservation_table_object FOREIGN KEY (table_object_id) REFERENCES floor_object(id) ON DELETE CASCADE,
    KEY idx_reservation_table (table_object_id),
    KEY idx_reservation_time (start_at, end_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS table_order (
    id BINARY(16) NOT NULL,
    table_object_id BINARY(16) NOT NULL,
    worker_id BINARY(16) DEFAULT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'OPEN',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    closed_at DATETIME(6) DEFAULT NULL,
    PRIMARY KEY (id),
    CONSTRAINT chk_table_order_status CHECK (status IN ('OPEN', 'SERVED', 'PAID', 'CANCELED')),
    CONSTRAINT fk_table_order_table_object FOREIGN KEY (table_object_id) REFERENCES floor_object(id) ON DELETE CASCADE,
    CONSTRAINT fk_table_order_worker FOREIGN KEY (worker_id) REFERENCES worker(id) ON DELETE SET NULL,
    KEY idx_table_order_table (table_object_id),
    KEY idx_table_order_worker (worker_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS table_order_line (
    id BINARY(16) NOT NULL,
    table_order_id BINARY(16) NOT NULL,
    item_name VARCHAR(120) NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    note TEXT DEFAULT NULL,
    placed_by_worker_id BINARY(16) DEFAULT NULL,
    placed_by_worker_name_snapshot VARCHAR(120) DEFAULT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT chk_order_line_quantity_positive CHECK (quantity > 0),
    CONSTRAINT chk_order_line_price_nonnegative CHECK (unit_price >= 0),
    CONSTRAINT chk_order_line_status CHECK (status IN ('PENDING', 'SERVED', 'VOID')),
    CONSTRAINT fk_table_order_line_order FOREIGN KEY (table_order_id) REFERENCES table_order(id) ON DELETE CASCADE,
    CONSTRAINT fk_table_order_line_worker FOREIGN KEY (placed_by_worker_id) REFERENCES worker(id) ON DELETE SET NULL,
    KEY idx_table_order_line_order (table_order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

