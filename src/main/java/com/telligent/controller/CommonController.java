package com.telligent.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.telligent.config.EntityRegistry;
import com.telligent.dto.DataRequest;
import com.telligent.model.hr.EmpDocuments;
import com.telligent.model.hr.Person;
import com.telligent.repository.CommonRepository;
import com.telligent.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/data")
public class CommonController {

    @Autowired
    private CommonRepository commonRepository;

    @Autowired
    private EntityRegistry entityRegistry;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private JwtUtil jwtUtil;

    // @Autowired
    //private ValidationUtil validationUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping(value="save", consumes = {"multipart/form-data", "application/json", "application/octet-stream"})
    public ResponseEntity<?> saveOrUpdateEntity(
            @RequestPart String entity,
            @RequestPart("payload") Map<String, Object> payload,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) throws  IOException {
        return handleSaveOrUpdate(entity, payload, file, false);
    }

    @PostMapping(value = "fetch")
    public ResponseEntity<?> fetch(@RequestBody DataRequest request) {
        String entity = request.getEntity();
        Map<String, String> selectParams = request.getSelectParams();
        Map<String, String> filterParams = request.getFilterParams();
        String sortField = request.getSortField() != null && !request.getSortField().equalsIgnoreCase("") ? request.getSortField() : "updatedDate";
        String sortDir = request.getSortDir() != null && !request.getSortDir().equalsIgnoreCase("")  ? request.getSortDir() : "desc";
        if (!entityRegistry.isEntitySupported(entity)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Entity '" + entity + "' is not supported.");
        }

        Class<?> entityClass = entityRegistry.getEntityClass(entity);

//        Set<String> reserved = Set.of("entity", "page", "sizę", "sortField", "sortDir");
//        Map<String, Object> filters = filterParams.entrySet().stream()
//                .filter(e -> !reserved.contains(e.getKey()))
//                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        List<?> result = commonRepository.searchWithFilters(
                entityClass,
                selectParams,
                filterParams,
                sortField,
                sortDir.equalsIgnoreCase("asc")
        );

        return ResponseEntity.ok(result);
    }


    private ResponseEntity<?> handleSaveOrUpdate(String entity, Map<String, Object> payload,MultipartFile file, boolean isUpdate) throws IOException {
        if (!entityRegistry.isEntitySupported(entity)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Entity '" + entity + "' is not supported.");
        }

        Class<?> entityClass = entityRegistry.getEntityClass(entity);
        try {
            Object obj = objectMapper.convertValue(payload, entityClass);
            if (entity.equalsIgnoreCase("person")){
                Person person = (Person)obj;
                person.setPicture(file.getBytes());
                obj = person;
            }

            if (entity.equalsIgnoreCase("emp_documents")){
                EmpDocuments empDocs = (EmpDocuments) obj;
                empDocs.setDocument(file.getBytes());
                obj = empDocs;
            }
            return ResponseEntity.ok(commonRepository.save(obj));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request payload: " + e.getMessage());
        }catch (DataIntegrityViolationException e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getCause().getCause().getMessage());
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }
}
