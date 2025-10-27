import java.util.Scanner;
/* PROGRAMA QUE PIDA POR TECLADO EL NUMERO DE PERSONAS QUE QUIERO GESTIONAR.
 * CREAR DOS ARRAYS PARA GUARDAR LOS NOMBRES Y LAS EDADES DE TANTAS PERSONAS
 * COMO HAYA INDICADO EL USUARIO. 
 * PEDIR POR TECLADO LOS NOMBRES Y LAS EDADES Y GUARDARLAS.
 * MOSTRAR POR PANTALLA NOMBRE Y EDAD DE LOS MAYORES DE 18 AÑOS
 * Ejemplo: ¿Cuántas personas quieres? 4
	 * Nombre 1: Jokin
	 * Edad 1: 21
	 * Nombre 2: Yossif
	 * Edad 2: 20
	 * Nombre 3: Alex
	 * Edad 3: 20
	 * Nombre 4: Lander
	 * Edad 4: 20
 * 	Los mayores de edad son:
 */
public class Ejercicio04 {

	public static void main(String[] args) {
		//DECLARACIÓN
		int numPersonas;
		int []edades;
		String []nombres;
		Scanner sc;
		
		//PEDIR POR TECLADO EL NUMERO DE PERSONAS
		sc=new Scanner(System.in);
		System.out.println("Introduce el numero de personas: ");
		numPersonas=sc.nextInt();
		
		//INSTANCIAR ARRAYS: crearlos con un tamaño
		nombres=new String[numPersonas];
		edades=new int[numPersonas];
		
		//llenar los arrays
		for(int pos=0;pos<numPersonas;pos++) {
			System.out.print("Nombre "+(pos+1)+": ");
			nombres[pos]=sc.next();
			System.out.print("Edad "+(pos+1)+": ");
			edades[pos]=sc.nextInt();
		}
		
		//BUSCAR Y MOSTRAR LOS MAYORES DE EDAD
		for(int pos=0;pos<numPersonas;pos++) {
			if(edades[pos]>=18) {
				System.out.println(nombres[pos]+": "+edades[pos]);
			}
		}
		
		
	}

}
