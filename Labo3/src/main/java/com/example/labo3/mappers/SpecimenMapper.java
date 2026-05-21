package com.example.labo3.mappers;

import com.example.labo3.domain.dto.request.CreateSpecimenRequest;
import com.example.labo3.domain.dto.request.UpdateSpecimenRequest;
import com.example.labo3.domain.dto.reponse.specimen.SpecimenResponse;
import com.example.labo3.domain.entities.Specimen;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class SpecimenMapper {

    public Specimen toEntityCreate(CreateSpecimenRequest request) {
        return Specimen.builder()
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public Specimen toEntityUpdate(UpdateSpecimenRequest request, UUID id) {
        return Specimen.builder()
                .id(id)
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public SpecimenResponse toDto(Specimen specimen) {
        if (specimen == null) return null;

        return SpecimenResponse.builder()
                .id(specimen.getId())
                .name(specimen.getName())
                .region(specimen.getRegion())
                .dangerLevel(specimen.getDangerLevel())
                .isFriendly(specimen.getIsFriendly())
                .build();
    }

    public List<SpecimenResponse> toDtoList(List<Specimen> specimens) {
        return specimens.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public Page<SpecimenResponse> toDtoPage(Page<Specimen> specimenPage) {
        return specimenPage.map(this::toDto);
    }
}