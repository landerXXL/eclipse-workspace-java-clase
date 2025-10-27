import java.util.Scanner;
/*PROGRAMA QUE LEA UNA NOTA NUMERICA ENTERA POR TECLADO Y MUESTRE POR PANTALLA ESA NOTA EN
 * FORMA DE TEXTO SEGÚN ESTA TABLA:
 * 0<=NOTA<3 -> MD o OG
 * 3<=nota<5 -> INS o GU
 * 5<=nota<6 -> SF o NH
 * 6<=nota<7 -> BN o ON
 * 7<=nota<9 -> NT o OO
 * 9<=nota<=10 -> SB o BK
 * 
 * Ejemplo:
 * Introduce una nota (0-10): 15
 * Nota no válida -> Se acaba el programa
 * 
 * Introduce una nota (0-10): 7
 * Has sacado NT o OO
 * 
 */
public class Ejercicio05 {

	public static void main(String[] args) {
		//DECLARACION DE VARIABLES
		int nota;
		Scanner sc;
		//INSTANCIAR SCANNER
		sc=new Scanner(System.in);
		//LEER LA NOTA POR TECLADO
		System.out.println("Introduce una nota (1-10): ");
		nota=sc.nextInt();
		
		//MOSTRAR EL VALOR DE LA NOTA EN FORMATO DE TEXTO SEGÚN SEA SU VALOR
		switch (nota) {
			case 0, 1, 2: System.out.println("La nota es MD");
						break;
			case 3, 4: System.out.println("La nota es INS");
					break;
			case 5: System.out.println("La nota es SF");
					break;
			case 6: System.out.println("La nota es BN");
					break;
			case 7, 8: System.out.println("La nota es NT");
					break;
			case 9, 10: System.out.println("La nota es SOB");
					break;
			default: System.out.println("La nota que has introducido no es válida");
		}

	}

}




