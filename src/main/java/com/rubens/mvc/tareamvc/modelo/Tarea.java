package com.rubens.mvc.tareamvc.modelo;


import lombok.*;

import java.util.Random;

@AllArgsConstructor
@Getter
@Setter
public class Tarea {
    private int id;
    private String titulo;
    private boolean completado = false;
    public Tarea() {
        Random generador = new Random();
        this.id = generador.nextInt(1000);
    }
}
