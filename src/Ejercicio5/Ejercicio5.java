package Ejercicio5;

import java.util.Iterator;
import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		
		int diasRegistrados = 0;
		int temMaxima = 0;
		int temMaximaTotales = 0;
		Scanner entrada = new Scanner (System.in);
		System.out.println("cuantos dias van a registrar: ");
		diasRegistrados = entrada.nextInt();	
		
		for (int i = 0; i < diasRegistrados; i++) {
		System.out.println("ingresa la temperatura maxima: ");
		temMaxima = entrada.nextInt();
		temMaximaTotales += temMaxima;
			
		}
		 
		double promedio= (double) temMaximaTotales / (double) diasRegistrados;
		System.out.println("los dias ingresados son: " + diasRegistrados);
		System.out.println("la temperatura maxima es: " + temMaximaTotales);
		System.out.println("promedio" + promedio);
		
		}	
	}
