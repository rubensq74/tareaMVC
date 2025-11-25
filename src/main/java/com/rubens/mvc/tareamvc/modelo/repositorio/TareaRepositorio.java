package com.rubens.mvc.tareamvc.modelo.repositorio;

import com.rubens.mvc.tareamvc.modelo.Tarea;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;


@Repository
public class TareaRepositorio {


    LinkedHashMap<Integer,Tarea> tareasMap = new LinkedHashMap<>();

    public Map<Integer, Tarea> listarTareas() {
        return tareasMap;
    }

    public void agregarTarea(Tarea tarea) {
        tareasMap.put(tarea.getId(), tarea);
    }

    public Tarea buscarTarea(int id) {
        return tareasMap.get(id);
    }
    public void eliminarTarea(int id) {
        tareasMap.remove(id);
    }
    public void editarTarea(int id) {

    }
    public void actualizarTarea(Tarea tarea) {
        tareasMap.put(tarea.getId(), tarea);
    }
}
