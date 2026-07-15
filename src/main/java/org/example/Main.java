package org.example;

import org.example.vista.MenuGeneral;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try {
            MenuGeneral.menu();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

}