package com.example.demo.service;

import com.example.demo.Entitys.*;
import com.example.demo.Repository.*;
import com.example.demo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecetaServiceImpl implements RecetaService {

    @Autowired
    private RecetaRepository recetaRepository;

    @Override
    public List<Receta> listarTodas() {
        return recetaRepository.findAll();
    }

    @Override
    public Receta obtenerPorId(Long id) {
        Optional<Receta> optional = recetaRepository.findById(id);
        return optional.orElse(null);
    }

    @Override
    public void guardar(Receta receta) {
        recetaRepository.save(receta);
    }

    @Override
    public void eliminar(Long id) {
        recetaRepository.deleteById(id);
    }
}
