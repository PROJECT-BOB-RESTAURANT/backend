ALTER TABLE restaurant
    ADD CONSTRAINT chk_restaurant_name_nonempty CHECK (length(trim(name)) > 0);
CREATE INDEX idx_restaurant_name ON restaurant (name);

ALTER TABLE opening_hour
    ADD CONSTRAINT uq_opening_hour_restaurant_day UNIQUE (restaurant_id, day_of_week),
    ADD CONSTRAINT chk_day_of_week_range CHECK (day_of_week BETWEEN 1 AND 7),
    ADD CONSTRAINT chk_open_close_when_open CHECK (is_closed = true OR close_time > open_time);
CREATE INDEX idx_opening_hour_restaurant ON opening_hour (restaurant_id);

ALTER TABLE worker
    ADD CONSTRAINT chk_worker_name_nonempty CHECK (length(trim(name)) > 0),
    ADD CONSTRAINT chk_worker_role_nonempty CHECK (length(trim(role)) > 0);
CREATE INDEX idx_worker_restaurant ON worker (restaurant_id);

ALTER TABLE floor
    ADD CONSTRAINT chk_floor_name_nonempty CHECK (length(trim(name)) > 0),
    ADD CONSTRAINT chk_floor_width_positive CHECK (width IS NULL OR width > 0),
    ADD CONSTRAINT chk_floor_height_positive CHECK (height IS NULL OR height > 0),
    ADD CONSTRAINT chk_floor_zoom_range CHECK (canvas_zoom >= 0.40 AND canvas_zoom <= 2.50);
CREATE INDEX idx_floor_restaurant ON floor (restaurant_id);

UPDATE floor_object SET width = 1 WHERE width IS NULL;
UPDATE floor_object SET height = 1 WHERE height IS NULL;
ALTER TABLE floor_object
    MODIFY width INT NOT NULL,
    MODIFY height INT NOT NULL,
    ADD CONSTRAINT chk_floor_object_size_positive CHECK (width > 0 AND height > 0),
    ADD CONSTRAINT chk_floor_object_scale_range CHECK (scale_x BETWEEN 0.4 AND 5 AND scale_y BETWEEN 0.4 AND 5),
    ADD CONSTRAINT chk_floor_object_type_nonempty CHECK (length(trim(type)) > 0);
CREATE INDEX idx_floor_object_floor ON floor_object (floor_id);
CREATE INDEX idx_floor_object_type ON floor_object (type);

ALTER TABLE menu_folder
    ADD CONSTRAINT chk_menu_folder_name_nonempty CHECK (length(trim(name)) > 0),
    ADD CONSTRAINT chk_menu_folder_not_self_parent CHECK (parent_folder_id IS NULL OR parent_folder_id <> id);
CREATE INDEX idx_menu_folder_restaurant ON menu_folder (restaurant_id);
CREATE INDEX idx_menu_folder_parent ON menu_folder (parent_folder_id);

ALTER TABLE menu_item
    ADD CONSTRAINT chk_menu_item_name_nonempty CHECK (length(trim(name)) > 0),
    ADD CONSTRAINT chk_menu_item_price_nonnegative CHECK (price >= 0);
CREATE INDEX idx_menu_item_folder ON menu_item (folder_id);

ALTER TABLE reservation
    ADD CONSTRAINT chk_reservation_party_size_positive CHECK (party_size > 0),
    ADD CONSTRAINT chk_reservation_interval_valid CHECK (end_at > start_at);
CREATE INDEX idx_reservation_table ON reservation (table_object_id);
CREATE INDEX idx_reservation_time ON reservation (start_at, end_at);

ALTER TABLE table_order
    ADD CONSTRAINT chk_table_order_status CHECK (status IN ('OPEN', 'SERVED', 'PAID', 'CANCELED'));
CREATE INDEX idx_table_order_table ON table_order (table_object_id);
CREATE INDEX idx_table_order_worker ON table_order (worker_id);

ALTER TABLE table_order_line
    ADD CONSTRAINT chk_order_line_quantity_positive CHECK (quantity > 0),
    ADD CONSTRAINT chk_order_line_price_nonnegative CHECK (unit_price >= 0),
    ADD CONSTRAINT chk_order_line_status CHECK (status IN ('PENDING', 'SERVED', 'VOID'));
CREATE INDEX idx_table_order_line_order ON table_order_line (table_order_id);

