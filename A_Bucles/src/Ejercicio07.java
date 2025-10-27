/* PROGRAMA QUE PIDA POR TECLADO EL NUMERO DE ALUMNOS MATRICULADOS (>0).
 * A CONTINUACIÓN, PARA CADA ALUMNO PEDIR POR TECLADO COMO NUMERO ENTERO LA NOTA DE CADA ALUMNO entre 0 y 10.
 * AL FINAL MOSTRAR POR PANTALLA EL NUMERO DE APROBADOS Y LA NOTA MEDIA DE TODOS.
 * 
 *  EJEMPLO:
 *  	Introduce el numero de alumnos: 6
 *  	Introduce las notas de los alumnos:
 *  	Alumno 1: 7
 *  	Alumno 2: 3
 *  	Alumno 3: 10
 *  	Alumno 4: 8
 *  	Alumno 5: 6
 *  	Alumno 6: 4
 *  	El numero de aprobados es: 5
 *  	La nota media es: 6,33
 * 
 */

import java.util.Scanner;

public class Ejercicio07 {

	public static void main(String[] args) {
		int nota, numAlumnos, numAprobados, sumaNotas;
		float media;
		Scanner sc;
		
		sc=new Scanner(System.in);
		
		//PEDIR POR TECLADO NUMERO DE ALUMNOS (>0)
		do {
			System.out.print("Introduce el numero de alumnos (>0): ");
			numAlumnos=sc.nextInt();
		} while (numAlumnos<=0);
		
		//PEDIR POR TECLADO NOTA DE CADA ALUMNO (ENTRE 0 Y 10)
		sumaNotas=0;
		numAprobados=0;
		System.out.println("Introduce las notas de los alumnos:");
		for(int cont=1;cont<=numAlumnos;cont++) {
			
			System.out.print("Alumno "+cont+": ");
			nota=sc.nextInt();
			while(nota<0 || nota>10) {
				System.out.print("Nota Incorrecta. Introduce de nuevo. Alumno "+cont+": ");
				nota=sc.nextInt();
			}
			
			sumaNotas=sumaNotas+nota;
			if(nota>=5) {
				numAprobados++;
			}
		}
		
		//MOSTRAR NUMERO DE APROBADOS Y MEDIA
		System.out.println("El numero de aprobados es: "+numAprobados);
		media=(float)sumaNotas/numAlumnos;
		System.out.println("La nota media es: "+media);
		
	}

}






