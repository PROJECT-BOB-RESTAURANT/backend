DELETE FROM `table_order_line`;
DELETE FROM `table_order`;
DELETE FROM `reservation`;
DELETE FROM `opening_hour_override`;
DELETE FROM `opening_hour`;
DELETE FROM `menu_item`;
DELETE FROM `menu_folder`;
DELETE FROM `floor_object`;
DELETE FROM `floor`;
DELETE FROM `worker`;
DELETE FROM `restaurant`;
DELETE FROM `user`;

INSERT INTO `user` (`id`, `actual_name`, `username`, `password`, `role`)
VALUES
(UNHEX(REPLACE('a44fe86f-0d8e-4b9d-89f4-78fca5f59c01','-','')), 'Platform Admin', 'platform.admin', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'ADMIN'),
(UNHEX(REPLACE('c44fe86f-0d8e-4b9d-89f4-78fca5f59c02','-','')), 'Lakatos Chris', 'nat20chris', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'MANAGER'),
(UNHEX(REPLACE('d44fe86f-0d8e-4b9d-89f4-78fca5f59c03','-','')), 'Zoe Crit', 'zoecrit', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'MANAGER'),
(UNHEX(REPLACE('e44fe86f-0d8e-4b9d-89f4-78fca5f59c04','-','')), 'Ben S Boardroom', 'bensboardroom', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('f44fe86f-0d8e-4b9d-89f4-78fca5f59c05','-','')), 'Dan Rolls', 'danrolls', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('044fe86f-0d8e-4b9d-89f4-78fca5f59c06','-','')), 'Dice With Alex', 'dicewithalex', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('144fe86f-0d8e-4b9d-89f4-78fca5f59c07','-','')), 'Emma Draws', 'emmadraws', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('244fe86f-0d8e-4b9d-89f4-78fca5f59c08','-','')), 'Lily Luck', 'lilyluck', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('344fe86f-0d8e-4b9d-89f4-78fca5f59c09','-','')), 'Luca Level Up', 'luca_lvlup', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('444fe86f-0d8e-4b9d-89f4-78fca5f59c10','-','')), 'Mark The Meeple', 'markthemeeple', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('544fe86f-0d8e-4b9d-89f4-78fca5f59c11','-','')), 'Mia S Meeples', 'miasmeeples', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('644fe86f-0d8e-4b9d-89f4-78fca5f59c12','-','')), 'Noah Plays', 'noahplays', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('744fe86f-0d8e-4b9d-89f4-78fca5f59c13','-','')), 'Sophie Strategy', 'sophiestrategy', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('844fe86f-0d8e-4b9d-89f4-78fca5f59c14','-','')), 'Kai Nakamura', 'kaibasil', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('944fe86f-0d8e-4b9d-89f4-78fca5f59c15','-','')), 'Zoe Kim', 'zoeneon', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('a54fe86f-0d8e-4b9d-89f4-78fca5f59c16','-','')), 'Leo Martinez', 'leofusion', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('b54fe86f-0d8e-4b9d-89f4-78fca5f59c17','-','')), 'Aisha Khan', 'aishaeats', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('c54fe86f-0d8e-4b9d-89f4-78fca5f59c18','-','')), 'Jaden Park', 'jadenflavor', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('d54fe86f-0d8e-4b9d-89f4-78fca5f59c19','-','')), 'Maya Lopez', 'mayamixx', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('e54fe86f-0d8e-4b9d-89f4-78fca5f59c20','-','')), 'Theo Nguyen', 'theospice', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('f54fe86f-0d8e-4b9d-89f4-78fca5f59c21','-','')), 'Aria Patel', 'ariabites', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('064fe86f-0d8e-4b9d-89f4-78fca5f59c22','-','')), 'Nico Rossi', 'nicofresh', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('164fe86f-0d8e-4b9d-89f4-78fca5f59c23','-','')), 'Luna Garcia', 'lunastreetfood', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('264fe86f-0d8e-4b9d-89f4-78fca5f59c24','-','')), 'Alessandro Moretti', 'vinomoretti', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('364fe86f-0d8e-4b9d-89f4-78fca5f59c25','-','')), 'Claire Dubois', 'clairevelour', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('464fe86f-0d8e-4b9d-89f4-78fca5f59c26','-','')), 'Julien Laurent', 'jlreserve', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('564fe86f-0d8e-4b9d-89f4-78fca5f59c27','-','')), 'Sofia Ricci', 'sofiawinecraft', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('664fe86f-0d8e-4b9d-89f4-78fca5f59c28','-','')), 'Etienne Marchand', 'etiennefine', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('764fe86f-0d8e-4b9d-89f4-78fca5f59c29','-','')), 'Isabella Conti', 'bellavine', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('864fe86f-0d8e-4b9d-89f4-78fca5f59c30','-','')), 'Marc Leclerc', 'marc_cellar', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('964fe86f-0d8e-4b9d-89f4-78fca5f59c31','-','')), 'Camille Rousseau', 'camillepairing', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('a64fe86f-0d8e-4b9d-89f4-78fca5f59c32','-','')), 'Luca Bianchi', 'lucasommelier', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('b64fe86f-0d8e-4b9d-89f4-78fca5f59c33','-','')), 'Amelie Garnier', 'amelievelvet', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('c64fe86f-0d8e-4b9d-89f4-78fca5f59c34','-','')), 'Victor Delacroix', 'vdwinehouse', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'STAFF'),
(UNHEX(REPLACE('d64fe86f-0d8e-4b9d-89f4-78fca5f59c35','-','')), 'Renata Silva', 'renatavino', '$2a$10$FV.6zSsl55.lfvxYlcLEC.vS4GD0eTSiIrfOTWfGfYy4iQD1eRAc2', 'MANAGER');

