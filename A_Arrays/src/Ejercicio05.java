/*LLENAR UN ARRAY DE 20 ELEMENTOS CON NUMEROS ALEATORIOS ENTEROS POSITIVOS 
 * ENTRE 1 Y 50 Y MOSTRARLO POR PANTALLA.
 * BUSCAR EL MAYOR DENTRO DEL ARRAY Y MOSTRARLO POR PANTALLA.
 * 
 */
public class Ejercicio05 {
	public static final int TAM=20;
	
	public static void main(String[] args) {
		//DECLARACION
		int []numeros;
		int mayor, posMayor, aux;
		//INSTANCIAR
		numeros=new int[TAM];
		//LLENAR Y MOSTRAR EL ARRAY
		for(int pos=0;pos<TAM;pos++) {
			numeros[pos]=(int)(Math.random()*101-50);
			System.out.print(numeros[pos]+" ");
		}
		//BUSCAR EL MAYOR Y MOSTRARLO POR PANTALLA
		mayor=numeros[0];
		posMayor=0;
		System.out.println();
		for(int pos=0;pos<TAM;pos++) {
			if(numeros[pos]>mayor) {
				mayor=numeros[pos];
				//guardar la posicion
				posMayor=pos;
			}
		}
		System.out.println("El mayor es: "+mayor);
		//INTERCAMBIE EL MAYOR CON EL DE LA ÚLTIMA POSICION
		/*numeros[posMayor]=numeros[TAM-1];
		numeros[TAM-1]=mayor;*/
		aux=numeros[TAM-1];
		numeros[TAM-1]=numeros[posMayor];
		numeros[posMayor]=aux;
		
		//VOLVER A MOSTRAR EL ARRAY
		System.out.println();
		for(int pos=0;pos<TAM;pos++) {
			System.out.print(numeros[pos]+" ");
		}
	}

}


