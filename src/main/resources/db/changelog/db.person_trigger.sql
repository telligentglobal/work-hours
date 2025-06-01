DROP TRIGGER IF EXISTS `telligent_service`.`person_AFTER_INSERT`;

DELIMITER $$
USE `telligent_service`$$
CREATE DEFINER = CURRENT_USER TRIGGER `telligent_service`.`person_AFTER_INSERT` AFTER INSERT ON `person` FOR EACH ROW
BEGIN
	 INSERT INTO telligent_service.person_history (emp_id, effective_date, first_name, last_name, middle_name, serial_no, ssn, birth_date,picture,created_by, created_date, updated_by, updated_date)
        values(NEW.emp_id, NEW.effective_date, NEW.first_name, NEW.last_name, NEW.middle_name, NEW.serial_no, NEW.ssn, NEW.birth_date,NEW.picture,NEW.created_by, NEW.created_date, NEW.updated_by, NEW.updated_date);
END$$
DELIMITER ;
DROP TRIGGER IF EXISTS `telligent_service`.`person_AFTER_UPDATE`;

DELIMITER $$
USE `telligent_service`$$
CREATE DEFINER = CURRENT_USER TRIGGER `telligent_service`.`person_AFTER_UPDATE` AFTER UPDATE ON `person` FOR EACH ROW
BEGIN
	 INSERT INTO telligent_service.person_history (emp_id, effective_date, first_name, last_name, middle_name, serial_no, ssn, birth_date,picture,created_by, created_date, updated_by, updated_date)
        values(NEW.emp_id, NEW.effective_date, NEW.first_name, NEW.last_name, NEW.middle_name, NEW.serial_no, NEW.ssn, NEW.birth_date,NEW.picture,NEW.created_by, NEW.created_date, NEW.updated_by, NEW.updated_date);
END$$
DELIMITER ;