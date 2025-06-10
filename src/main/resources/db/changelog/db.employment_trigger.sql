DROP TRIGGER IF EXISTS `telligent_service`.`employment_AFTER_INSERT`;

DELIMITER $$
USE `telligent_service`$$
CREATE DEFINER = CURRENT_USER TRIGGER `telligent_service`.`employment_AFTER_INSERT` AFTER INSERT ON `employment` FOR EACH ROW
BEGIN
	 INSERT INTO telligent_service.employment_history (emp_id, effective_date, status_id,change_reason_id,classification_id,category_id,hire_date,termination_date,projected_retirement_date,actual_retirement_date,comments,created_by, created_date, updated_by, updated_date)
        values(NEW.emp_id, NEW.effective_date, NEW.status_id,NEW.change_reason_id,NEW.classification_id,NEW.category_id,NEW.hire_date,NEW.termination_date,NEW.projected_retirement_date,NEW.actual_retirement_date,NEW.comments,NEW.created_by, NEW.created_date, NEW.updated_by, NEW.updated_date);
END$$
DELIMITER ;
DROP TRIGGER IF EXISTS `telligent_service`.`employment_AFTER_UPDATE`;

DELIMITER $$
USE `telligent_service`$$
CREATE DEFINER = CURRENT_USER TRIGGER `telligent_service`.`employment_AFTER_UPDATE` AFTER UPDATE ON `employment` FOR EACH ROW
BEGIN
	 INSERT INTO telligent_service.employment_history (emp_id, effective_date, status_id,change_reason_id,classification_id,category_id,hire_date,termination_date,projected_retirement_date,actual_retirement_date,comments,created_by, created_date, updated_by, updated_date)
        values(NEW.emp_id, NEW.effective_date, NEW.status_id,NEW.change_reason_id,NEW.classification_id,NEW.category_id,NEW.hire_date,NEW.termination_date,NEW.projected_retirement_date,NEW.actual_retirement_date,NEW.comments,NEW.created_by, NEW.created_date, NEW.updated_by, NEW.updated_date);
END$$
DELIMITER ;