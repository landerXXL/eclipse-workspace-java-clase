/*PROGRAMA QUE MUESTRE POR PANTALLA LOS NUMEROS DE 1 AL 100 DE FORMA ASCENDENTE
 * 
 */
public class Ejercicio01 {

	public static void main(String[] args) {
		//DECLARAR VARIABLES
		int num, cont;
		
		//MOSTRAR RESULTADO
		num=1;
		cont=0;
		while(num<=100) {
			System.out.print(num+" ");
			//OPCION 1
			/*if(num==20 || num==40 || num==60 || num==80) {
				System.out.println();
			}*/
			
			//OPCION 2
		/*	cont++;
			if(cont==20) {
				System.out.println();
				cont=0;
			}*/
			
			//OPCION 3
			//OPERACION % (RESTO DE DIVISION ENTERA)
			if(num%20==0) {
				System.out.println();
			}
			
			num++;
		}
		
	}

}