INSERT INTO `restaurant` (`id`, `name`)
VALUES
(UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 'Tabletop Cafe'),
(UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), 'Neon Basil'),
(UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), 'Velour and Vine');

INSERT INTO `opening_hour` (`id`, `restaurant_id`, `day_of_week`, `open_time`, `close_time`, `is_closed`)
VALUES
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 1, '11:00:00', '23:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 2, '11:00:00', '23:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 3, '11:00:00', '23:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 4, '11:00:00', '23:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 5, '11:00:00', '23:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 6, '11:00:00', '23:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 7, '11:00:00', '20:00:00', b'0'),

(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), 1, '11:00:00', '22:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), 2, '11:00:00', '22:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), 3, '11:00:00', '22:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), 4, '11:00:00', '23:59:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), 5, '11:00:00', '23:59:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), 6, '11:00:00', '23:59:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), 7, '11:00:00', '20:00:00', b'0'),

(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), 1, '17:00:00', '23:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), 2, '17:00:00', '23:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), 3, '17:00:00', '23:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), 4, '17:00:00', '23:00:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), 5, '17:00:00', '23:59:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), 6, '17:00:00', '23:59:00', b'0'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), 7, '16:00:00', '22:00:00', b'0');

INSERT INTO `opening_hour_override` (`id`, `restaurant_id`, `service_date`, `open_time`, `close_time`, `is_closed`)
SELECT UNHEX(REPLACE(UUID(),'-','')), r.id, d.service_date, d.open_time, d.close_time, d.is_closed
FROM `restaurant` r
JOIN (
    SELECT DATE('2026-05-01') AS service_date, '00:00:00' AS open_time, '00:00:00' AS close_time, b'1' AS is_closed
    UNION ALL SELECT DATE('2026-08-20'), '00:00:00', '00:00:00', b'1'
    UNION ALL SELECT DATE('2026-10-23'), '11:00:00', '18:00:00', b'1'
    UNION ALL SELECT DATE('2026-11-01'), '00:00:00', '00:00:00', b'1'
    UNION ALL SELECT DATE('2026-12-25'), '00:00:00', '00:00:00', b'1'
    UNION ALL SELECT DATE('2026-12-26'), '00:00:00', '00:00:00', b'1'
    UNION ALL SELECT DATE('2026-12-31'), '11:00:00', '18:00:00', b'0'
) d;

INSERT INTO `worker` (`id`, `restaurant_id`, `user_id`, `name`, `role`)
VALUES
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('e44fe86f-0d8e-4b9d-89f4-78fca5f59c04','-','')), 'Ben S Boardroom', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('f44fe86f-0d8e-4b9d-89f4-78fca5f59c05','-','')), 'Dan Rolls', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('044fe86f-0d8e-4b9d-89f4-78fca5f59c06','-','')), 'Dice With Alex', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('144fe86f-0d8e-4b9d-89f4-78fca5f59c07','-','')), 'Emma Draws', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('244fe86f-0d8e-4b9d-89f4-78fca5f59c08','-','')), 'Lily Luck', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('344fe86f-0d8e-4b9d-89f4-78fca5f59c09','-','')), 'Luca Level Up', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('444fe86f-0d8e-4b9d-89f4-78fca5f59c10','-','')), 'Mark The Meeple', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('544fe86f-0d8e-4b9d-89f4-78fca5f59c11','-','')), 'Mia S Meeples', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('c44fe86f-0d8e-4b9d-89f4-78fca5f59c02','-','')), 'Lakatos Chris', 'MANAGER'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('644fe86f-0d8e-4b9d-89f4-78fca5f59c12','-','')), 'Noah Plays', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('744fe86f-0d8e-4b9d-89f4-78fca5f59c13','-','')), 'Sophie Strategy', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('d44fe86f-0d8e-4b9d-89f4-78fca5f59c03','-','')), 'Zoe Crit', 'MANAGER'),

