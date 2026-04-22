ALTER TABLE `user`
    ADD COLUMN `name` VARCHAR(120) NULL AFTER `username`;

UPDATE `user` u
SET u.`name` = COALESCE(
    (
        SELECT w.`name`
        FROM `worker` w
        WHERE w.`user_id` = u.`id`
          AND LENGTH(TRIM(w.`name`)) > 0
        ORDER BY w.`created_at` ASC
        LIMIT 1
    ),
    u.`username`
)
WHERE u.`name` IS NULL
   OR LENGTH(TRIM(u.`name`)) = 0;

ALTER TABLE `user`
    MODIFY COLUMN `name` VARCHAR(120) NOT NULL;

ALTER TABLE `user`
    ADD CONSTRAINT `chk_user_name_nonempty` CHECK (LENGTH(TRIM(`name`)) > 0);

