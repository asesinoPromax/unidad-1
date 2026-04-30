package Ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
       Scanner entrada = new Scanner (System.in);
        
        int entradaPuntaje = 0 ;
        int puntajeMaximo = 0;
        int opcion = 0;
        
        do {
            System.out.println("Etrada a menu");
            System.out.println("ingresa el puntaje");
            System.out.println("ingrese el mejor puntaje");
            System.out.println("salir del programa");
            opcion = entrada.nextInt();
            
        if (opcion == 2) {
            
            System.out.println("ingrese su puntaje: ");
            entradaPuntaje = entrada.nextInt();
        
        } else if (opcion == 2) {
            
            if (entradaPuntaje > puntajeMaximo) {
                puntajeMaximo = entradaPuntaje;
            }
            System.out.println("el puntaje mas alto: " + puntajeMaximo);
            
        }else if (opcion == 3) {
            
            System.out.println("a finalizado");
        
        } else {
            
            System.out.println("opcion incorecta");
        }
    
        } while (opcion != 3);

	}

}
