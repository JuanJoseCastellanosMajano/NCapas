package com.example.labo1.services;

import com.example.labo1.domain.model.Producto;
import com.example.labo1.repositories.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productRepository;

    public List<Producto> getAllProducts() {
        return productRepository.findAll();
    }
}
