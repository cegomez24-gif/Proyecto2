package org.example;

import java.util.HashMap;
import java.util.Scanner;

public class exercise3 {
    public static void main(String[] args) {

        // Se inserta desde la libreria Hashmap
        HashMap<String, Integer> edad = new HashMap<>();

        // Put es la nomenclatura clave valor para añadir nombres y edad
        edad.put("Maria", 67);
        edad.put("Eduardo", 23);
        edad.put("Cristian", 28);
        edad.put("David", 30);
        edad.put("Mauricio", 40);
        edad.put("Alejandra", 50);
        edad.put("Camilo", 35);
        edad.put("Luisa", 46);
        edad.put("Santiago", 20);
        edad.put("Ana", 12);

        //Para el input u entrada de datos del usuario
        Scanner scanner = new Scanner(System.in);

        System.out.println("App para consultar edades");
        System.out.println("Personas registradas: " + edad.keySet());
        System.out.println("Escribe 'salir' para terminar.\n");

        // While para realizar el proceso de ingreso del nombre de la persona para descifrar su edad
        while (true) {
            System.out.print("Introduce el nombre de la persona para averiguarle su edad: ");
            String nombreConsulta = scanner.nextLine();

            // Condición para salir del programa.
            if (nombreConsulta.equalsIgnoreCase("salir")) {
                break;
            }

            // 5. Buscamos la edad usando el nombre como clave.
            if (edad.containsKey(nombreConsulta)) {
                int edadEncontrada = edad.get(nombreConsulta);
                System.out.println("-> La edad de " + nombreConsulta + " es: " + edadEncontrada + " años \uD83D\uDE00\u200B");
            } else {
                System.out.println("-> No se encontró a nadie con el nombre '" + nombreConsulta + "❌\u200B");
            }
            System.out.println(); // Separamiento de las consultas
        }

        System.out.println("Fin de la ejecucion del programa ✔\uFE0F\u200B");
        scanner.close();
    }
}
