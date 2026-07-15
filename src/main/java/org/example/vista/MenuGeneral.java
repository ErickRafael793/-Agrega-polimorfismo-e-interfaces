package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.dao.ProfesorDAO;
import org.example.modelo.PersonaUt;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MenuGeneral {

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    private static void mostrarComunidadUniversitaria() {

        ArrayList<PersonaUt> comunidadUniversitaria = new ArrayList<>();

        comunidadUniversitaria.addAll(new AlumnoDAO().extraerAlumno());
        comunidadUniversitaria.addAll(new ProfesorDAO().extraerProfesores());

        System.out.println("\n====== COMUNIDAD UNIVERSITARIA ======\n");

        for (PersonaUt personaUT : comunidadUniversitaria) {
            System.out.println(personaUT);
        }
    }

    public static void menu() throws IOException {

        int salir = 0;

        while (salir != 4) {

            System.out.println("\n====== MENU GENERAL ======");
            System.out.println("1. Movimientos con Alumnos");
            System.out.println("2. Movimientos con Profesores");
            System.out.println("3. Mostrar Comunidad Universitaria");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            salir = Integer.parseInt(leer.readLine());

            switch (salir) {

                case 1:
                    MenuAlumno.menu();
                    break;

                case 2:
                    MenuProfesor.menu();
                    break;

                case 3:
                    mostrarComunidadUniversitaria();
                    break;

                case 4:
                    System.out.println("Hasta luego");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        }

    }

}
