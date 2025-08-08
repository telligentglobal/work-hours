package com.telligent.model.hr;

import jakarta.persistence.*;
import lombok.Data;

@Entity (name = "person_history")
@Data
public class PersonHistory extends PersonBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no", updatable = false)
    private Integer seqNo;
}
