package com.telligent.repository;

import com.telligent.model.hr.EmpSearchRow;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public class EmpSearchRepository {

    private final NamedParameterJdbcTemplate jdbc;

    public EmpSearchRepository(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<EmpSearchRow> search(
            String seqNo,
            String empId,
            String lastName,
            String firstName,
            String middleName,
            String ssn,
            String serialNo,
            String department,
            String team
    ) {
        StringBuilder sql = new StringBuilder("""
      SELECT
        p.seq_no AS seqNo,
        p.emp_id AS empId,
        CONCAT_WS(' ', p.first_name, p.middle_name, p.last_name) AS fullName,
        p.first_name AS firstName,
        p.middle_name AS middleName,
        p.last_name AS lastName,
        p.ssn AS ssn,
        p.serial_no AS serialNo,
        IFNULL(NULLIF(org4.value, ''), 'To be updated') AS department,
        IFNULL(NULLIF(t.team_name, ''), 'To be updated') AS team
      FROM person p
      LEFT JOIN organization o ON o.emp_id = p.emp_id
      LEFT JOIN org4 ON org4.id = o.org_level_4
      LEFT JOIN team t ON t.team_id = o.team
      WHERE 1=1
    """);

        MapSqlParameterSource params = new MapSqlParameterSource();

        // exact match (id)
        if (has(seqNo)) {
            sql.append(" AND p.seq_no LIKE :seqNo ");
            params.addValue("seqNo", like(seqNo));
        }

        if (has(empId)) {
            sql.append(" AND p.emp_id LIKE :empId ");
            params.addValue("empId", like(empId));
        }

        // like match (names)
        if (has(firstName)) {
            sql.append(" AND p.first_name LIKE :firstName ");
            params.addValue("firstName", like(firstName));
        }
        if (has(middleName)) {
            sql.append(" AND p.middle_name LIKE :middleName ");
            params.addValue("middleName", like(middleName));
        }
        if (has(lastName)) {
            sql.append(" AND p.last_name LIKE :lastName ");
            params.addValue("lastName", like(lastName));
        }

        if (has(ssn)) {
            sql.append(" AND p.ssn LIKE :ssn ");
            params.addValue("ssn", like(ssn));
        }

        if (has(serialNo)) {
            sql.append(" AND p.serial_no LIKE :serialNo ");
            params.addValue("serialNo", like(serialNo));
        }

        if (has(department)) {
            sql.append(" AND org4.value LIKE :department ");
            params.addValue("department", like(department));
        }

        if (has(team)) {
            sql.append(" AND t.team_name LIKE :team ");
            params.addValue("team", like(team));
        }

        return jdbc.query(sql.toString(), params, (rs, i) -> new EmpSearchRow(
                    rs.getLong("seqNo"),
                    rs.getString("empId"),
                    rs.getString("fullName"),
                    rs.getString("firstName"),
                    rs.getString("middleName"),
                    rs.getString("lastName"),
                    rs.getString("ssn"),
                    rs.getString("serialNo"),
                    rs.getString("department"),
                    rs.getString("team")
            ));
        }

    private static boolean has(String s) {
        return s != null && !s.trim().isEmpty();
    }

    private static String like(String s) {
        return "%" + s.trim() + "%";
    }
}
