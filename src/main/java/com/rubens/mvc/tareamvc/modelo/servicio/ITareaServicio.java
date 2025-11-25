package com.rubens.mvc.tareamvc.modelo.servicio;

import com.rubens.mvc.tareamvc.modelo.Tarea;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ITareaServicio {
    List<Tarea> listarTareas();
    Tarea bucarTarea(int id);
    void eliminarTarea(int id);
    void crearTarea(Tarea tarea);
    void iniciarTarea(int id);
    void actualizarTarea(Tarea tarea);
}
