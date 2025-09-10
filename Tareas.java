/*
Autores: Juan Diego
         Valentina
         Jennifer
*/
package tareas;

import java.util.*;
import java.util.stream.*;

public class Tareas {
   
    
    public static void main(String[] args) {
      List <String> tareas = Arrays.asList(
                "Realizar el proyecto de programacion funcional",
                "Solicitar la cita con el ortopedista",
                "Hacer las diapositivas de la tesis de la maestria",
                "Organizar la habitacion",
                "Comprar una maleta") ;
      
      
      List <String> lista_mutable = new ArrayList (tareas);
      
      System.out.print("Digite la tarea que quiere agregar a la lista ");
      
      List <String> nueva_lista_tareas= Stream.concat(lista_mutable.stream(),
              Stream.of("Comprar el regalo de cumpleaños de mi tia")).collect(Collectors.toList());
      
      
      
        System.out.println("Lista de tareas original:");
        tareas.forEach(tarea -> System.out.println(" - " + tarea));
          
        System.out.println("\nNueva lista de tareas:");
         nueva_lista_tareas.forEach(tarea -> System.out.println(" - " + tarea));
         
         
         
    }  
    
}
