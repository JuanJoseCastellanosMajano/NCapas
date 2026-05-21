package com.example.labo3.services;

import com.example.labo3.mappers.SpecimenMapper;
import com.example.labo3.domain.dto.request.CreateSpecimenRequest;
import com.example.labo3.domain.dto.request.UpdateSpecimenRequest;
import com.example.labo3.domain.dto.reponse.PageableResponse;
import com.example.labo3.domain.dto.reponse.specimen.SpecimenResponse;
import com.example.labo3.domain.entities.Specimen;
import com.example.labo3.exceptions.ResourceNotFoundException;
import com.example.labo3.repositories.SpecimenRepository;
import com.example.labo3.services.SpecimenService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SpecimenServiceImp implements SpecimenService {

    private final SpecimenRepository specimenRepository;
    private final SpecimenMapper specimenMapper;

    @Override
    @Transactional
    public SpecimenResponse createSpecimen(CreateSpecimenRequest request) {
        Specimen specimen = specimenMapper.toEntityCreate(request);
        Specimen savedSpecimen = specimenRepository.save(specimen);
        return specimenMapper.toDto(savedSpecimen);
    }

    @Override
    public PageableResponse<SpecimenResponse> getAllSpecimens(
            int page,
            int size,
            String sortBy,
            String sortOrder) {


        Sort.Direction direction = Sort.Direction.fromString(
                sortOrder != null ? sortOrder.toUpperCase() : "ASC"
        );

        String sortField = (sortBy != null && !sortBy.isEmpty()) ? sortBy : "name";
        Sort sort = Sort.by(direction, sortField);


        Pageable pageable = PageRequest.of(page, size, sort);


        Page<Specimen> specimenPage = specimenRepository.findAll(pageable);

        if (specimenPage.isEmpty()) {
            throw new ResourceNotFoundException("No specimens are registered in Hyrule");
        }


        Page<SpecimenResponse> responsePage = specimenMapper.toDtoPage(specimenPage);


        return PageableResponse.<SpecimenResponse>builder()
                .content(responsePage.getContent())
                .currentPage(responsePage.getNumber())
                .pageSize(responsePage.getSize())
                .totalElements(responsePage.getTotalElements())
                .totalPages(responsePage.getTotalPages())
                .first(responsePage.isFirst())
                .last(responsePage.isLast())
                .sortBy(sortField)
                .sortOrder(direction.name())
                .build();
    }

    @Override
    public SpecimenResponse getSpecimenById(UUID id) {
        Specimen specimen = specimenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Specimen not found in Sheikah Slate records with ID: " + id
                ));
        return specimenMapper.toDto(specimen);
    }

    @Override
    @Transactional
    public SpecimenResponse updateSpecimen(UUID id, UpdateSpecimenRequest request) {

        this.getSpecimenById(id);


        Specimen specimenToUpdate = specimenMapper.toEntityUpdate(request, id);
        Specimen updatedSpecimen = specimenRepository.save(specimenToUpdate);

        return specimenMapper.toDto(updatedSpecimen);
    }

    @Override
    @Transactional
    public SpecimenResponse deleteSpecimen(UUID id) {

        SpecimenResponse specimenToDelete = this.getSpecimenById(id);


        specimenRepository.deleteById(id);

        return specimenToDelete;
    }
}