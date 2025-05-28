package com.telligent.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DataRequest {
    private String entity;
    private Map<String, String> selectParams; // key: column, value: alias
    private Map<String, String> filterParams; // key: column, value: value
    private String sortField;
    private String sortDir;

}