(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('844fe86f-0d8e-4b9d-89f4-78fca5f59c14','-','')), 'Kai Nakamura', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('944fe86f-0d8e-4b9d-89f4-78fca5f59c15','-','')), 'Zoe Kim', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('a54fe86f-0d8e-4b9d-89f4-78fca5f59c16','-','')), 'Leo Martinez', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('b54fe86f-0d8e-4b9d-89f4-78fca5f59c17','-','')), 'Aisha Khan', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('c54fe86f-0d8e-4b9d-89f4-78fca5f59c18','-','')), 'Jaden Park', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('d54fe86f-0d8e-4b9d-89f4-78fca5f59c19','-','')), 'Maya Lopez', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('e54fe86f-0d8e-4b9d-89f4-78fca5f59c20','-','')), 'Theo Nguyen', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('f54fe86f-0d8e-4b9d-89f4-78fca5f59c21','-','')), 'Aria Patel', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('064fe86f-0d8e-4b9d-89f4-78fca5f59c22','-','')), 'Nico Rossi', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('164fe86f-0d8e-4b9d-89f4-78fca5f59c23','-','')), 'Luna Garcia', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('c44fe86f-0d8e-4b9d-89f4-78fca5f59c02','-','')), 'Lakatos Chris', 'MANAGER'),

(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('264fe86f-0d8e-4b9d-89f4-78fca5f59c24','-','')), 'Alessandro Moretti', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('364fe86f-0d8e-4b9d-89f4-78fca5f59c25','-','')), 'Claire Dubois', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('464fe86f-0d8e-4b9d-89f4-78fca5f59c26','-','')), 'Julien Laurent', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('564fe86f-0d8e-4b9d-89f4-78fca5f59c27','-','')), 'Sofia Ricci', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('664fe86f-0d8e-4b9d-89f4-78fca5f59c28','-','')), 'Etienne Marchand', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('764fe86f-0d8e-4b9d-89f4-78fca5f59c29','-','')), 'Isabella Conti', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('864fe86f-0d8e-4b9d-89f4-78fca5f59c30','-','')), 'Marc Leclerc', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('964fe86f-0d8e-4b9d-89f4-78fca5f59c31','-','')), 'Camille Rousseau', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('a64fe86f-0d8e-4b9d-89f4-78fca5f59c32','-','')), 'Luca Bianchi', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('b64fe86f-0d8e-4b9d-89f4-78fca5f59c33','-','')), 'Amelie Garnier', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('c64fe86f-0d8e-4b9d-89f4-78fca5f59c34','-','')), 'Victor Delacroix', 'STAFF'),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('d64fe86f-0d8e-4b9d-89f4-78fca5f59c35','-','')), 'Renata Silva', 'MANAGER');

