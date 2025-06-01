    - changeSet:
    id: 2
    author: telligentadmin
    changes:
      - createProcedure:
          procedureName: create_emp_proc
          procedureBody: |
CREATE PROCEDURE create_emp_proc()
BEGIN
INSERT INTO person_his (empid, first_name, last_name, middle_name, serial_no, ssn, birth_date, effective_date, created_by, created_date, updated_by, updated_date, picture)
VALUES (NEW.empid, NEW.first_name, NEW.last_name, NEW.middle_name, NEW.serial_no, NEW.ssn, NEW.birth_date, NEW.effective_date, NEW.created_by, NEW.created_date, NEW.updated_by, NEW.updated_date, NEW.picture);-- your logic here
END;
