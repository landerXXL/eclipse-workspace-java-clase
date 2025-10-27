import java.util.Scanner;
/*PROGRAMA QUE LEA DOS NUMEROS POR TECLADO Y LOS MUESTRE POR PANTALLA EN 
 * ORDEN ASCENDENTE:
 * Ejemplo: 
 *		Introduce un numro: 25
 *		Introduce otro numero: 38
 *Mostrar resultado: (forma 1)
 *		25
 *		38
 *Mostrar resultado: (forma 2) 
 *		Los numeros ordenados son: 25 38
 *
 */
public class Ejercicio04 {

	public static void main(String[] args) {
		//DECLARACION DE VARIABLES
		int num1, num2;
		Scanner sc;
		//INSTANCIAR
		sc=new Scanner(System.in);
		
		//PEDIR NUMEROS POR TECLADO
		System.out.print("Introduce un numero: ");
		num1=sc.nextInt();
		System.out.print("Introduce otro numero: ");
		num2=sc.nextInt();
		//MOSTRARLOS ORDENADOS
		if(num1<num2) {
			System.out.println("Los numeros ordenados son: "+num1+" "+num2);
		} else if(num2<num1){
			System.out.println("Los numeros ordenados son: "+num2+" "+num1);
		}else {
			System.out.println("Los dos numeros son iguales");
		}
		
		if(num1<num2) {
			
		}
		if(num2<num1) {
			
		}
		if(num1==num2) {
			
		}
		
	}

}




