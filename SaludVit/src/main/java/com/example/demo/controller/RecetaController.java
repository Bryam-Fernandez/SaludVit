package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.Entitys.Receta;
import com.example.demo.service.MedicoService;
import com.example.demo.service.PacienteService;
import com.example.demo.service.RecetaService;

@Controller
@RequestMapping("/recetas")
public class RecetaController {

    @Autowired
    private RecetaService recetaService;

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private MedicoService medicoService;

    // Mostrar formulario para nueva receta
    @GetMapping("/nueva")
    public String mostrarFormulario(Model model) {
        model.addAttribute("receta", new Receta());
        model.addAttribute("medicos", medicoService.listarTodos());
        model.addAttribute("pacientes", pacienteService.listarTodos());
        return "recetas/formulario";
    }



    // Guardar receta
    @PostMapping("/guardar")
    public String guardarReceta(@ModelAttribute Receta receta) {
        recetaService.guardar(receta);
        return "redirect:/recetas";
    }

    // Listar recetas
    @GetMapping("")
    public String listarRecetas(Model model) {
        model.addAttribute("recetas", recetaService.listarTodas());
        return "recetas/lista";
    }
}
