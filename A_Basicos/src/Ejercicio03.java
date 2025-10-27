import java.util.Scanner;
/*LEER DOS NUMEROS ENTEROS POR TECLADO Y GUARDARLOS EN DOS VARIABLES.
 * A CONTINUACIÓN MOSTRAR POR PANTALLA SUS VALORES.
 * A CONTINUACION INTERCAMBIAR SUS VALORES DE FORMA QUE LA PRIMERA
 * VARIABLE PASE A TENER EL VALOR DE LA SEGUNDA Y LA SEGUNDA EL VALOR DE
 * LA PRIMERA.
 * VOLVER A MOSTRAR LOS VALORES DE CADA VARIABLE.
 */
public class Ejercicio03 {

	public static void main(String[] args) {
		//DECLARAR VARIABLES
		int num1, num2, aux;
		Scanner sc;
		//INSTANCIAR
		sc=new Scanner(System.in);
		//LEER  DATOS POR TECLADO
		System.out.println("Introduce el valor 1: ");
		num1=sc.nextInt();
		System.out.println("Introduce el valor 2: ");
		num2=sc.nextInt();
		//MOSTRAR EL VALOR DE CADA VARIABLE
		System.out.println("Valor del numero 1: "+num1);
		System.out.println("Valor del numero 2: "+num2);
		//REALIZAR EL INTERCAMBIO DE DATOS
		aux=num1;
		num1=num2;
		num2=aux;
		
		//VOLVER A MOSTRAR EL VALOR DE CADA VARIABLE
		System.out.println("Valor del numero 1: "+num1);
		System.out.println("Valor del numero 2: "+num2);
	}

}
