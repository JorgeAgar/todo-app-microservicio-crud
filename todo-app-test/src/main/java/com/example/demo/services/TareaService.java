package com.example.demo.services;

import com.example.demo.entities.Tarea;
import com.example.demo.repositories.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    private final TareaRepository repository;

    public TareaService(TareaRepository repository) {
        this.repository = repository;
    }

    public List<Tarea> getAll() {
        return repository.findAll();
    }

    public Tarea create(Tarea tarea) {
        return repository.save(tarea);
    }

    public Tarea update(Long id, Tarea tarea) {
        Tarea existente = repository.findById(id).orElseThrow();
        existente.setTitulo(tarea.getTitulo());
        existente.setDescripcion(tarea.getDescripcion());
        existente.setCompletada(tarea.isCompletada());
        return repository.save(existente);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
