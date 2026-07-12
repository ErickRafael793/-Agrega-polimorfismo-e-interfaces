package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Profesor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProfesorDAO {

    public boolean agregarProfesor(Profesor profesor) {
        boolean insertado = false;
        String sql = "INSERT INTO profesores (numEmpleado, nombre, curp, puesto, sueldo) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement stm = con.prepareStatement(sql)) {

            stm.setInt(1, profesor.getNumEmpleado());
            stm.setString(2, profesor.getNombre());
            stm.setString(3, profesor.getCurp());
            stm.setString(4, profesor.getPuesto());
            stm.setDouble(5, profesor.getSueldo());

            int filas = stm.executeUpdate();

            if (filas > 0) {
                insertado = true;
                System.out.println("Nuevo profesor agregado con éxito");
            }

        } catch (SQLException err) {
            System.out.println("Error al agregar el profesor: " + err.getMessage());
        }

        return insertado;
    }

    public ArrayList<Profesor> extraerProfesores() {

        ArrayList<Profesor> profesores = new ArrayList<>();

        String sql = "SELECT * FROM profesores";

        try (Connection con = Conexion.conectar();
             PreparedStatement stm = con.prepareStatement(sql)) {

            ResultSet rs = stm.executeQuery();

            while (rs.next()) {

                Profesor profesor = new Profesor();

                profesor.setNumEmpleado(rs.getInt("numEmpleado"));
                profesor.setNombre(rs.getString("nombre"));
                profesor.setCurp(rs.getString("curp"));
                profesor.setPuesto(rs.getString("puesto"));
                profesor.setSueldo(rs.getDouble("sueldo"));

                profesores.add(profesor);
            }

        } catch (SQLException err) {
            System.out.println("Error al mostrar profesores: " + err.getMessage());
        }

        return profesores;
    }

    public boolean actualizar(Profesor profesor) {

        boolean actualizado = false;

        String sql = "UPDATE profesores SET nombre = ?, curp = ?, puesto = ?, sueldo = ? WHERE numEmpleado = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement stm = con.prepareStatement(sql)) {

            stm.setString(1, profesor.getNombre());
            stm.setString(2, profesor.getCurp());
            stm.setString(3, profesor.getPuesto());
            stm.setDouble(4, profesor.getSueldo());
            stm.setInt(5, profesor.getNumEmpleado());

            int registrosAfectados = stm.executeUpdate();

            if (registrosAfectados > 0) {
                System.out.println("Profesor actualizado correctamente");
                actualizado = true;
            } else {
                System.out.println("El número de empleado no existe");
            }

        } catch (SQLException err) {
            System.out.println("Error al actualizar profesor: " + err.getMessage());
        }

        return actualizado;
    }

    public boolean borrarProfesor(int numEmpleado) {

        boolean eliminado = false;

        String sql = "DELETE FROM profesores WHERE numEmpleado = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement stm = con.prepareStatement(sql)) {

            stm.setInt(1, numEmpleado);

            int registrosAfectados = stm.executeUpdate();

            if (registrosAfectados > 0) {
                eliminado = true;
                System.out.println("Profesor eliminado correctamente");
            } else {
                System.out.println("El número de empleado no existe");
            }

        } catch (SQLException err) {
            System.out.println("Error al eliminar profesor: " + err.getMessage());
        }

        return eliminado;
    }
    public Profesor buscarProfesor(int numEmpleado) {

        Profesor profesor = null;

        String sql = "SELECT * FROM profesores WHERE numEmpleado = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement stm = con.prepareStatement(sql)) {

            stm.setInt(1, numEmpleado);

            ResultSet rs = stm.executeQuery();

            if (rs.next()) {

                profesor = new Profesor();

                profesor.setNumEmpleado(rs.getInt("numEmpleado"));
                profesor.setNombre(rs.getString("nombre"));
                profesor.setCurp(rs.getString("curp"));
                profesor.setPuesto(rs.getString("puesto"));
                profesor.setSueldo(rs.getDouble("sueldo"));

            } else {
                System.out.println("No existe un profesor con ese número de empleado.");
            }

        } catch (SQLException err) {
            System.out.println("Error al buscar profesor: " + err.getMessage());
        }

        return profesor;
    }
}