package org.example.vista;

import org.example.dao.ProfesorDAO;
import org.example.modelo.Profesor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MenuProfesor {

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    static ProfesorDAO profesorDAO = new ProfesorDAO();

    public static void agregarProfesor() throws IOException {

        System.out.println("--- Agregar Nuevo Profesor ---");

        Profesor profesor = new Profesor();

        System.out.println("Número de empleado:");
        profesor.setNumEmpleado(Integer.parseInt(leer.readLine()));

        System.out.println("Nombre:");
        profesor.setNombre(leer.readLine());

        System.out.println("CURP:");
        profesor.setCurp(leer.readLine());

        System.out.println("Puesto:");
        profesor.setPuesto(leer.readLine());

        System.out.println("Sueldo:");
        profesor.setSueldo(Double.parseDouble(leer.readLine()));

        profesorDAO.agregarProfesor(profesor);
    }

    public static void mostrarProfesores() {

        ArrayList<Profesor> profesores = profesorDAO.extraerProfesores();

        System.out.println("------------- Lista de Profesores -------------");

        for (Profesor profesor : profesores) {
            System.out.println(profesor);
        }
    }

    public static void actualizarProfesor() throws IOException {

        System.out.println("--- Actualizar Profesor ---");

        Profesor profesor = new Profesor();

        System.out.println("Número de empleado:");
        profesor.setNumEmpleado(Integer.parseInt(leer.readLine()));

        System.out.println("Nombre:");
        profesor.setNombre(leer.readLine());

        System.out.println("CURP:");
        profesor.setCurp(leer.readLine());

        System.out.println("Puesto:");
        profesor.setPuesto(leer.readLine());

        System.out.println("Sueldo:");
        profesor.setSueldo(Double.parseDouble(leer.readLine()));

        profesorDAO.actualizar(profesor);
    }

    public static void borrarProfesor() throws IOException {

        System.out.println("--- Dar de Baja Profesor ---");

        System.out.println("Número de empleado:");
        int numEmpleado = Integer.parseInt(leer.readLine());

        profesorDAO.borrarProfesor(numEmpleado);
    }

    public static void buscarProfesor() throws IOException {

        System.out.println("--- Buscar Profesor ---");

        System.out.println("Número de empleado:");
        int numEmpleado = Integer.parseInt(leer.readLine());

        Profesor profesor = profesorDAO.buscarProfesor(numEmpleado);

        if (profesor != null) {
            System.out.println(profesor);
        }
    }

    public static void menu() throws IOException {

        int salir = 0;

        while (salir != 6) {

            System.out.println("\n====== MENÚ PROFESORES ======");
            System.out.println("1. Agregar profesor");
            System.out.println("2. Mostrar profesores");
            System.out.println("3. Actualizar profesor");
            System.out.println("4. Dar de baja profesor");
            System.out.println("5. Buscar profesor");
            System.out.println("6. Regresar");
            System.out.print("Elige una opción: ");

            try {

                salir = Integer.parseInt(leer.readLine());

                switch (salir) {

                    case 1:
                        agregarProfesor();
                        break;

                    case 2:
                        mostrarProfesores();
                        break;

                    case 3:
                        actualizarProfesor();
                        break;

                    case 4:
                        borrarProfesor();
                        break;

                    case 5:
                        buscarProfesor();
                        break;

                    case 6:
                        System.out.println("Regresando...");
                        break;

                    default:
                        System.out.println("Opción incorrecta.");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido.");
                salir = 0;
            }
        }
    }
}