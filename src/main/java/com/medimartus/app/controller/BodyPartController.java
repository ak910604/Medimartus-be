package com.medimartus.app.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dto.category.DefaultListResponse;
import com.medimartus.app.service.BodyPartService;
import com.medimartus.app.service.ProductCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/body/part")
public class BodyPartController {
    @Autowired
    private BodyPartService bodyPartService;

    @GetMapping("/top")
    public ResponseEntity<DefaultListResponse> getTopBodyPart() throws JsonProcessingException {
        return ResponseEntity.ok(bodyPartService.getTopBodyPart());
    }

    @GetMapping("/all")
    public ResponseEntity<DefaultListResponse> getAllBodyPart() throws JsonProcessingException {
        return ResponseEntity.ok(bodyPartService.getAllBodyPart());
    }
}
