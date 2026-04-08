package com.citasmedicas.dao;

import com.citasmedicas.conexion.ConexionBD;
import com.citasmedicas.modelo.Paciente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    // INSERT
    public void insertar(Paciente paciente) {
        String sql = "INSERT INTO pacientes(nombre, apellido, telefono, email) VALUES(?,?,?,?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, paciente.getNombre());
            ps.setString(2, paciente.getApellido());
            ps.setString(3, paciente.getTelefono());
            ps.setString(4, paciente.getEmail());

            ps.executeUpdate();
            System.out.println("Paciente registrado");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SELECT
    public List<Paciente> listar() {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM pacientes";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Paciente p = new Paciente();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setApellido(rs.getString("apellido"));
                p.setTelefono(rs.getString("telefono"));
                p.setEmail(rs.getString("email"));

                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // UPDATE
    public void actualizar(Paciente paciente) {
        String sql = "UPDATE pacientes SET nombre=?, apellido=?, telefono=?, email=? WHERE id=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, paciente.getNombre());
            ps.setString(2, paciente.getApellido());
            ps.setString(3, paciente.getTelefono());
            ps.setString(4, paciente.getEmail());
            ps.setInt(5, paciente.getId());

            ps.executeUpdate();
            System.out.println("Paciente actualizado");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void eliminar(int id) {
        String sql = "DELETE FROM pacientes WHERE id=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Paciente eliminado");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}