ALTER TABLE `opening_hour`
DROP CONSTRAINT `chk_open_close_when_open`;

ALTER TABLE `opening_hour`
ADD CONSTRAINT `chk_open_close_when_open`
CHECK (`is_closed` = 1 OR `close_time` <> `open_time`);

ALTER TABLE `opening_hour_override`
DROP CONSTRAINT `chk_opening_hour_override_open_close_when_open`;

ALTER TABLE `opening_hour_override`
ADD CONSTRAINT `chk_opening_hour_override_open_close_when_open`
CHECK (`is_closed` = 1 OR `close_time` <> `open_time`);