INSERT INTO `floor` (`id`, `restaurant_id`, `name`, `width`, `height`, `canvas_zoom`, `canvas_pos_x`, `canvas_pos_y`)
VALUES
(UNHEX(REPLACE('33542ef0-a83f-4dc8-bb3e-c0ddbeb21f88','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 'Floor 1', 600, 400, 1.00, -457, 634),
(UNHEX(REPLACE('f74bfc00-00d7-4fed-963e-8d22c262a0b2','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 'Floor 2', 600, 400, 1.00, -518, 652),
(UNHEX(REPLACE('cbead039-a38a-41bf-8d58-6f1668074458','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), 'Floor 3', 600, 400, 1.00, -518, 652),
(UNHEX(REPLACE('b5b34ece-f399-4220-a637-8537cb3c4458','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), 'Lobby and Terrace', NULL, NULL, 1.00, -308, 101),
(UNHEX(REPLACE('47e91963-c722-4800-8580-c1ed4bc92c8a','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), 'Second Floor', NULL, NULL, 1.00, 221, 237),
(UNHEX(REPLACE('1b77b0f5-fe69-2073-75e1-f230a7bad9ce','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), 'Main Hall', 2000, 1300, 1.00, 160, 90);

CREATE TEMPORARY TABLE tmp_seq (
    n INT NOT NULL PRIMARY KEY
);

INSERT INTO tmp_seq (n)
VALUES (1),(2),(3),(4),(5),(6),(7),(8),(9),(10),(11),(12),(13),(14),(15),(16);

INSERT INTO `floor_object` (`id`, `floor_id`, `type`, `x`, `y`, `width`, `height`, `rotation`, `scale_x`, `scale_y`, `metadata`)
SELECT
    UNHEX(REPLACE(UUID(),'-','')),
    UNHEX(REPLACE('33542ef0-a83f-4dc8-bb3e-c0ddbeb21f88','-','')),
    'large_table',
    60 + ((n - 1) % 5) * 270,
    -80 + FLOOR((n - 1) / 5) * 196,
    140,
    80,
    0,
    1,
    1,
    JSON_OBJECT('label', CONCAT('TBC-F1-T', LPAD(n, 2, '0')), 'seats', 8, 'anchor', 'top-left', 'fillColor', NULL, 'strokeColor', NULL, 'orders', JSON_ARRAY(), 'reservations', JSON_ARRAY(), 'manualOccupiedUntil', NULL)
FROM tmp_seq
WHERE n <= 10;

INSERT INTO `floor_object` (`id`, `floor_id`, `type`, `x`, `y`, `width`, `height`, `rotation`, `scale_x`, `scale_y`, `metadata`)
SELECT
    UNHEX(REPLACE(UUID(),'-','')),
    UNHEX(REPLACE('f74bfc00-00d7-4fed-963e-8d22c262a0b2','-','')),
    'round_table',
    100 + ((n - 1) % 4) * 220,
    -40 + FLOOR((n - 1) / 4) * 210,
    90,
    90,
    0,
    1,
    1,
    JSON_OBJECT('label', CONCAT('TBC-F2-T', LPAD(n, 2, '0')), 'seats', 6, 'anchor', 'top-left', 'fillColor', NULL, 'strokeColor', NULL, 'orders', JSON_ARRAY(), 'reservations', JSON_ARRAY(), 'manualOccupiedUntil', NULL)
FROM tmp_seq
WHERE n <= 8;

INSERT INTO `floor_object` (`id`, `floor_id`, `type`, `x`, `y`, `width`, `height`, `rotation`, `scale_x`, `scale_y`, `metadata`)
SELECT
    UNHEX(REPLACE(UUID(),'-','')),
    UNHEX(REPLACE('cbead039-a38a-41bf-8d58-6f1668074458','-','')),
    'square_table',
    120 + ((n - 1) % 4) * 220,
    20 + FLOOR((n - 1) / 4) * 220,
    90,
    90,
    0,
    1,
    1,
    JSON_OBJECT('label', CONCAT('TBC-F3-T', LPAD(n, 2, '0')), 'seats', 4, 'anchor', 'top-left', 'fillColor', NULL, 'strokeColor', NULL, 'orders', JSON_ARRAY(), 'reservations', JSON_ARRAY(), 'manualOccupiedUntil', NULL)
FROM tmp_seq
WHERE n <= 8;

INSERT INTO `floor_object` (`id`, `floor_id`, `type`, `x`, `y`, `width`, `height`, `rotation`, `scale_x`, `scale_y`, `metadata`)
SELECT
    UNHEX(REPLACE(UUID(),'-','')),
    UNHEX(REPLACE('b5b34ece-f399-4220-a637-8537cb3c4458','-','')),
    'round_table',
    380 + ((n - 1) % 5) * 120,
    0 + FLOOR((n - 1) / 5) * 230,
    80,
    80,
    0,
    1,
    1,
    JSON_OBJECT('label', CONCAT('NB-L1-T', LPAD(n, 2, '0')), 'seats', 4, 'anchor', 'top-left', 'fillColor', NULL, 'strokeColor', NULL, 'orders', JSON_ARRAY(), 'reservations', JSON_ARRAY(), 'manualOccupiedUntil', NULL)
FROM tmp_seq
WHERE n <= 10;

INSERT INTO `floor_object` (`id`, `floor_id`, `type`, `x`, `y`, `width`, `height`, `rotation`, `scale_x`, `scale_y`, `metadata`)
SELECT
    UNHEX(REPLACE(UUID(),'-','')),
    UNHEX(REPLACE('47e91963-c722-4800-8580-c1ed4bc92c8a','-','')),
    'square_table',
    -30 + ((n - 1) % 5) * 170,
    20 + FLOOR((n - 1) / 5) * 180,
    80,
    80,
    0,
    1,
    1,
    JSON_OBJECT('label', CONCAT('NB-L2-T', LPAD(n, 2, '0')), 'seats', 4, 'anchor', 'top-left', 'fillColor', NULL, 'strokeColor', NULL, 'orders', JSON_ARRAY(), 'reservations', JSON_ARRAY(), 'manualOccupiedUntil', NULL)
FROM tmp_seq
WHERE n <= 10;

INSERT INTO `floor_object` (`id`, `floor_id`, `type`, `x`, `y`, `width`, `height`, `rotation`, `scale_x`, `scale_y`, `metadata`)
SELECT
    UNHEX(REPLACE(UUID(),'-','')),
    UNHEX(REPLACE('1b77b0f5-fe69-2073-75e1-f230a7bad9ce','-','')),
    CASE WHEN n % 4 = 0 THEN 'large_table' WHEN n % 2 = 0 THEN 'square_table' ELSE 'round_table' END,
    -120 + ((n - 1) % 8) * 180,
    70 + FLOOR((n - 1) / 8) * 170,
    CASE WHEN n % 4 = 0 THEN 140 ELSE 100 END,
    CASE WHEN n % 4 = 0 THEN 100 ELSE 100 END,
    0,
    1,
    1,
    JSON_OBJECT('label', CONCAT('VV-T', LPAD(n, 2, '0')), 'seats', CASE WHEN n % 4 = 0 THEN 8 ELSE 4 END, 'anchor', 'top-left', 'fillColor', NULL, 'strokeColor', NULL, 'orders', JSON_ARRAY(), 'reservations', JSON_ARRAY(), 'manualOccupiedUntil', NULL)
FROM tmp_seq
WHERE n <= 16;

INSERT INTO `floor_object` (`id`, `floor_id`, `type`, `x`, `y`, `width`, `height`, `rotation`, `scale_x`, `scale_y`, `metadata`)
VALUES
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('33542ef0-a83f-4dc8-bb3e-c0ddbeb21f88','-','')), 'stairs', 1300, -260, 100, 80, 0, 1, 1, JSON_OBJECT('label','Stairs','seats',0,'anchor','top-left','fillColor',NULL,'strokeColor',NULL,'orders',JSON_ARRAY(),'reservations',JSON_ARRAY(),'manualOccupiedUntil',NULL)),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('33542ef0-a83f-4dc8-bb3e-c0ddbeb21f88','-','')), 'toilet_icon', 1088, 150, 80, 80, 0, 1, 1, JSON_OBJECT('label','WC','seats',0,'anchor','top-left','fillColor',NULL,'strokeColor',NULL,'orders',JSON_ARRAY(),'reservations',JSON_ARRAY(),'manualOccupiedUntil',NULL)),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('b5b34ece-f399-4220-a637-8537cb3c4458','-','')), 'stairs', 280, 320, 100, 80, 0, 0.4, 1, JSON_OBJECT('label','Stairs','seats',0,'anchor','top-left','fillColor',NULL,'strokeColor',NULL,'orders',JSON_ARRAY(),'reservations',JSON_ARRAY(),'manualOccupiedUntil',NULL)),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('b5b34ece-f399-4220-a637-8537cb3c4458','-','')), 'toilet_icon', 1268, 401, 80, 80, 0, 1, 1, JSON_OBJECT('label','WC','seats',0,'anchor','top-left','fillColor',NULL,'strokeColor',NULL,'orders',JSON_ARRAY(),'reservations',JSON_ARRAY(),'manualOccupiedUntil',NULL)),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('1b77b0f5-fe69-2073-75e1-f230a7bad9ce','-','')), 'kitchen_block', 900, -380, 180, 140, 0, 1.5, 1.5, JSON_OBJECT('label','Kitchen','seats',0,'anchor','top-left','fillColor',NULL,'strokeColor',NULL,'orders',JSON_ARRAY(),'reservations',JSON_ARRAY(),'manualOccupiedUntil',NULL)),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('1b77b0f5-fe69-2073-75e1-f230a7bad9ce','-','')), 'bar_desk', 300, -100, 200, 80, 0, 2.8, 1, JSON_OBJECT('label','Bar','seats',0,'anchor','top-left','fillColor',NULL,'strokeColor',NULL,'orders',JSON_ARRAY(),'reservations',JSON_ARRAY(),'manualOccupiedUntil',NULL));

INSERT INTO `menu_folder` (`id`, `restaurant_id`, `parent_folder_id`, `name`, `sort_order`)
VALUES
(UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a11','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), NULL, 'Snacks and Sharables', 1),
(UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a12','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), NULL, 'Light Bites', 2),
(UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a13','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), NULL, 'Bowls and Salads', 3),
(UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a14','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), NULL, 'Sides', 4),
(UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a15','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), NULL, 'Desserts', 5),
(UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a16','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), NULL, 'Drinks', 6),
(UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a17','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a16','-','')), 'Coffee and Hot Drinks', 1),
(UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a18','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a16','-','')), 'Cold Drinks', 2),
(UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a19','-','')), UNHEX(REPLACE('ce280042-4967-4817-a173-3c86a3d5bbc3','-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a16','-','')), 'Fun Drinks', 3),

(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b01','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), NULL, 'Small Plates', 1),
(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b02','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), NULL, 'Bowls and Greens', 2),
(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b03','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), NULL, 'Street and Fusion', 3),
(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b04','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), NULL, 'Sides', 4),
(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b05','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), NULL, 'Desserts', 5),
(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b06','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), NULL, 'Drinks', 6),
(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b07','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b06','-','')), 'Signature Cocktails', 1),
(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b08','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b06','-','')), 'Mocktails', 2),
(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b09','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b06','-','')), 'Beer and Seltzers', 3),
(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b10','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b06','-','')), 'Specialty Drinks', 4),
(UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b11','-','')), UNHEX(REPLACE('29a8c8ae-5bdf-4e5b-a2c9-fc90d2cc78a4','-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b06','-','')), 'Soft Drinks', 5),

(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c01','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), NULL, 'Starters', 1),
(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c02','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), NULL, 'Mains', 2),
(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c03','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), NULL, 'Sides', 3),
(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c04','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), NULL, 'Desserts', 4),
(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c05','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), NULL, 'Cheese and Extras', 5),
(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c06','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), NULL, 'Drinks', 6),
(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c07','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c06','-','')), 'Champagne and Sparkling', 1),
(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c08','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c06','-','')), 'White Wine', 2),
(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c09','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c06','-','')), 'Red Wine', 3),
(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c10','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c06','-','')), 'Signature Cocktails', 4),
(UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c11','-','')), UNHEX(REPLACE('e0f1fe9a-63a9-4ef5-8c1d-342c8ab92235','-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c06','-','')), 'Non Alcoholic', 5);

INSERT INTO `menu_item` (`id`, `folder_id`, `name`, `price`, `sort_order`)
VALUES
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a11','-','')), 'Board Game Snack Platter', 14.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a11','-','')), 'Crispy Chicken Tenders with Dips', 10.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a11','-','')), 'Loaded Nachos with Cheese and Jalapenos', 9.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a11','-','')), 'Mozzarella Sticks with Marinara', 8.00, 4),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a12','-','')), 'Classic Club Sandwich', 11.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a12','-','')), 'Grilled Cheese Sandwich', 7.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a12','-','')), 'Ham and Cheese Toastie', 8.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a12','-','')), 'Veggie Wrap with Hummus', 9.00, 4),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a13','-','')), 'Caesar Salad', 9.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a13','-','')), 'Chicken Caesar Salad', 12.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a13','-','')), 'Pasta Alfredo', 11.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a13','-','')), 'Pesto Chicken Pasta', 13.00, 4),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a14','-','')), 'French Fries', 4.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a14','-','')), 'Sweet Potato Fries', 6.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a15','-','')), 'Chocolate Brownie with Ice Cream', 6.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a15','-','')), 'Milkshake Vanilla Chocolate Strawberry', 6.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a15','-','')), 'Waffles with Syrup and Berries', 7.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a17','-','')), 'Americano', 3.50, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a17','-','')), 'Cappuccino', 4.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a17','-','')), 'Espresso', 3.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a17','-','')), 'Hot Chocolate', 4.00, 4),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a17','-','')), 'Latte', 4.50, 5),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a18','-','')), 'Fresh Lemonade', 4.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a18','-','')), 'Iced Coffee', 4.50, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a18','-','')), 'Iced Latte', 5.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a18','-','')), 'Soft Drinks', 3.00, 4),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a19','-','')), 'Critical Hit Energy Drink Mix', 5.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a19','-','')), 'Level Up Milkshake', 7.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('09e09cb8-973f-4335-8b41-5f9033df4a19','-','')), 'Mana Potion Blueberry Soda', 5.00, 3),

