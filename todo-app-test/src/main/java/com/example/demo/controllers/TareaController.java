package com.example.demo.controllers;

import com.example.demo.entities.Tarea;
import com.example.demo.services.TareaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
@CrossOrigin(origins = "http://localhost:3000") // Permitir React
public class TareaController {

    private final TareaService service;

    public TareaController(TareaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Tarea> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Tarea create(@RequestBody Tarea tarea) {
        return service.create(tarea);
    }

    @PutMapping("/{id}")
    public Tarea update(@PathVariable Long id, @RequestBody Tarea tarea) {
        return service.update(id, tarea);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
