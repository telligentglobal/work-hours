DELIMITER ;;

DROP TRIGGER IF EXISTS `telligent_service`.`compensation_AFTER_INSERT`;

CREATE TRIGGER `telligent_service`.`compensation_AFTER_INSERT`
    AFTER INSERT ON `compensation`
    FOR EACH ROW
BEGIN
    INSERT INTO telligent_service.compensation_history (
        emp_id, effective_date, pay_entity, pay_group, pay_structure, job, grade, step,
        pay_type, full_time_equivalent, basic_pay, allowances, gross_pay, comments,
        created_by, created_date, updated_by, updated_date
    )
    VALUES (
               NEW.emp_id, NEW.effective_date, NEW.pay_entity, NEW.pay_group, NEW.pay_structure,
               NEW.job, NEW.grade, NEW.step, NEW.pay_type, NEW.full_time_equivalent, NEW.basic_pay,
               NEW.allowances, NEW.gross_pay, NEW.comments, NEW.created_by, NEW.created_date,
               NEW.updated_by, NEW.updated_date
           );
END;;

DROP TRIGGER IF EXISTS `telligent_service`.`compensation_AFTER_UPDATE`;

CREATE TRIGGER `telligent_service`.`compensation_AFTER_UPDATE`
    AFTER UPDATE ON `compensation`
    FOR EACH ROW
BEGIN
    INSERT INTO telligent_service.compensation_history (
        emp_id, effective_date, pay_entity, pay_group, pay_structure, job, grade, step,
        pay_type, full_time_equivalent, basic_pay, allowances, gross_pay, comments,
        created_by, created_date, updated_by, updated_date
    )
    VALUES (
               NEW.emp_id, NEW.effective_date, NEW.pay_entity, NEW.pay_group, NEW.pay_structure,
               NEW.job, NEW.grade, NEW.step, NEW.pay_type, NEW.full_time_equivalent, NEW.basic_pay,
               NEW.allowances, NEW.gross_pay, NEW.comments, NEW.created_by, NEW.created_date,
               NEW.updated_by, NEW.updated_date
           );
END;;

DELIMITER ;
