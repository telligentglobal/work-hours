package com.telligent.model.hr;

import com.telligent.model.BaseAuditDTO;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class EmpDocuments extends BaseAuditDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no", nullable = false)
    private Integer seqNo;

    private String empId;
    private String documentType;
    private String documentDescription;
    private String documentName;
    private String documentExtension;
    private Long documentSize;

    // MEDIUMBLOB
    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "document", columnDefinition = "MEDIUMBLOB")
    private byte[] document;

}