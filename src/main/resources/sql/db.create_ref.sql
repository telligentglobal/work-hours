CREATE TABLE `status` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `value` VARCHAR(45) NOT NULL,
  `description` VARCHAR(100) NULL,
  `is_active` TINYINT(1) NULL,
  `updated_date` DATETIME NULL,
  `updated_by` VARCHAR(45) NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `value_UNIQUE` (`value` ASC) VISIBLE);
CREATE TABLE `change_reason` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `value` VARCHAR(45) NOT NULL,
  `description` VARCHAR(100) NULL,
  `is_active` TINYINT(1) NULL,
  `updated_date` DATETIME NULL,
  `updated_by` VARCHAR(45) NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `value_UNIQUE` (`value` ASC) VISIBLE);
CREATE TABLE `classification` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `value` VARCHAR(45) NOT NULL,
  `description` VARCHAR(100) NULL,
  `is_active` TINYINT(1) NULL,
  `updated_date` DATETIME NULL,
  `updated_by` VARCHAR(45) NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `value_UNIQUE` (`value` ASC) VISIBLE);
CREATE TABLE `category` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `value` VARCHAR(45) NOT NULL,
  `description` VARCHAR(100) NULL,
  `is_active` TINYINT(1) NULL,
  `updated_date` DATETIME NULL,
  `updated_by` VARCHAR(45) NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `value_UNIQUE` (`value` ASC) VISIBLE);
CREATE TABLE `job` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `value` VARCHAR(45) NOT NULL,
  `description` VARCHAR(100) NULL,
  `is_active` TINYINT(1) NULL,
  `updated_date` DATETIME NULL,
  `updated_by` VARCHAR(45) NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `value_UNIQUE` (`value` ASC) VISIBLE);
CREATE TABLE `grade` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `value` VARCHAR(45) NOT NULL,
  `description` VARCHAR(100) NULL,
  `is_active` TINYINT(1) NULL,
  `updated_date` DATETIME NULL,
  `updated_by` VARCHAR(45) NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `value_UNIQUE` (`value` ASC) VISIBLE);
CREATE TABLE `step` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `value` VARCHAR(45) NOT NULL,
  `description` VARCHAR(100) NULL,
  `is_active` TINYINT(1) NULL,
  `updated_date` DATETIME NULL,
  `updated_by` VARCHAR(45) NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `value_UNIQUE` (`value` ASC) VISIBLE);
CREATE TABLE `clocks` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `clock_id` VARCHAR(45) DEFAULT '0',
  `alias` VARCHAR(45) DEFAULT NULL,
  `start_date` DATETIME DEFAULT NULL,
  `end_date` DATETIME DEFAULT NULL,
  `updated_date` DATETIME DEFAULT NULL,
  `updated_by` VARCHAR(45) DEFAULT NULL,
  `is_active` TINYINT(1) DEFAULT NULL,
  `value` VARCHAR(45) DEFAULT NULL,
  `description` VARCHAR(45) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_clock_id` (`clock_id`),
  UNIQUE KEY `uk_alias` (`alias`)
) ;
CREATE TABLE `clock_group` (
  `id` int NOT NULL AUTO_INCREMENT,
  `clock_group_id` varchar(45) DEFAULT '0',
  `clock_location` varchar(45) DEFAULT NULL,
  `description` varchar(100) DEFAULT NULL,
  `value` VARCHAR(45) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT NULL,
  `updated_date` datetime DEFAULT NULL,
  `updated_by` varchar(45) DEFAULT NULL,
  `start_date` datetime DEFAULT NULL,
  `end_date` datetime DEFAULT NULL,
  `clock_ids` varchar(1000) DEFAULT NULL,
  `parent_clock_group_id` varchar(45) DEFAULT NULL,
  `is_parent` tinyint(1) DEFAULT NULL,
  `is_dummy` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_clock_group_id` (`clock_group_id`)
);

