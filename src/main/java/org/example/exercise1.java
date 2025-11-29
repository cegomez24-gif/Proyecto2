package org.example;

import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Scanner; // Importamos Scanner para leer la entrada del usuario

public class exercise1 {
    public static void main(String[] args) {

        //Crear metodo para los turnos
        //La implementacion ArrayDeque es aliada de Queue
        Queue<String> turnos = new ArrayDeque<>();

        System.out.println("Este es el centro de atencion al cliente");
        System.out.println("Registro de turnos");

        //Registramos los nuevos turnos a medida que llegan los clientes
        //se usara el metodo .add() para agregar elementos al final de la tabla
        System.out.println("Llegaran 6 clientes nuevos");
        turnos.add("Cristian Gomez");
        turnos.add("Maria Cardenas");
        turnos.add("Carmen Cardenas");
        turnos.add("Luis Suarez");
        turnos.add("David Gonzales");
        turnos.add("Eduardo Jimenez");

        System.out.println("Estos serian los turnos que se encuentran en espera" + turnos);
        System.out.println("------------------------------------");

        //Se creara el buble While para que la fila no este vacia con el metodo is.Empty
        while (!turnos.isEmpty()) {
            String clienteAtendido = turnos.remove();

            System.out.println("En este momento estamos atendiendo a: " + clienteAtendido);
            System.out.println("Estos son los turnos restantes en espera: " + turnos);
            System.out.println("------------------------------------");

            //Mensaje final cuando no quedan mas turnos
            System.out.println("En este momento todos los turnos han sido atendidos!");
            System.out.println("Actualmente, la cola de turnos se encuentra vacia" + turnos.isEmpty());

        }
    }

}

//Como funciona la prueba de escritorio?, con el bucle While se parametrizan la ejecucion del programa,
//Con el metodo isEmpty el nombre se va agregando en la variable sring ClienteAtendido e inmediatamente lo
//elimina, entonces los otros nombres se encuentran en espera almacenandolos en el array vacio con el metodo arraydeque
//y asi sucesivamente hasta terminar el bucle indicando el mensaje de que la cola de turnos se encuentra vacia

