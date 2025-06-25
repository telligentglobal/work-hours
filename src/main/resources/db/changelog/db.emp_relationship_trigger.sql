DROP TRIGGER IF EXISTS `telligent_service`.`emp_relationship_AFTER_INSERT`;

DELIMITER $$
USE `telligent_service`$$
CREATE DEFINER = CURRENT_USER TRIGGER `telligent_service`.`emp_relationship_AFTER_INSERT` AFTER INSERT ON `emp_relationship` FOR EACH ROW
BEGIN
	 INSERT INTO telligent_service.emp_relationship_history (emp_id, effective_date, relative_1, relationship_1, relative_2, relationship_2,relative_3, relationship_3,relative_4, relationship_4,relative_5, relationship_5,created_by, created_date, updated_by, updated_date)
        values(NEW.emp_id, NEW.effective_date, NEW.relative_1, NEW.relationship_1, NEW.relative_2, NEW.relationship_2,NEW.relative_3, NEW.relationship_3,NEW.relative_4, NEW.relationship_4,NEW.relative_5, NEW.relationship_5,NEW.created_by, NEW.created_date, NEW.updated_by, NEW.updated_date);
END$$
DELIMITER ;
DROP TRIGGER IF EXISTS `telligent_service`.`emp_relationship_AFTER_UPDATE`;

DELIMITER $$
USE `telligent_service`$$
CREATE DEFINER = CURRENT_USER TRIGGER `telligent_service`.`emp_relationship_AFTER_UPDATE` AFTER UPDATE ON `emp_relationship` FOR EACH ROW
BEGIN
	 INSERT INTO telligent_service.emp_relationship_history (emp_id, effective_date, relative_1, relationship_1, relative_2, relationship_2,relative_3, relationship_3,relative_4, relationship_4,relative_5, relationship_5,created_by, created_date, updated_by, updated_date)
        values(NEW.emp_id, NEW.effective_date, NEW.relative_1, NEW.relationship_1, NEW.relative_2, NEW.relationship_2,NEW.relative_3, NEW.relationship_3,NEW.relative_4, NEW.relationship_4,NEW.relative_5, NEW.relationship_5,NEW.created_by, NEW.created_date, NEW.updated_by, NEW.updated_date);
END$$
DELIMITER ;