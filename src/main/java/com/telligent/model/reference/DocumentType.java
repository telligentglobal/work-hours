package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "document_type")
@Data
public class DocumentType extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;


}