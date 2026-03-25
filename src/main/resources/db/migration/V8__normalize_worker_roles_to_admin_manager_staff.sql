UPDATE `worker`
SET `role` = 'STAFF'
WHERE `role` IN ('WAITER', 'CHEF');

UPDATE `worker`
SET `role` = 'MANAGER'
WHERE `role` = 'MANAGER';

UPDATE `worker`
SET `role` = 'STAFF'
WHERE `role` NOT IN ('ADMIN', 'MANAGER', 'STAFF');
