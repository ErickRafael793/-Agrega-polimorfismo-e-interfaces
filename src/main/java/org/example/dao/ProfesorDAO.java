package org.example.dao;

import org.example.config.Conexion;
import org.example.config.conexion;
import org.example.modelo.Profesor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProfesorDAO {

    public boolean agregarProfesor(Profesor profesor) {
        boolean insertado = false;
        String sql = "INSERT INTO maestros (numEmpleado, nombre, curp, puesto, sueldo) VALUES (?, ?, ?, ?, ?)";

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
                System.out.println("Nuevo profesor agregado con exito");
            }

        } catch (SQLException err) {
            System.out.println("Error al agregar el profesor: " + err.getMessage());
        }

        return insertado;
    }
}
