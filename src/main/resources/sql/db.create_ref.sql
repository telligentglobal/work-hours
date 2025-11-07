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