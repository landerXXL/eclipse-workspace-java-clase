/* PROGRAMA QUE LEA UNA PALABRA POR TECLADO.
 * A CONTINUACION PEDIR UN NUMERO ENTERO POR TECLADO. SEGUIR PIDIENDO NUMEROS HASTA QUE
 * EL USUARIO INTRODUZCA UNO >0.
 * 
 * MOSTRAR POR PANTALLA NUMERANDO LA PALABRA LEIDA TANTAS VECES COMO INDICA EL NUMERO
 * EJEMPLO:
 * 		Introduce una palabra: PROGRAMACION 
 * 		Introduce un numero positivo: -9
 * 		Introduce un numero positivo: -9
 * 		Introduce un numero positivo: -9
 * 		Introduce un numero positivo: -9
 * 		Introduce un numero positivo: -9
 * 		Introduce un numero positivo: -9
 * 		Introduce un numero positivo: -9
 * 		Introduce un numero positivo: 6
 * 1. PROGRAMACION
 * 2. PROGRAMACION
 * 3. PROGRAMACION
 * 4. PROGRAMACION
 * 5. PROGRAMACION
 * 6. PROGRAMACION
 * 
 */

import java.util.Scanner;

public class Ejercicio06 {

	public static void main(String[] args) {
		String palabra;
		int num;
		Scanner sc;
		//INSTANCIAR SCANNER
		sc=new Scanner(System.in);
		
		//leer una palabra
		System.out.print("Introduce una palabra: ");
		palabra=sc.next();
		
		do {
			System.out.print("Introduce un numero positivo: ");
			num=sc.nextInt();
		}while(num<=0);
				
		for(int cont=1;cont<=num;cont++) {
			System.out.println(cont+". "+palabra);
		}
		
	}

}







