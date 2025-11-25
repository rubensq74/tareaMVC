package com.rubens.mvc.tareamvc.modelo.servicio;

import com.rubens.mvc.tareamvc.modelo.Tarea;
import com.rubens.mvc.tareamvc.modelo.repositorio.TareaRepositorio;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TareaService implements ITareaServicio {
    TareaRepositorio tareaRepositorio;

    TareaService(TareaRepositorio tareaRepositorio) {
        this.tareaRepositorio = tareaRepositorio;
    }

    @Override
    public List<Tarea> listarTareas() {

        return new ArrayList<>(tareaRepositorio.listarTareas().values());
    }

    @Override
    public Tarea bucarTarea(int id) {
        return tareaRepositorio.buscarTarea(id);
    }

    @Override
    public void eliminarTarea(int id) {
        tareaRepositorio.eliminarTarea(id);
    }

    @Override
    public void crearTarea(Tarea tarea) {

        tareaRepositorio.agregarTarea(tarea);
    }

    @Override
    public void iniciarTarea(int id) {
        Tarea tarea = tareaRepositorio.buscarTarea(id);
        tarea.setCompletado(true);
        tareaRepositorio.actualizarTarea(tarea);
    }

    @Override
    public void actualizarTarea(Tarea tarea) {
        tareaRepositorio.actualizarTarea(tarea);
    }
}
