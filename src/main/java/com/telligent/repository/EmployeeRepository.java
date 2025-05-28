package com.telligent.repository;

import com.telligent.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface EmployeeRepository extends JpaRepository<Person, Long> {

    @Query(value = "select empId,concat(empId, ' - ', first_name,' ', middle_name, ' ' ,last_name) as fullNameWithEmpId from personal;", nativeQuery = true)
    List<Map<String,String>> getEmployees();
}