CREATE TABLE `punch_handling_rules` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `value` VARCHAR(100) DEFAULT NULL,
  `description` VARCHAR(300) DEFAULT NULL,
  `time_calculation_name` VARCHAR(45) DEFAULT NULL,
  `time_calculation_method` VARCHAR(45) DEFAULT NULL,
  `max_shift_hours` FLOAT DEFAULT NULL,
  `no_of_breaks_allowed` INT DEFAULT NULL,
  `min_hours_before_first_break` FLOAT DEFAULT NULL,
  `deduct_first_break_hours` VARCHAR(45) DEFAULT NULL,
  `min_first_break_hours` FLOAT DEFAULT NULL,
  `min_hours_before_second_break` FLOAT DEFAULT NULL,
  `deduct_second_break_hours` VARCHAR(45) DEFAULT NULL,
  `min_second_break_hours` FLOAT DEFAULT NULL,
  `min_hour_before_shift_end` FLOAT DEFAULT NULL,
  `must_arrive_before` VARCHAR(45) DEFAULT NULL,
  `must_not_leave_before` VARCHAR(45) DEFAULT NULL,
  `apply_late_early_rule` TINYINT(1) DEFAULT NULL,
  `shift_start_time_range_from` VARCHAR(45) DEFAULT NULL,
  `shift_start_time_range_to` VARCHAR(45) DEFAULT NULL,
  `break_start_time_range_from` VARCHAR(45) DEFAULT NULL,
  `break_start_time_range_to` VARCHAR(45) DEFAULT NULL,
  `shift_end_time_range_from` VARCHAR(45) DEFAULT NULL,
  `shift_end_time_range_to` VARCHAR(45) DEFAULT NULL,
  `min_no_of_valid_punches` INT DEFAULT NULL,
  `is_active` TINYINT(1) DEFAULT NULL,
  `updated_date` DATETIME DEFAULT NULL,
  `updated_by` VARCHAR(45) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_time_calculation_name` (`time_calculation_name`)
);

CREATE TABLE `attendance_group` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `value` VARCHAR(100) DEFAULT NULL,
  `description` VARCHAR(300) DEFAULT NULL,
  `attendance_group_name` VARCHAR(100) DEFAULT NULL,
  `day_definition` VARCHAR(100) DEFAULT NULL,
  `day_start` TIME DEFAULT NULL,
  `day_end` TIME DEFAULT NULL,
  `day_light_saving` VARCHAR(3) DEFAULT NULL,
  `default_pay_code` VARCHAR(45) DEFAULT NULL,
  `round_backward` VARCHAR(3) DEFAULT NULL,
  `round_forward` VARCHAR(3) DEFAULT NULL,
  `work_days` VARCHAR(100) DEFAULT NULL,
  `week_start` VARCHAR(45) DEFAULT NULL,
  `shift_start` VARCHAR(45) DEFAULT NULL,
  `shift_end` VARCHAR(45) DEFAULT NULL,
  `must_arrive_before` VARCHAR(45) DEFAULT NULL,
  `must_not_leave_before` VARCHAR(45) DEFAULT NULL,
  `holiday_calendar` VARCHAR(45) DEFAULT NULL,
  `pay_by` VARCHAR(45) DEFAULT NULL,
  `minimum` VARCHAR(45) DEFAULT NULL,
  `round` VARCHAR(45) DEFAULT NULL,
  `split_cross_midnight_time` VARCHAR(3) DEFAULT NULL,
  `day_to_credit` VARCHAR(45) DEFAULT NULL,
  `when_to_split` TIME DEFAULT NULL,
  `maximum_hours` FLOAT DEFAULT NULL,
  `is_active` TINYINT DEFAULT NULL,
  `updated_date` datetime DEFAULT NULL,
  `updated_by` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_attendance_group_name` (`attendance_group_name`)
);

CREATE TABLE `attendance_exempt_reason` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `value` varchar(100) DEFAULT NULL,
  `description` varchar(300) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT NULL,
  `updated_date` datetime DEFAULT NULL,
  `updated_by` varchar(45) refDEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_value` (`value`)
) ;
CREATE TABLE `holiday_calendar` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `value` varchar(100) DEFAULT NULL,
  `description` varchar(300) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT NULL,
  `updated_date` datetime DEFAULT NULL,
  `updated_by` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_value` (`value`)
) ;

CREATE TABLE `emp_attendance` (
  `seq_no` INT NOT NULL AUTO_INCREMENT,
  `emp_id` VARCHAR(45) NOT NULL,
  `effective_date` DATETIME DEFAULT NULL,
  `clock_group` VARCHAR(45) DEFAULT NULL,
  `attendance_group` VARCHAR(45) DEFAULT NULL,
  `can_see_self` VARCHAR(45) DEFAULT NULL,
  `attendance_exempt_reason` VARCHAR(45) DEFAULT NULL,
  `time_calculation_group` VARCHAR(45) DEFAULT NULL,
  `comments` VARCHAR(150) DEFAULT NULL,
  `updated_date` DATETIME DEFAULT NULL,
  `updated_by` VARCHAR(45) DEFAULT NULL,
  PRIMARY KEY (`seq_no`)
);

