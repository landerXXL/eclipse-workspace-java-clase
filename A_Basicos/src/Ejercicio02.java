import java.util.Scanner;

//LEER POR TECLADO COMO int LA BASE Y LA ALTURA DE UN TRIÁNGULO 
//Y MUESTRE POR PANTALLA SU ÁREA.
//CONTROLAR QUE LA BASE Y LA ALTURA NO SEAN NEGATIVAS MOSTRANDO UN MENSAJE
//AL USUARIO INDICANDO CUÁL NO PUEDE SER NEGATIVO.

public class Ejercicio02 {

	public static void main(String[] args) {
		//ENTRADA DE DATOS POR TECLADO EN MODO CONSOLA
		Scanner sc;
		int base, altura;
		float area;
		
		//INSTANCIAR EL SCANNER
		sc=new Scanner(System.in);
		
		//LEER DATOS POR TECLADO
		System.out.print("Introduce la base: ");
		base=sc.nextInt();
		if(base<=0) {
			System.out.println("La base no puede ser negativa");
			return;
		}
		System.out.print("Introduce la altura: ");
		altura=sc.nextInt();
		if(altura<=0) {
			System.out.println("La altura no puede ser negativa");
			return;
		}
		//REALIZAR CALCULOS
		area=(float)base*altura/2;
		
		//MOSTRAR RESULTADO (OPCION 1)
		if(base<=0)  {
			System.out.println("La base no puede ser 0 o negativa");
		}else if(altura<=0) {
			System.out.println("La altura no puede ser 0 o negativa");
		}else {
			System.out.println("Area: "+area);
		}
		
		
		//MOSTRAR RESULTADO (OPCION 2)
		if(area>0 && altura>0 && base>0) {
		System.out.println("Area: "+area);
		} else {
			System.out.println("La base y la altura deben ser positivas...");
		}
		
		
	}

}
