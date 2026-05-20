package com.apptrip.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.apptrip.model.Trip;
import com.apptrip.service.ICategoriaService;
import com.apptrip.service.ITripService;

@Controller
public class TripController {

    @Autowired
    private ITripService service;

    @Autowired
    private ICategoriaService categoriaService;

    @GetMapping("/")
    public String inicio() {
        return "redirect:/trips";
    }

    @GetMapping("/trips")
    public String listar(Model model) {
        model.addAttribute("trips", service.buscarTodas());
        return "trips/listTrips";
    }

    @GetMapping("/trips/create")
    public String crear(Model model) {
        model.addAttribute("trip", new Trip());
        model.addAttribute("categorias", categoriaService.buscarTodas());
        return "trips/formTrip";
    }

    @PostMapping("/trips/save")
    public String guardar(@ModelAttribute Trip trip) {
        service.guardar(trip);
        return "redirect:/trips";
    }

    @GetMapping("/trips/edit/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("trip", service.buscarPorId(id));
        model.addAttribute("categorias", categoriaService.buscarTodas());
        return "trips/formTrip";
    }

    @GetMapping("/trips/delete/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "redirect:/trips";
    }
}
