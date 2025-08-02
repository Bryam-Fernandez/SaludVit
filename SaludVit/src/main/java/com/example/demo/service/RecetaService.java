package com.example.demo.service;

import com.example.demo.*;
import com.example.demo.Entitys.Receta;

import java.util.List;

public interface RecetaService {
    List<Receta> listarTodas();
    Receta obtenerPorId(Long id);
    void guardar(Receta receta);
    void eliminar(Long id);
}