CREATE TABLE `emp_attendance_his` (
  `seq_no` INT NOT NULL AUTO_INCREMENT,
  `emp_id` VARCHAR(45) NOT NULL,
  `effective_date` DATETIME DEFAULT NULL,
  `clock_group` VARCHAR(45) DEFAULT NULL,
  `attendance_group` VARCHAR(45) DEFAULT NULL,
  `can_see_self` VARCHAR(45) DEFAULT NULL,
  `attendance_exempt_reason` VARCHAR(45) DEFAULT NULL,
  `time_calculation_group` VARCHAR(45) DEFAULT NULL,
  `comments` VARCHAR(150) DEFAULT NULL,
  `updated_date` DATETIME DEFAULT NULL,
  `updated_by` VARCHAR(45) DEFAULT NULL,
  PRIMARY KEY (`seq_no`)
);
CREATE TABLE `document_type` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `value` varchar(100) DEFAULT NULL,
  `description` varchar(300) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT NULL,
  `updated_date` datetime DEFAULT NULL,
  `updated_by` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_value` (`value`)
) ;
CREATE TABLE `emp_documents` (
  `seq_no` int NOT NULL AUTO_INCREMENT,
  `emp_id` varchar(100) DEFAULT NULL,
  `document_type` varchar(45) DEFAULT NULL,
  `document_description` varchar(45) DEFAULT NULL,
  `document_name` varchar(100) DEFAULT NULL,
  `document_extension` varchar(100) DEFAULT NULL,
  `document_size` bigint DEFAULT NULL,
  `document` mediumblob,
  `created_date` datetime DEFAULT NULL,
  `created_by` varchar(45) DEFAULT NULL,
  `updated_date` datetime DEFAULT NULL,
  `updated_by` varchar(45) DEFAULT NULL,
  `effective_date` datetime DEFAULT NULL,
  PRIMARY KEY (`seq_no`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;
CREATE TABLE `rate_type` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `value` VARCHAR(45) NOT NULL,
  `description` VARCHAR(100) NULL,
  `is_active` TINYINT(1) NULL,
  `updated_date` DATETIME NULL,
  `updated_by` VARCHAR(45) NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `value_UNIQUE` (`value` ASC) VISIBLE);
 CREATE TABLE `rate_source` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `value` VARCHAR(45) NOT NULL,
    `description` VARCHAR(100) NULL,
    `is_active` TINYINT(1) NULL,
    `updated_date` DATETIME NULL,
    `updated_by` VARCHAR(45) NULL,
    PRIMARY KEY (`id`),
    UNIQUE INDEX `value_UNIQUE` (`value` ASC) VISIBLE);
CREATE TABLE `pay_code` (
  `id` INT UNSIGNED NOT NULL AUTO_INCREMENT,
  `pay_code` VARCHAR(100) NOT NULL,
  `value` VARCHAR(1),
  `start_effective_date` DATETIME DEFAULT NULL,
  `end_effective_date`   DATETIME DEFAULT NULL,
  `taxable`             VARCHAR(5) DEFAULT NULL,
  `over_time_eligible`  VARCHAR(5) DEFAULT NULL,
  `rate_type`   INT NOT NULL,
  `rate_source` INT NOT NULL,
  `rate_amount`   DECIMAL(12,2) DEFAULT NULL,
  `description`   VARCHAR(300) DEFAULT NULL,
  `is_active` TINYINT(1) DEFAULT 1,
  `updated_date` DATETIME DEFAULT NULL,
  `updated_by`   VARCHAR(45) DEFAULT NULL,
  `is_manual_entry_paycode`   TINYINT(1) DEFAULT 0,
  `is_schedule_entry_paycode` TINYINT(1) DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_pay_code` (`pay_code`),
  KEY `idx_pay_code_rate_type_id` (`rate_type`),
  KEY `idx_pay_code_rate_source_id` (`rate_source`),
  CONSTRAINT `fk_pay_code_rate_type`
    FOREIGN KEY (`rate_type`) REFERENCES `rate_type`(`id`)
    ON UPDATE RESTRICT ON DELETE RESTRICT,
  CONSTRAINT `fk_pay_code_rate_source`
    FOREIGN KEY (`rate_source`) REFERENCES `rate_source`(`id`)
    ON UPDATE RESTRICT ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `emp_schedule_entry_details` (
  `id` int NOT NULL AUTO_INCREMENT,
  `job_name` varchar(45) DEFAULT NULL,
  `job_run_date` datetime DEFAULT NULL,
  `run_by` varchar(45) DEFAULT NULL,
  `emp_id` char(45) DEFAULT NULL,
  `punch_date` date DEFAULT NULL,
  `check_in_time` datetime DEFAULT NULL,
  `break_out` datetime DEFAULT NULL,
  `break_in` datetime DEFAULT NULL,
  `break_hours` float DEFAULT NULL,
  `check_out_time` datetime DEFAULT NULL,
  `no_of_valid_punches` int DEFAULT NULL,
  `no_of_reject_punches` int DEFAULT NULL,
  `work_hours` float DEFAULT NULL,
  `comments` varchar(200) DEFAULT NULL,
  `status` varchar(45) DEFAULT NULL,
  `shift_no` int DEFAULT NULL,
  `pay_code` varchar(20) DEFAULT NULL,
  `is_manual` int DEFAULT NULL,
  `org_level1` varchar(45) DEFAULT NULL,
  `org_level2` varchar(45) DEFAULT NULL,
  `org_level3` varchar(45) DEFAULT NULL,
  `org_level4` varchar(45) DEFAULT NULL,
  `team` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB;