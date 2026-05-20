package com.apptrip.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.apptrip.model.Categoria;
import com.apptrip.service.ICategoriaService;

@Controller
public class CategoriaController {

    @Autowired
    private ICategoriaService service;

    @GetMapping("/categorias")
    public String listar(Model model) {
        model.addAttribute("categorias", service.buscarTodas());
        return "categorias/listCategorias";
    }

    @GetMapping("/categorias/create")
    public String crear(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categorias/formCategoria";
    }

    @PostMapping("/categorias/save")
    public String guardar(@ModelAttribute Categoria categoria) {
        service.guardar(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/categorias/edit/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("categoria", service.buscarPorId(id));
        return "categorias/formCategoria";
    }

    @GetMapping("/categorias/delete/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "redirect:/categorias";
    }
}
