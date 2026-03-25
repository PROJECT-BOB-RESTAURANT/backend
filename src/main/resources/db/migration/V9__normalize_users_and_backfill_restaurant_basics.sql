-- Normalize auth user roles and keep only valid values.
UPDATE `user`
SET `role` = UPPER(TRIM(`role`));

UPDATE `user`
SET `role` = 'STAFF'
WHERE `role` NOT IN ('ADMIN', 'MANAGER', 'STAFF');

-- Ensure core seeded users exist for predictable worker assignments.
INSERT INTO `user` (`id`, `username`, `password`, `role`)
SELECT UNHEX('2A3E4B1A9A8B7B1E9B1E9B1E9B1EAAA1'), 'alice', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'MANAGER'
WHERE NOT EXISTS (SELECT 1 FROM `user` WHERE `username` = 'alice');

INSERT INTO `user` (`id`, `username`, `password`, `role`)
SELECT UNHEX('2A3E4B1A9A8B7B1E9B1E9B1E9B1EAAA5'), 'eve', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'MANAGER'
WHERE NOT EXISTS (SELECT 1 FROM `user` WHERE `username` = 'eve');

INSERT INTO `user` (`id`, `username`, `password`, `role`)
SELECT UNHEX('2A3E4B1A9A8B7B1E9B1E9B1E9B1EAAA2'), 'bob', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'
WHERE NOT EXISTS (SELECT 1 FROM `user` WHERE `username` = 'bob');

INSERT INTO `user` (`id`, `username`, `password`, `role`)
SELECT UNHEX('2A3E4B1A9A8B7B1E9B1E9B1E9B1EAAA3'), 'charlie', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'
WHERE NOT EXISTS (SELECT 1 FROM `user` WHERE `username` = 'charlie');

INSERT INTO `user` (`id`, `username`, `password`, `role`)
SELECT UNHEX('2A3E4B1A9A8B7B1E9B1E9B1E9B1EAAA4'), 'david', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'
WHERE NOT EXISTS (SELECT 1 FROM `user` WHERE `username` = 'david');

INSERT INTO `user` (`id`, `username`, `password`, `role`)
SELECT UNHEX('2A3E4B1A9A8B7B1E9B1E9B1E9B1EAAA6'), 'frank', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'
WHERE NOT EXISTS (SELECT 1 FROM `user` WHERE `username` = 'frank');

INSERT INTO `user` (`id`, `username`, `password`, `role`)
SELECT UNHEX('2A3E4B1A9A8B7B1E9B1E9B1E9B1EAAA7'), 'grace', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'
WHERE NOT EXISTS (SELECT 1 FROM `user` WHERE `username` = 'grace');

INSERT INTO `user` (`id`, `username`, `password`, `role`)
SELECT UNHEX('2A3E4B1A9A8B7B1E9B1E9B1E9B1EAAA8'), 'henry', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'
WHERE NOT EXISTS (SELECT 1 FROM `user` WHERE `username` = 'henry');

INSERT INTO `user` (`id`, `username`, `password`, `role`)
SELECT UNHEX('2A3E4B1A9A8B7B1E9B1E9B1E9B1EAAA9'), 'ivy', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'
WHERE NOT EXISTS (SELECT 1 FROM `user` WHERE `username` = 'ivy');

INSERT INTO `user` (`id`, `username`, `password`, `role`)
SELECT UNHEX('2A3E4B1A9A8B7B1E9B1E9B1E9B1EAA10'), 'jack', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM `user` WHERE `username` = 'jack');

-- Remove placeholder/non-real worker rows.
DELETE FROM `worker`
WHERE `user_id` IS NULL
   OR LENGTH(TRIM(`name`)) = 0
   OR LOWER(TRIM(`name`)) REGEXP '^(placeholder|temp|test|demo|sample|unknown|unassigned|worker)$';

-- Keep worker role/name aligned with assigned auth user.
UPDATE `worker` w
JOIN `user` u ON u.id = w.user_id
SET
    w.name = CASE
        WHEN LENGTH(TRIM(w.name)) = 0 THEN u.username
        ELSE w.name
    END,
    w.role = CASE
        WHEN u.role = 'MANAGER' THEN 'MANAGER'
        WHEN u.role = 'ADMIN' THEN 'ADMIN'
        ELSE 'STAFF'
    END;

-- Ensure each existing restaurant has at least one manager assignment.
INSERT INTO `worker` (`id`, `restaurant_id`, `user_id`, `name`, `role`)
SELECT
    UNHEX(REPLACE(UUID(), '-', '')),
    r.id,
    mgr.id,
    mgr.username,
    'MANAGER'