(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b01','-','')), 'Bao Buns with Crispy Pork', 11.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b01','-','')), 'Avocado Tartare with Lime', 10.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b01','-','')), 'Spicy Tuna Crispy Rice', 13.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b02','-','')), 'Green Goddess Salad', 11.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b02','-','')), 'Teriyaki Salmon Bowl', 16.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b02','-','')), 'Miso Glazed Eggplant Bowl', 13.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b02','-','')), 'Korean Fried Chicken Bowl', 15.00, 4),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b03','-','')), 'Kimchi Quesadilla', 12.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b03','-','')), 'Truffle Ramen', 15.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b03','-','')), 'Thai Basil Chicken Tacos', 13.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b04','-','')), 'Sweet Potato Fries with Sriracha Mayo', 6.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b04','-','')), 'Edamame with Sea Salt', 5.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b05','-','')), 'Matcha Cheesecake', 7.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b05','-','')), 'Mango Sticky Rice', 7.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b05','-','')), 'Coconut Ice Cream', 6.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b07','-','')), 'Yuzu Mojito', 12.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b07','-','')), 'Lychee Martini', 13.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b07','-','')), 'Matcha Gin Fizz', 12.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b08','-','')), 'Ginger Lime Spritz', 8.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b08','-','')), 'Cucumber Cooler', 8.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b09','-','')), 'Craft Beer Rotating', 6.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b09','-','')), 'Hard Seltzer', 7.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b10','-','')), 'Iced Matcha Latte', 6.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b10','-','')), 'Thai Iced Tea', 5.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b10','-','')), 'Cold Brew Coffee', 5.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b11','-','')), 'Kombucha', 6.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('29e09cb8-973f-4335-8b41-5f9033df4b11','-','')), 'Sparkling Water', 4.00, 2),

