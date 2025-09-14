package com.proyectomarioruiz.gestor_tareas.service;
import com.proyectomarioruiz.gestor_tareas.model.Tarea;
import com.proyectomarioruiz.gestor_tareas.repository.TareaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TareaService {
    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<Tarea> listarTareas() {
        return tareaRepository.findAll();
    }

    public Tarea crearTarea(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    public Tarea actualizarTarea(Long id, Tarea tarea) {
        return tareaRepository.findById(id)
                .map(t -> {
                    t.setTitulo(tarea.getTitulo());
                    t.setDescripcion(tarea.getDescripcion());
                    t.setCompletada(tarea.isCompletada());
                    return tareaRepository.save(t);
                }).orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
    }

    public void eliminarTarea(Long id) {
        tareaRepository.deleteById(id);
    }
}
