package com.telligent.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Entity (name = "personal_his")
public class PersonalHistory extends Personal {
    // No need to redeclare seqNo here
}

