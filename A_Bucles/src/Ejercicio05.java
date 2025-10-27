
/*PROGRAMA QUE LEA NUMEROS ENTEROS POR TECLADO HASTA QUE SE TECLEE EL -99 Y 
 * MUESTRE POR PANTALLA CUÁNTOS POSITIVOS, CUANTOS NEGATIVOS Y CUANTOS NULOS (VALOR 0)
 * SE HAN INTRODUCIDO.
 * EJEMPLO:
 * 		Introduce un numero (-99 para terminar): 25
 * 		Introduce un numero (-99 para terminar): 12
 * 		Introduce un numero (-99 para terminar): 0
 * 		Introduce un numero (-99 para terminar): -23
 * 		Introduce un numero (-99 para terminar): 51
 * 		Introduce un numero (-99 para terminar): -56
 * 		Introduce un numero (-99 para terminar): 0
 * 		Introduce un numero (-99 para terminar): 2
 * 		Introduce un numero (-99 para terminar): 5
 * 		Introduce un numero (-99 para terminar): -25
 * 		Introduce un numero (-99 para terminar): 0
 * 		Introduce un numero (-99 para terminar): -99
 * 
 *  Has introducido 5 positivos, 3 negativos, 3 nulos.
 * 		 
 */

import java.util.Scanner;

public class Ejercicio05 {

	public static void main(String[] args) {
		//DECALRACION DE VARIABLES
		int num, contPos, contNeg, contCeros;
		Scanner sc;
		
		//INICIALIZACION
		sc=new Scanner(System.in);
		contPos=0;
		contNeg=0;
		contCeros=0;
		
		num=0;
		while(num!=-99) {
			System.out.println("Introduce un numero (-99 para terminar): ");
			num=sc.nextInt();
			if(num>0) {
				contPos++;
			}else if(num<0 && num!=-99) {
				contNeg++;
			}else if(num==0){
				contCeros++;
			}
			
			
		}
		//MOSTRAR RESULTADOS
		System.out.println("Has introducido "+contPos+" positivos, "+
								contNeg+" negativos"+contCeros+" valores nulos");
		
		/*mientras no se teclee el -99
			pedir numero
			leer numero
			evaluar numero
		  fin mientras
		  
		  mostrar resultados*/
		
		
		
		
		
		
	}

}
