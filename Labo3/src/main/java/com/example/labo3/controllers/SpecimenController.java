package com.example.labo3.controllers;


import com.example.labo3.domain.dto.request.CreateSpecimenRequest;
import com.example.labo3.domain.dto.request.UpdateSpecimenRequest;
import com.example.labo3.domain.dto.reponse.GeneralResponse;
import com.example.labo3.domain.dto.reponse.PageableResponse;
import com.example.labo3.domain.dto.reponse.specimen.SpecimenResponse;
import com.example.labo3.services.SpecimenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/specimens")
@RequiredArgsConstructor
public class SpecimenController {

    private final SpecimenService specimenService;

    private ResponseEntity<GeneralResponse> buildResponse(String message, HttpStatus status, Object data) {
        String uri = ServletUriComponentsBuilder.fromCurrentRequestUri().build().getPath();

        return ResponseEntity
                .status(status)
                .body(GeneralResponse.builder()
                        .uri(uri)
                        .message(message)
                        .status(status.value())
                        .time(LocalDateTime.now())
                        .data(data)
                        .build()
                );
    }

    @PostMapping
    public ResponseEntity<GeneralResponse> createSpecimen(
            @Valid @RequestBody CreateSpecimenRequest request) {

        SpecimenResponse created = specimenService.createSpecimen(request);

        return buildResponse(
                "Specimen successfully registered in Sheikah Slate",
                HttpStatus.CREATED,
                created
        );
    }

    @GetMapping
    public ResponseEntity<GeneralResponse> getAllSpecimens(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortOrder) {

        PageableResponse<SpecimenResponse> specimens = specimenService.getAllSpecimens(
                page, size, sortBy, sortOrder
        );

        return buildResponse(
                "Specimens retrieved successfully from Hyrule records",
                HttpStatus.OK,
                specimens
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> getSpecimenById(@PathVariable UUID id) {
        SpecimenResponse specimen = specimenService.getSpecimenById(id);

        return buildResponse(
                "Specimen found in Sheikah Slate",
                HttpStatus.OK,
                specimen
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> updateSpecimen(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateSpecimenRequest request) {

        SpecimenResponse updated = specimenService.updateSpecimen(id, request);

        return buildResponse(
                "Specimen updated successfully",
                HttpStatus.OK,
                updated
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse> deleteSpecimen(@PathVariable UUID id) {
        SpecimenResponse deleted = specimenService.deleteSpecimen(id);

        return buildResponse(
                "Specimen removed from Hyrule registry",
                HttpStatus.OK,
                deleted
        );
    }
}