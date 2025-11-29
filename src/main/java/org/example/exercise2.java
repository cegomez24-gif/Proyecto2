package org.example;

import java.util.HashSet; //Para importar la libreria desde el HashSet
import java.util.Scanner; // Ingreso de datos del usuario

public class exercise2 {
    public static void main(String[] args) {
        HashSet<String> listaNombres = new HashSet<>();

        //Para el input u entrada de datos del usuario
        Scanner scanner = new Scanner(System.in);

        System.out.println("Este es el registro del numero estudiantes");

        //bucle para que se repitan los nombres hasta que el usuario escriba la palabra Fin
        while (true) {
            System.out.println("Por favor introduce un nombre: ");
            System.out.println("Por favor Escribe 'fin' para terminar la ejecucion ");
            String nombres = scanner.nextLine();


            //Para salir del bucle
            if (nombres.equalsIgnoreCase("fin")){
                break; //Para dar por terminado el bucle
            }

            //Añadir el nombre al Hashet y false si el elemento ya existe
            if (listaNombres.add(nombres)) {
                System.out.println("-> '" + nombres + "' se ha añadido a la lista.");
            } else {
                System.out.println("-> El nombre '" + nombres + "' ya existe. No se añade.");
            }
        }

        //Para mostrar la lista final de los nombres unicos
        System.out.println("Esta es la lista final de los nombres registrados sin repetir: ");
        for (String nombres : listaNombres) {
            System.out.println("\uD83D\uDD0E\u200B " + nombres);
        }
        System.out.println("Fin de la ejecucion del programa");

        scanner.close();

    }
}

