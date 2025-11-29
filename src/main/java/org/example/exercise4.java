package org.example;

import java.util.LinkedList;

public class exercise4 {
    public static void main(String[] args) {
        //Lo primero es crear el metodo o libreria linkedlist para almacenar palabras en el texto
        LinkedList<String> texto = new LinkedList<>();

        //Ahora se insertara unas cuantas palabras iniciales utilizando el metodo add
        System.out.println("Para crear el texto: ");
        texto.add("Hello");
        texto.add("My");
        texto.add("Name");
        texto.add("Is");
        texto.add("Cristian");
        texto.add("Gomez");

        //Para mostrar el texto completo
        System.out.println("Este seria mi texto actual: " +texto );
        System.out.println();

        //Luego se procede a insertar una palabra en medio de la actual
        System.out.println("Para insertar la palabra en medio: ");
        System.out.println("Ahora insertaremos la palabra 'Ciaf' en medio");

        //Ahora, como en el ejemplo de los vectores agregaremos la palabra Ciaf en el indice indicado (indice, nuevo elemento o palabra)
        texto.add(4, "Ciaf");

        System.out.println("Texto despues de la modificacion del Vector e insercion" + texto);

        //Se muestra el texto final gracias al metodo add utilizando la nomenclatura indice-elemento
        System.out.println("Texto final: " + texto);
        System.out.println();
        System.out.println("El texto completo es: \"" + String.join(" ", texto) + "\"");

    }
}