(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c01','-','')), 'Oysters with Champagne Mignonette', 24.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c01','-','')), 'Seared Foie Gras with Fig Compote', 28.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c01','-','')), 'Truffle Burrata with Heirloom Tomatoes', 19.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c02','-','')), 'Filet Mignon with Red Wine Reduction', 42.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c02','-','')), 'Herb Crusted Rack of Lamb', 39.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c02','-','')), 'Lobster Risotto with Saffron', 36.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c02','-','')), 'Duck Breast with Cherry Gastrique', 34.00, 4),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c03','-','')), 'Truffle Mashed Potatoes', 9.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c03','-','')), 'Grilled Asparagus with Lemon Zest', 8.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c04','-','')), 'Dark Chocolate Fondant', 12.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c04','-','')), 'Vanilla Bean Creme Brulee', 11.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c04','-','')), 'Pear and Almond Tart', 12.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c05','-','')), 'Artisanal Cheese Board', 18.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c05','-','')), 'Caviar Service', 55.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c05','-','')), 'Freshly Baked Brioche with Cultured Butter', 7.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c07','-','')), 'House Champagne Glass', 14.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c07','-','')), 'Brut Champagne Bottle', 85.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c07','-','')), 'Prosecco Superiore', 10.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c08','-','')), 'Sauvignon Blanc', 9.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c08','-','')), 'Chardonnay Oak Aged', 11.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c09','-','')), 'Pinot Noir', 10.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c09','-','')), 'Cabernet Sauvignon', 12.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c10','-','')), 'French 75', 13.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c10','-','')), 'Elderflower Martini', 14.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c10','-','')), 'Smoked Old Fashioned', 15.00, 3),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c11','-','')), 'Sparkling Water', 5.00, 1),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c11','-','')), 'Fresh Pressed Juice', 6.00, 2),
(UNHEX(REPLACE(UUID(),'-','')), UNHEX(REPLACE('39e09cb8-973f-4335-8b41-5f9033df4c11','-','')), 'Espresso', 4.00, 3);

