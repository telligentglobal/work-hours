package com.telligent.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Entity(name = "person")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
public class Person extends BaseAuditDTO{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no", updatable = false)
    private Integer seqNo;
    @Column(name = "emp_id", unique = true)
    private String empId;
    @Column(name = "last_name")
    private String lastName;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "middle_name")
    private String middleName;
    @Column(name = "ssn")
    private String ssn;
    @Column(name = "serial_no")
    private String serialNo;
    @Column(name = "birth_date")
    private Date birthDate;
    @Lob
    @Column(name = "picture", columnDefinition="MEDIUMBLOB")
    @Basic(fetch = FetchType.LAZY)

    private byte[] picture;

    public void setPicture(byte[] picture) {
        this.picture = picture;
    }
}
