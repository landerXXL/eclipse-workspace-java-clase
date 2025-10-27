/*TENEMOS UN ARRAY DE NUMEROS ENTEROS DE 5 FILAS Y 10 COLUMNAS
 * LLENARLO CON N UMEROS ALEATORIOS DE DOS DIGITOS
 * MOSTRARLO POR PANTALLA CON LAS FILAS NUMERADAS
 * PEDIR POR TECLADO DOS NUMEROS DE FILA E INTERCAMBIAR SUS CONTENIDOS (LOS DE LA FILA COMPLETA)
 * VOLVER A MOSTRAR EL ARRAY
 * 
 * Ejemplo:
 * 		Fila 1: 12 15 16 18 17 18 19 35 35 45
 * 		Fila 2: 14 25 98 78 45 25 35 36 25 45
 * 		.........
 * 		Fila 5: 95 94 23 65 98 87 45 21 54 45
 * 	Introduce las filas a intercambiar:
 * 		Fila: 2
 * 		Fila: 5
 * 	El array queda así:
 * 	Fila 1: 12 15 16 18 17 18 19 35 35 45
 * 	Fila 2: 95 94 23 65 98 87 45 21 54 45
 * 	.........
 *  Fila 5: 14 25 98 78 45 25 35 36 25 45
 * 
 */
import java.util.Scanner;

public class Ejercicio09 {

	public static final int FILAS=5;
	public static final int COLS=10;
	
	public static void main(String[] args) {
		//DECLARACIÓN
		int [][]tabla;
		int fila1, fila2, aux;
		Scanner sc;

		//INSTANCIAR;
		tabla=new int[FILAS][COLS];
		sc=new Scanner(System.in);

		//LLENAR Y MOSTRAR EL ARRAY
		for(int fila=0;fila<FILAS;fila++) {
			System.out.print("Fila "+(fila+1)+": ");
			for(int col=0;col<COLS;col++) {
				tabla[fila][col]=(int)(Math.random()*90+10);
				System.out.print(tabla[fila][col]+" ");
			}
			System.out.println();
		}

		//pedir filas a intercambiar
		do {
			System.out.print("Introduce la 1ª fila a intercambiar (1-5): ");
			fila1=sc.nextInt();
			System.out.print("Introduce la 2ª fila a intercambiar (1-5): ");
			fila2=sc.nextInt();
		}while(fila1<1 || fila1>FILAS || fila2<1 || fila2>FILAS);

		for(int pos=0;pos<COLS;pos++) {
			aux=tabla[fila1-1][pos];
			tabla[fila1-1][pos]=tabla[fila2-1][pos];
			tabla[fila2-1][pos]=aux;
		}

		//MOSTRAR EL ARRAY
		for(int fila=0;fila<FILAS;fila++) {
			System.out.print("Fila "+(fila+1)+": ");
			for(int col=0;col<COLS;col++) {
				System.out.print(tabla[fila][col]+" ");
			}
			System.out.println();
		}

	}

}




