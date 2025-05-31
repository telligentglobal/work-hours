package com.telligent.repository;

import com.telligent.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface EmployeeRepository extends JpaRepository<Person, Long> {

    @Query(value = "select emp_id as empId,concat(emp_id, ' - ', first_name,' ', middle_name, ' ' ,last_name) as fullNameWithEmpId from person;", nativeQuery = true)
    List<Map<String,String>> getEmployees();
}
