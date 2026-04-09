ALTER TABLE `table_order_line`
    ADD COLUMN `status_updated_at` DATETIME(6) NULL AFTER `status`,
    ADD COLUMN `in_progress_at` DATETIME(6) NULL AFTER `status_updated_at`,
    ADD COLUMN `in_prep_at` DATETIME(6) NULL AFTER `in_progress_at`,
    ADD COLUMN `ready_for_server_at` DATETIME(6) NULL AFTER `in_prep_at`,
    ADD COLUMN `served_at` DATETIME(6) NULL AFTER `ready_for_server_at`;

UPDATE `table_order_line`
SET `status` = UPPER(TRIM(`status`));

UPDATE `table_order_line`
SET `status` = 'PENDING'
WHERE `status` NOT IN ('PENDING', 'IN_PROGRESS', 'IN_PREP', 'READY_FOR_SERVER', 'SERVED', 'VOID');

UPDATE `table_order_line`
SET `status_updated_at` = COALESCE(`status_updated_at`, `created_at`);

UPDATE `table_order_line`
SET `in_progress_at` = COALESCE(`in_progress_at`, `status_updated_at`)
WHERE `status` = 'IN_PROGRESS';

UPDATE `table_order_line`
SET `in_prep_at` = COALESCE(`in_prep_at`, `status_updated_at`)
WHERE `status` = 'IN_PREP';

UPDATE `table_order_line`
SET `ready_for_server_at` = COALESCE(`ready_for_server_at`, `status_updated_at`)
WHERE `status` = 'READY_FOR_SERVER';

UPDATE `table_order_line`
SET `served_at` = COALESCE(`served_at`, `status_updated_at`)
WHERE `status` = 'SERVED';

ALTER TABLE `table_order_line`
    MODIFY COLUMN `status_updated_at` DATETIME(6) NOT NULL;

ALTER TABLE `table_order_line`
    DROP CONSTRAINT `chk_order_line_status`;

ALTER TABLE `table_order_line`
    ADD CONSTRAINT `chk_order_line_status`
        CHECK (`status` IN ('PENDING', 'IN_PROGRESS', 'IN_PREP', 'READY_FOR_SERVER', 'SERVED', 'VOID'));

ALTER TABLE `table_order_line`
    ADD KEY `idx_table_order_line_status_created` (`status`, `created_at`);
