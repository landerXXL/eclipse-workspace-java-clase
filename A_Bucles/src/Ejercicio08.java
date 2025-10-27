/* LEER UN NUMERO ENTERO POR TECLADO Y MUESTRE POR PANTALLA EL RESULTADO DE SU FACTORIAL.
 * 6! = 6*5*4*3*2*1
 * 0! = 01
 *  
 */

import java.util.Scanner;

public class Ejercicio08 {

	public static void main(String[] args) {
		//VARIABLES
		int num;
		double fact;
		String respuesta;
		Scanner sc;
		//INSTANCIAR
		sc=new Scanner(System.in);
		do {
			//PEDIR NUMERO POR TECLADO
			System.out.print("introduce numero para calcular su factorial: ");
			num=sc.nextInt();
			//SI EL NUMERO ES MENOR QUE 0: EL FACTORIAL NO EXISTE
			if(num<0) {
				System.out.println("No existe el factorial de numeros negativos");
			}
			//SI EL NUMERO ES 0 --> EL RESULTADO ES 1
			else if(num==0) {
				System.out.println("El facrtorial de 0 es 1");
			}
			//SI EL NUMERO ES MAYOR QUE 0 -> CALCULAR EL RESULTADO HACIENDO VARIAS MULTIPLICACIONES
			else { //EL NUMERO ES >0
				fact=1;
				for(int cont=num;cont>=1;cont--) {
					//System.out.println(fact+" x "+cont+ " = "+(fact*cont));
					fact=fact*cont;
				}
				System.out.println("El factorial de " +num +" es: "+fact);
			}

			System.out.print("¿Quieres calcular otro factorial? (S/N): ");
			respuesta=sc.next();
		} while(respuesta.equalsIgnoreCase("S"));


	}

}





