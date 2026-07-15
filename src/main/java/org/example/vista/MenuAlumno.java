package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.modelo.Alumno;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MenuAlumno {

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    static AlumnoDAO alumnoDAO = new AlumnoDAO();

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

    public static void menu() throws IOException {

        int salir = 0;

        while (salir != 6) {

            System.out.println("\n====== MENÚ ALUMNOS ======");
            System.out.println("1. Inscribir alumno");
            System.out.println("2. Mostrar alumnos");
            System.out.println("3. Actualizar alumno");
            System.out.println("4. Dar de baja alumno");
            System.out.println("5. Buscar alumno");
            System.out.println("6. Regresar");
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
                        System.out.println("Regresando...");
                        break;

                    default:
                        System.out.println("Opción incorrecta.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido.");
                salir = 0;
            }
        }
    }
}