CREATE TABLE `dummy_entity` (
  `id` INT NOT NULL,
  PRIMARY KEY (`id`));
ALTER TABLE `city`
CHANGE COLUMN `isActive` `is_active` TINYINT(1) NULL DEFAULT NULL ;
ALTER TABLE `state`
CHANGE COLUMN `isActive` `is_active` TINYINT(1) NULL DEFAULT NULL ;

ALTER TABLE contact
CHANGE COLUMN city city INT UNSIGNED ,
CHANGE COLUMN state state INT UNSIGNED ;
ALTER TABLE city
ADD PRIMARY KEY (id);
ALTER TABLE state
ADD PRIMARY KEY (id);

ALTER TABLE contact
ADD INDEX `fk_contact_city_idx` (city ASC) VISIBLE,
ADD INDEX `fk_contact_state_idx` (state ASC) VISIBLE;
;
ALTER TABLE contact
ADD CONSTRAINT `fk_contact_city`
  FOREIGN KEY (`city`)
  REFERENCES `city` (`id`)
  ON DELETE NO ACTION
  ON UPDATE NO ACTION,
ADD CONSTRAINT `fk_contact_state`
  FOREIGN KEY (`state`)
  REFERENCES `state` (`id`)
  ON DELETE NO ACTION
  ON UPDATE NO ACTION;


ALTER TABLE contact_history
CHANGE COLUMN city city INT UNSIGNED ,
CHANGE COLUMN state state INT UNSIGNED ;
  
 ALTER TABLE contact_history
 ADD INDEX `fk_contact_history_city_idx` (city ASC) VISIBLE,
 ADD INDEX `fk_contact_history_state_idx` (state ASC) VISIBLE;
 ;
 ALTER TABLE contact_history
 ADD CONSTRAINT `fk_contact_history_city`
   FOREIGN KEY (`city`)
   REFERENCES `city` (`id`)
   ON DELETE NO ACTION
   ON UPDATE NO ACTION,
 ADD CONSTRAINT `fk_contact_history_state`
   FOREIGN KEY (`state`)
   REFERENCES `state` (`id`)
   ON DELETE NO ACTION
   ON UPDATE NO ACTION;

ALTER TABLE `org1`
CHANGE COLUMN `isActive` `is_active` TINYINT(1) NULL DEFAULT NULL ;
ALTER TABLE `org2`
CHANGE COLUMN `isActive` `is_active` TINYINT(1) NULL DEFAULT NULL ;
ALTER TABLE `org3`
CHANGE COLUMN `isActive` `is_active` TINYINT(1) NULL DEFAULT NULL ;
ALTER TABLE `org4`
CHANGE COLUMN `isActive` `is_active` TINYINT(1) NULL DEFAULT NULL ;
ALTER TABLE `team`
CHANGE COLUMN `isActive` `is_active` TINYINT(1) NULL DEFAULT NULL ;
ALTER TABLE `classification`
CHANGE COLUMN `isActive` `is_active` TINYINT(1) NULL DEFAULT NULL ;
ALTER TABLE `relationship`
CHANGE COLUMN `isActive` `is_active` TINYINT(1) NULL DEFAULT NULL ;

