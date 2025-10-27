/* PROGRAMA QUE "PIENSE" UN NUMERO ENTERO ALEATORIO ENTRE 1 Y 1.000 (EN LA 
 * FASE DE PRUEBAS MOSTRARLO)
 * 
 * EL USUARIO DEBE ADIVINAR EL NUMERO EN UN MÁXIMO DE 10 INTENTOS
 * PARA ELLO EL PROGRAMA NOS IRA DICIENDO SI ES MAYOR O MENOR (RANGO 
 * DE VALORES ENTRE LOS QUE ESTÁ EL NUMERO)
 * AL FINAL NOS DIRÁ SI HEMOS ACERTADO O SI SE NOS HAN ACABADO LOS INTENTOS
 * EJEMPLO:
 * 		YA HE PENSADO EL NUMERO. ADIVINALO:
 * 		Te quedan 10 intentos. Introduce nº [1-1000]: 18
 * 		Te quedan 9 intentos. Introduce nº [1-18]: 180
 * 		Te quedan 8 intentos. Introduce nº [1-18]: 18
 */

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		//DECLARACION
		int numAdivinar, num, intentos, min, max;
		Scanner sc;
		//INICIALIZACION
		sc=new Scanner(System.in);
		numAdivinar=(int)(Math.random()*1000+1);
		System.out.println(numAdivinar);
		min=1;
		max=1000;
		//CUERPO DEL PROGRAMA
	/*	mientras no fin de juego
			pedir numero
			evaluar numero
			si acertado
				break;
		fmientras*/
		for(intentos=10;intentos>0;intentos--) {
			System.out.print("Te quedan "+intentos+". Introduce un numero ["+min+"-"+max+"]: ");
			num=sc.nextInt();
			if(num==numAdivinar) {
				System.out.println("ACERTASTE!!");
				break;
			}else if(num<numAdivinar && num>=min) {
					System.out.println("El numero que buscas es mayor...");
					min=num;
				} else if(num>numAdivinar && num<=max){
					System.out.println("El numero que buscas es menor...");
					max=num;
				}
		}
		//RESULTADOS
		if(intentos==0) {
			System.out.println("NO has acertado el numero. El numero era: "+numAdivinar);
		}
		
	}
}


