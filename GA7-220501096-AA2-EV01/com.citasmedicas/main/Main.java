package com.citasmedicas.main;

import com.citasmedicas.modelo.Paciente;
import com.citasmedicas.servicio.PacienteServicio;

public class Main {

    public static void main(String[] args) {

        PacienteServicio servicio = new PacienteServicio();

        // INSERTAR
        Paciente p = new Paciente("Carlos", "Lopez", "3001234567", "carlos@gmail.com");
        servicio.crearPaciente(p);

        // LISTAR
        servicio.obtenerPacientes().forEach(x ->
            System.out.println(x.getId() + " - " + x.getNombre())
        );

        // ACTUALIZAR
        p.setId(1);
        p.setNombre("Carlos Actualizado");
        servicio.actualizarPaciente(p);

        // ELIMINAR
        servicio.eliminarPaciente(1);
    }
}