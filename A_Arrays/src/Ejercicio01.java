/* PROGRAMA QUE HAGA LO SIGUIENTE:
 * 1. LLENAR UN ARRAY CON 10 NUMEROS ENTEROS LEIDOS POR TECLADO. AL PEDIR LOS NÚMEROS INDICAR POR CUAL VAMOS:
 * 	Introduce 10 numeros:
 * Numero 1:
 * Numero 2:
 * Numero 3:
 * ........:
 * Numero 10:
 * 
 * 
 */

import java.util.Scanner;

public class Ejercicio01 {

	public static final int TAM=10;
	public static void main(String[] args) {
		//DECLARACION
		Scanner sc;
		int num;
		int []numeros;
		//INSTANCIAR
		sc=new Scanner(System.in);
		numeros=new int[TAM];
		//LLENAR EL ARRAY
		for(int pos=0;pos<numeros.length;pos++) {
			System.out.print("Numero "+(pos+1)+": ");
			numeros[pos]=sc.nextInt();
		}
		
		//MOSTRAR LOS NUMEROS GUARDADOS EN EL ARRAY. MOSTRAR 5 EN CADA FILA SEPARADOS POR UN ESPACIO
		for(int pos=0;pos<numeros.length;pos++) {
			System.out.print(numeros[pos]+" ");
			if(pos==4) {
				System.out.println();
			}
		}
		
		
	}

}