CREATE TEMPORARY TABLE tmp_reservable_tables AS
SELECT
    f.restaurant_id,
    fo.id AS table_object_id,
    ROW_NUMBER() OVER (PARTITION BY f.restaurant_id ORDER BY f.name, fo.x, fo.y, fo.id) AS rn
FROM `floor_object` fo
JOIN `floor` f ON f.id = fo.floor_id
WHERE fo.type IN ('square_table', 'round_table', 'large_table');

CREATE TEMPORARY TABLE tmp_menu_pick AS
SELECT
    mf.restaurant_id,
    mi.name,
    mi.price,
    ROW_NUMBER() OVER (PARTITION BY mf.restaurant_id ORDER BY mi.sort_order, mi.name) AS rn
FROM `menu_item` mi
JOIN `menu_folder` mf ON mf.id = mi.folder_id;

INSERT INTO `reservation` (`id`, `table_object_id`, `guest_name`, `party_size`, `start_at`, `end_at`, `note`)
SELECT
    UNHEX(REPLACE(UUID(),'-','')),
    rt.table_object_id,
    CONCAT(
        ELT(((DAYOFYEAR(d.service_date) + s.n) % 20) + 1,
            'Alex','Mia','Noah','Lena','Ethan','Olivia','Daniel','Sophie','Marco','Julia',
            'Peter','Anna','Victor','Elena','Chris','Nina','Leo','Dora','Simon','Greta'
        ),
        ' ',
        ELT(((DAYOFYEAR(d.service_date) * s.n) % 20) + 1,
            'Harper','Miller','Rossi','Nagy','Kovac','Silva','Martinez','Kim','Dubois','Bianchi',
            'Moretti','Garcia','Lopez','Nguyen','Patel','Laurent','Rousseau','Conti','Delacroix','Park'
        ),
        ' ', LPAD(s.n, 2, '0')
    ),
    2 + (s.n % 5),
    TIMESTAMP(
        d.service_date,
        COALESCE(o.open_time, oh.open_time)
    ) + INTERVAL ((s.n - 1) * 15) MINUTE,
    TIMESTAMP(
        d.service_date,
        COALESCE(o.open_time, oh.open_time)
    ) + INTERVAL ((s.n - 1) * 15 + 75) MINUTE,
    CONCAT(
        ELT(((DAYOFYEAR(d.service_date) + s.n) % 10) + 1,
            'Birthday setup requested',
            'Window seating preferred',
            'Allergic to peanuts',
            'Celebrating promotion',
            'Quiet corner requested',
            'Board game evening',
            'Wine pairing interest',
            'Needs high chair',
            'Anniversary dinner',
            'Late arrival expected'
        ),
        ' - slot ', s.n,
        ' on ', DATE_FORMAT(d.service_date, '%Y-%m-%d')
    )
FROM `restaurant` r
JOIN (
    SELECT DATE_ADD('2026-04-01', INTERVAL n DAY) AS service_date
    FROM (
        SELECT (u.n + t.n * 10 + h.n * 100) AS n
        FROM (SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) u
        CROSS JOIN (SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) t
        CROSS JOIN (SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2) h
    ) nn
    WHERE n <= DATEDIFF('2026-07-01', '2026-04-01')
) d
JOIN tmp_seq s ON s.n <= 15
JOIN `opening_hour` oh
  ON oh.restaurant_id = r.id
 AND oh.day_of_week = CASE DAYOFWEEK(d.service_date) WHEN 1 THEN 7 ELSE DAYOFWEEK(d.service_date) - 1 END
JOIN tmp_reservable_tables rt
  ON rt.restaurant_id = r.id
 AND rt.rn = s.n
LEFT JOIN `opening_hour_override` o
  ON o.restaurant_id = r.id
 AND o.service_date = d.service_date
WHERE COALESCE(CAST(o.is_closed AS UNSIGNED), CAST(oh.is_closed AS UNSIGNED)) = 0
  AND TIMESTAMP(d.service_date, COALESCE(o.open_time, oh.open_time)) + INTERVAL ((s.n - 1) * 15 + 75) MINUTE
      <= TIMESTAMP(d.service_date, COALESCE(o.close_time, oh.close_time));

