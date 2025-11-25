package com.rubens.mvc.tareamvc.controlador;

import com.rubens.mvc.tareamvc.modelo.Tarea;
import com.rubens.mvc.tareamvc.modelo.servicio.TareaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TareaControlador {

    private TareaService tareaService;
    public TareaControlador(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping("/")
    public String vistaPrincipal(Model modelo) {
        modelo.addAttribute("tareas", tareaService.listarTareas());
        return "vistaPrincipal";
    }
    @PostMapping("/crear")
    public String crearTarea(@ModelAttribute("tarea")  Tarea tarea) {
        tareaService.crearTarea(tarea);
        return "redirect:/";
    }

    @PostMapping("/guardar")
    public String gurdarTarea(@ModelAttribute("tarea")  Tarea tarea) {
        tareaService.actualizarTarea(tarea);
        return "redirect:/";
    }

    @GetMapping("/editTarea/{id}")
    public String editTarea(Model model,@PathVariable("id")  int id) {
        Tarea tarea = tareaService.bucarTarea(id);
        model.addAttribute("tarea", tarea);
        return "updateTarea";
    }

    @GetMapping("/nuevaTarea")
    public String addTarea(Model model) {
        Tarea tarea = new Tarea();
        model.addAttribute("tarea", tarea);
        return "crearTarea";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminarTarea(@PathVariable int id) {
        tareaService.eliminarTarea(id);
        return "redirect:/";
    }
    @GetMapping("/iniciar/{id}")
    public String iniciarTarea(@PathVariable int id) {
        tareaService.iniciarTarea(id);
        return "redirect:/";
    }
}
