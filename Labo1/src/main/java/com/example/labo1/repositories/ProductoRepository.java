package com.example.labo1.repositories;

import com.example.labo1.common.ListaProducto;
import com.example.labo1.domain.model.Producto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProductoRepository {
    private final ListaProducto listaProductos;

    public List<Producto> findAll() {
        return listaProductos.getProducts();
    }
}