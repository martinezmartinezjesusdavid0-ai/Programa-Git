package com.citasmedicas.servicio;

import com.citasmedicas.dao.PacienteDAO;
import com.citasmedicas.modelo.Paciente;

import java.util.List;

public class PacienteServicio {

    private PacienteDAO dao = new PacienteDAO();

    public void crearPaciente(Paciente p) {
        dao.insertar(p);
    }

    public List<Paciente> obtenerPacientes() {
        return dao.listar();
    }

    public void actualizarPaciente(Paciente p) {
        dao.actualizar(p);
    }

    public void eliminarPaciente(int id) {
        dao.eliminar(id);
    }
}