CREATE TEMPORARY TABLE tmp_order_source AS
SELECT
    r.id AS reservation_id,
    f.restaurant_id,
    r.table_object_id,
    r.start_at,
    r.end_at,
    (SELECT w.id FROM `worker` w WHERE w.restaurant_id = f.restaurant_id ORDER BY w.role DESC, w.name ASC LIMIT 1) AS worker_id,
    CASE WHEN r.start_at < TIMESTAMP('2026-04-22 00:00:00') THEN 'PAID' ELSE 'OPEN' END AS order_status
FROM `reservation` r
JOIN `floor_object` fo ON fo.id = r.table_object_id
JOIN `floor` f ON f.id = fo.floor_id
WHERE r.start_at >= TIMESTAMP('2026-04-01 00:00:00')
  AND r.start_at < TIMESTAMP('2026-07-02 00:00:00');

CREATE TEMPORARY TABLE tmp_orders_created AS
SELECT
    UNHEX(REPLACE(UUID(),'-','')) AS order_id,
    reservation_id,
    restaurant_id,
    table_object_id,
    worker_id,
    order_status,
    start_at,
    end_at
FROM tmp_order_source;

INSERT INTO `table_order` (`id`, `table_object_id`, `worker_id`, `status`, `created_at`, `closed_at`)
SELECT
    order_id,
    table_object_id,
    worker_id,
    order_status,
    start_at,
    CASE WHEN order_status = 'PAID' THEN end_at ELSE NULL END
FROM tmp_orders_created;

INSERT INTO `table_order_line` (
    `id`, `table_order_id`, `item_name`, `quantity`, `unit_price`, `note`,
    `placed_by_worker_id`, `placed_by_worker_name_snapshot`, `status`, `status_updated_at`,
    `in_progress_at`, `in_prep_at`, `ready_for_server_at`, `served_at`, `created_at`
)
SELECT
    UNHEX(REPLACE(UUID(),'-','')),
    o.order_id,
    mp.name,
    1 + (DAYOFMONTH(o.start_at) % 2),
    mp.price,
    CONCAT('Chef sequence A - ', DATE_FORMAT(o.start_at, '%Y-%m-%d')),
    o.worker_id,
    w.name,
    CASE WHEN o.order_status = 'PAID' THEN 'SERVED' ELSE 'PENDING' END,
    o.start_at,
    CASE WHEN o.order_status = 'PAID' THEN o.start_at + INTERVAL 10 MINUTE ELSE NULL END,
    CASE WHEN o.order_status = 'PAID' THEN o.start_at + INTERVAL 20 MINUTE ELSE NULL END,
    CASE WHEN o.order_status = 'PAID' THEN o.start_at + INTERVAL 40 MINUTE ELSE NULL END,
    CASE WHEN o.order_status = 'PAID' THEN o.start_at + INTERVAL 55 MINUTE ELSE NULL END,
    o.start_at
FROM tmp_orders_created o
JOIN tmp_menu_pick mp
  ON mp.restaurant_id = o.restaurant_id
 AND mp.rn = (MOD(DAYOFYEAR(o.start_at), 8) + 1)
LEFT JOIN `worker` w ON w.id = o.worker_id;

INSERT INTO `table_order_line` (
    `id`, `table_order_id`, `item_name`, `quantity`, `unit_price`, `note`,
    `placed_by_worker_id`, `placed_by_worker_name_snapshot`, `status`, `status_updated_at`,
    `in_progress_at`, `in_prep_at`, `ready_for_server_at`, `served_at`, `created_at`
)
SELECT
    UNHEX(REPLACE(UUID(),'-','')),
    o.order_id,
    mp.name,
    1,
    mp.price,
    CONCAT('Chef sequence B - ', DATE_FORMAT(o.start_at, '%Y-%m-%d')),
    o.worker_id,
    w.name,
    CASE WHEN o.order_status = 'PAID' THEN 'SERVED' ELSE 'PENDING' END,
    o.start_at + INTERVAL 5 MINUTE,
    CASE WHEN o.order_status = 'PAID' THEN o.start_at + INTERVAL 15 MINUTE ELSE NULL END,
    CASE WHEN o.order_status = 'PAID' THEN o.start_at + INTERVAL 25 MINUTE ELSE NULL END,
    CASE WHEN o.order_status = 'PAID' THEN o.start_at + INTERVAL 45 MINUTE ELSE NULL END,
    CASE WHEN o.order_status = 'PAID' THEN o.start_at + INTERVAL 60 MINUTE ELSE NULL END,
    o.start_at + INTERVAL 5 MINUTE
FROM tmp_orders_created o
JOIN tmp_menu_pick mp
  ON mp.restaurant_id = o.restaurant_id
 AND mp.rn = (MOD(DAYOFYEAR(o.start_at) + 3, 8) + 1)
LEFT JOIN `worker` w ON w.id = o.worker_id;

DROP TEMPORARY TABLE IF EXISTS tmp_orders_created;
DROP TEMPORARY TABLE IF EXISTS tmp_order_source;
DROP TEMPORARY TABLE IF EXISTS tmp_menu_pick;
DROP TEMPORARY TABLE IF EXISTS tmp_reservable_tables;
DROP TEMPORARY TABLE IF EXISTS tmp_seq;