FROM `restaurant` r
JOIN `user` mgr
    ON mgr.id = (
        SELECT u.id
        FROM `user` u
        WHERE u.role = 'MANAGER'
        ORDER BY u.username ASC
        LIMIT 1
    )
WHERE NOT EXISTS (
    SELECT 1
    FROM `worker` w
    WHERE w.restaurant_id = r.id
      AND w.role = 'MANAGER'
);

-- Ensure each existing restaurant has at least one staff assignment.
INSERT INTO `worker` (`id`, `restaurant_id`, `user_id`, `name`, `role`)
SELECT
    UNHEX(REPLACE(UUID(), '-', '')),
    r.id,
    st.id,
    st.username,
    'STAFF'
FROM `restaurant` r
JOIN `user` st
    ON st.id = (
        SELECT u.id
        FROM `user` u
        WHERE u.role = 'STAFF'
        ORDER BY u.username ASC
        LIMIT 1
    )
WHERE NOT EXISTS (
    SELECT 1
    FROM `worker` w
    WHERE w.restaurant_id = r.id
      AND w.role = 'STAFF'
);

-- Backfill floor layouts for restaurants that still do not have any floors.
INSERT INTO `floor` (
    `id`,
    `restaurant_id`,
    `name`,
    `width`,
    `height`,
    `canvas_zoom`,
    `canvas_pos_x`,
    `canvas_pos_y`
)
SELECT
    UNHEX(REPLACE(UUID(), '-', '')),
    r.id,
    'Main Floor',
    1200,
    900,
    1.00,
    160,
    90
FROM `restaurant` r
WHERE NOT EXISTS (
    SELECT 1
    FROM `floor` f
    WHERE f.restaurant_id = r.id
);

-- Backfill basic menu folders for restaurants without any menu structure.
INSERT INTO `menu_folder` (`id`, `restaurant_id`, `parent_folder_id`, `name`, `sort_order`)
SELECT UNHEX(REPLACE(UUID(), '-', '')), r.id, NULL, 'Starters', 1
FROM `restaurant` r
WHERE NOT EXISTS (
    SELECT 1
    FROM `menu_folder` mf
    WHERE mf.restaurant_id = r.id
);

INSERT INTO `menu_folder` (`id`, `restaurant_id`, `parent_folder_id`, `name`, `sort_order`)
SELECT UNHEX(REPLACE(UUID(), '-', '')), r.id, NULL, 'Main Courses', 2
FROM `restaurant` r
WHERE NOT EXISTS (
    SELECT 1
    FROM `menu_folder` mf
    WHERE mf.restaurant_id = r.id
      AND mf.name = 'Main Courses'
)
  AND EXISTS (
    SELECT 1
    FROM `menu_folder` mf
    WHERE mf.restaurant_id = r.id
      AND mf.name = 'Starters'
);

INSERT INTO `menu_folder` (`id`, `restaurant_id`, `parent_folder_id`, `name`, `sort_order`)
SELECT UNHEX(REPLACE(UUID(), '-', '')), r.id, NULL, 'Beverages', 3
FROM `restaurant` r
WHERE NOT EXISTS (
    SELECT 1
    FROM `menu_folder` mf
    WHERE mf.restaurant_id = r.id
      AND mf.name = 'Beverages'
)
  AND EXISTS (
    SELECT 1
    FROM `menu_folder` mf
    WHERE mf.restaurant_id = r.id
      AND mf.name = 'Starters'
);

-- Backfill starter/main/drink dishes when those folders are empty.
INSERT INTO `menu_item` (`id`, `folder_id`, `name`, `price`, `sort_order`)
SELECT UNHEX(REPLACE(UUID(), '-', '')), mf.id, 'Soup of the Day', 8.50, 1
FROM `menu_folder` mf
WHERE mf.name = 'Starters'
  AND NOT EXISTS (
    SELECT 1
    FROM `menu_item` mi
    WHERE mi.folder_id = mf.id
);

INSERT INTO `menu_item` (`id`, `folder_id`, `name`, `price`, `sort_order`)
SELECT UNHEX(REPLACE(UUID(), '-', '')), mf.id, 'Chef Special', 18.90, 1
FROM `menu_folder` mf
WHERE mf.name = 'Main Courses'
  AND NOT EXISTS (
    SELECT 1
    FROM `menu_item` mi
    WHERE mi.folder_id = mf.id
);

INSERT INTO `menu_item` (`id`, `folder_id`, `name`, `price`, `sort_order`)
SELECT UNHEX(REPLACE(UUID(), '-', '')), mf.id, 'Fresh Lemonade', 4.20, 1
FROM `menu_folder` mf
WHERE mf.name = 'Beverages'
  AND NOT EXISTS (
    SELECT 1
    FROM `menu_item` mi
    WHERE mi.folder_id = mf.id
);
