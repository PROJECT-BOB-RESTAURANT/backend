-- Align seeded data with requested naming conventions while keeping seeded geometry intact.

-- 1) Tabletop Cafe: use requested real names for the known usernames.
UPDATE `user` SET `name` = 'Alex Turner' WHERE `username` = 'dicewithalex';
UPDATE `user` SET `name` = 'Mia Novak' WHERE `username` = 'miasmeeples';
UPDATE `user` SET `name` = 'Daniel Kovacs' WHERE `username` = 'danrolls';
UPDATE `user` SET `name` = 'Sophie Varga' WHERE `username` = 'sophiestrategy';
UPDATE `user` SET `name` = 'Ben Carter' WHERE `username` = 'bensboardroom';
UPDATE `user` SET `name` = 'Luca Horvath' WHERE `username` = 'luca_lvlup';
UPDATE `user` SET `name` = 'Emma Szabo' WHERE `username` = 'emmadraws';
UPDATE `user` SET `name` = 'Noah Kiss' WHERE `username` = 'noahplays';
UPDATE `user` SET `name` = 'Lily Toth' WHERE `username` = 'lilyluck';
UPDATE `user` SET `name` = 'Mark Farkas' WHERE `username` = 'markthemeeple';
UPDATE `user` SET `name` = 'Zoe Balogh' WHERE `username` = 'zoecrit';
UPDATE `user` SET `name` = 'Chris Nagy' WHERE `username` = 'nat20chris';

-- Keep worker display names in sync for Tabletop Cafe.
UPDATE `worker` w
JOIN `user` u ON u.`id` = w.`user_id`
SET w.`name` = u.`name`
WHERE w.`restaurant_id` = UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3', '-', ''))
  AND u.`username` IN (
    'dicewithalex', 'miasmeeples', 'danrolls', 'sophiestrategy',
    'bensboardroom', 'luca_lvlup', 'emmadraws', 'noahplays',
    'lilyluck', 'markthemeeple', 'zoecrit', 'nat20chris'
  );

-- 2) Floor naming/canvas alignment with provided JSON labels.
UPDATE `floor`
SET `name` = 'Lobby & Terrace',
    `width` = NULL,
    `height` = NULL,
    `canvas_zoom` = 1.00,
    `canvas_pos_x` = -173,
    `canvas_pos_y` = 99
WHERE `id` = UNHEX(REPLACE('b5b34ece-f399-4220-a637-8537cb3c4458', '-', ''));

UPDATE `floor`
SET `name` = 'Floor',
    `width` = 2000,
    `height` = 1300,
    `canvas_zoom` = 1.00
WHERE `id` = UNHEX(REPLACE('1b77b0f5-fe69-2073-75e1-f230a7bad9ce', '-', ''));

-- Remove obsolete Neon Basil second floor so seeded floors match the provided single-floor definition.
DELETE FROM `floor`
WHERE `id` = UNHEX(REPLACE('47e91963-c722-4800-8580-c1ed4bc92c8a', '-', ''));

-- 3) Table label normalization according to provided naming style.
-- Tabletop Cafe: all table labels are LT-01 in the provided JSON.
UPDATE `floor_object`
SET `metadata` = JSON_SET(
    COALESCE(`metadata`, JSON_OBJECT()),
    '$.label', 'LT-01'
)
WHERE `floor_id` IN (
    UNHEX(REPLACE('33542ef0-a83f-4dc8-bb3e-c0ddbeb21f88', '-', '')),
    UNHEX(REPLACE('f74bfc00-00d7-4fed-963e-8d22c262a0b2', '-', '')),
    UNHEX(REPLACE('cbead039-a38a-41bf-8d58-6f1668074458', '-', ''))
)
AND `type` IN ('large_table', 'square_table', 'round_table');

-- Neon Basil: default table labels per type from provided JSON.
UPDATE `floor_object`
SET `metadata` = JSON_SET(
    COALESCE(`metadata`, JSON_OBJECT()),
    '$.label', CASE
        WHEN `type` = 'round_table' THEN 'RT-01'
        WHEN `type` = 'square_table' THEN 'T-01'
        WHEN `type` = 'large_table' THEN 'LT-01'
        ELSE JSON_UNQUOTE(JSON_EXTRACT(`metadata`, '$.label'))
    END
)
WHERE `floor_id` = UNHEX(REPLACE('b5b34ece-f399-4220-a637-8537cb3c4458', '-', ''))
  AND `type` IN ('large_table', 'square_table', 'round_table');

-- Velour and Vine: apply BE table labels by anchor positions from provided JSON.
UPDATE `floor_object`
SET `metadata` = JSON_SET(
    COALESCE(`metadata`, JSON_OBJECT()),
    '$.label', CASE
        WHEN `x` = 160  AND `y` = 220  AND `type` = 'square_table' THEN 'BE-T01'
        WHEN `x` = 440  AND `y` = 220  AND `type` = 'round_table'  THEN 'BE-T02'
        WHEN `x` = 680  AND `y` = 220  AND `type` = 'square_table' THEN 'BE-T03'
        WHEN `x` = 940  AND `y` = 220  AND `type` = 'round_table'  THEN 'BE-T04'
        WHEN `x` = 1200 AND `y` = 220  AND `type` = 'large_table'  THEN 'BE-T05'
        WHEN `type` = 'round_table' THEN 'RT-01'
        WHEN `type` = 'square_table' THEN 'T-01'
        WHEN `type` = 'large_table' THEN 'LT-01'
        ELSE JSON_UNQUOTE(JSON_EXTRACT(`metadata`, '$.label'))
    END
)
WHERE `floor_id` = UNHEX(REPLACE('1b77b0f5-fe69-2073-75e1-f230a7bad9ce', '-', ''))
  AND `type` IN ('large_table', 'square_table', 'round_table');
