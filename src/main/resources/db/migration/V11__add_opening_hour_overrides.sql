CREATE TABLE IF NOT EXISTS opening_hour_override (
    id BINARY(16) NOT NULL,
    restaurant_id BINARY(16) NOT NULL,
    service_date DATE NOT NULL,
    open_time TIME NOT NULL,
    close_time TIME NOT NULL,
    is_closed BIT NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    CONSTRAINT uq_opening_hour_override_restaurant_date UNIQUE (restaurant_id, service_date),
    CONSTRAINT chk_opening_hour_override_open_close_when_open CHECK (is_closed = 1 OR close_time > open_time),
    CONSTRAINT fk_opening_hour_override_restaurant FOREIGN KEY (restaurant_id) REFERENCES restaurant(id) ON DELETE CASCADE,
    KEY idx_opening_hour_override_restaurant (restaurant_id),
    KEY idx_opening_hour_override_service_date (service_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;