package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.dao.ProfesorDAO;
import org.example.modelo.Alumno;
import org.example.modelo.Profesor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Menu {

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    static AlumnoDAO alumnoDAO = new AlumnoDAO();
    static ProfesorDAO profesorDAO = new ProfesorDAO();

    public static void inscribir() throws IOException {

        System.out.println("--- Inscribir Alumno ---");

        Alumno alumno = new Alumno();

        System.out.println("Número de expediente:");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));

        System.out.println("Nombre:");
        alumno.setNombre(leer.readLine());

        System.out.println("CURP:");
        alumno.setCurp(leer.readLine());

        System.out.println("Grupo:");
        alumno.setGrupo(leer.readLine());

        System.out.println("Promedio:");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));

        alumnoDAO.inscribirAlumno(alumno);
    }

    public static void mostrar() {

        ArrayList<Alumno> alumnos = alumnoDAO.extraerAlumno();

        System.out.println("------------- Lista de Alumnos -------------");

        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
    }

    public static void actualizar() throws IOException {

        System.out.println("--- Actualizar Alumno ---");

        Alumno alumno = new Alumno();

        System.out.println("Número de expediente:");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));

        System.out.println("Nombre:");
        alumno.setNombre(leer.readLine());

        System.out.println("CURP:");
        alumno.setCurp(leer.readLine());

        System.out.println("Grupo:");
        alumno.setGrupo(leer.readLine());

        System.out.println("Promedio:");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));

        alumnoDAO.actualizar(alumno);
    }

    public static void borrarAlumno() throws IOException {

        System.out.println("--- Dar de Baja Alumno ---");

        System.out.println("Número de expediente:");
        int numExpediente = Integer.parseInt(leer.readLine());

        alumnoDAO.borrarAlumno(numExpediente);
    }

    public static void buscarAlumno() throws IOException {

        System.out.println("--- Buscar Alumno ---");

        System.out.println("Número de expediente:");
        int numExpediente = Integer.parseInt(leer.readLine());

        Alumno alumno = alumnoDAO.buscarAlumno(numExpediente);

        if (alumno != null) {
            System.out.println(alumno);
        }
    }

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

        while (salir != 11) {

            System.out.println("\n========== MENÚ ==========");
            System.out.println("1. Inscribir alumno");
            System.out.println("2. Mostrar alumnos");
            System.out.println("3. Actualizar alumno");
            System.out.println("4. Dar de baja alumno");
            System.out.println("5. Buscar alumno");
            System.out.println("6. Agregar profesor");
            System.out.println("7. Mostrar profesores");
            System.out.println("8. Actualizar profesor");
            System.out.println("9. Dar de baja profesor");
            System.out.println("10. Buscar profesor");
            System.out.println("11. Salir");
            System.out.print("Elige una opción: ");

            try {

                salir = Integer.parseInt(leer.readLine());

                switch (salir) {

                    case 1:
                        inscribir();
                        break;

                    case 2:
                        mostrar();
                        break;

                    case 3:
                        actualizar();
                        break;

                    case 4:
                        borrarAlumno();
                        break;

                    case 5:
                        buscarAlumno();
                        break;

                    case 6:
                        agregarProfesor();
                        break;

                    case 7:
                        mostrarProfesores();
                        break;

                    case 8:
                        actualizarProfesor();
                        break;

                    case 9:
                        borrarProfesor();
                        break;

                    case 10:
                        buscarProfesor();
                        break;

                    case 11:
                        System.out.println("Has salido correctamente.");
                        break;

                    default:
                        System.out.println("Opción incorrecta. Intenta de nuevo.");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido.");
                salir = 0;
            }
        }
    }
}