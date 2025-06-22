package com.telligent.repository;

import com.telligent.model.DummyEntity;
import com.telligent.model.reference.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface AdminRepository extends JpaRepository<DummyEntity, Long> {

    @Query(value = "select id, value from city where is_active=1 order by value", nativeQuery = true)
    List<Map<String,String>> getCities();

    @Query(value = "select id, value from city where is_active=1 and state_id= :stateId  order by value", nativeQuery = true)
    List<Map<String,String>> getCitiesInState(@Param("stateId") int stateId);

    @Query(value = "select id, value from state where is_active=1 order by value", nativeQuery = true)
    List<Map<String,String>> getStates();

    @Query(value = "select team_id id, team_name value from team where is_active=1 order by team_name", nativeQuery = true)
    List<Map<String,String>> getTeams();

    @Query(value = "select id, value from pay_group where is_active=1 order by value", nativeQuery = true)
    List<Map<String,String>> getPayGroups();

    @Query(value = "select id, value from pay_entity where is_active=1 order by value", nativeQuery = true)
    List<Map<String,String>> getPayEntities();

    @Query(value = "select pay_structure_name, description from pay_structure where is_active=1 order by description", nativeQuery = true)
    List<Map<String,String>> getPayStructures();

}
