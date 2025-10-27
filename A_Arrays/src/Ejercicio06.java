/* PROGRAMA QUE LLENE UN ARRAY DE 15 ELEMENTOS CON NUMEROS ALEATORIOS ENTEROS
 * ENTRE 1 Y 100. MOSTRAR EL ARRAY EN UNA LINEA
 * A CONTINUACIÓN DESPLAZAR LOS ELEMENTOS DEL ARRAY UNA POSICIÓN A LA DERCHA,
 * COLOCANDO EL ELEMENTO DE LA ÚLTIMA POSICIÓN EN LA POSICION 0.
 * VOLVER A MOSTRAR EL ARRAY EN UNA LINEA
 * 
 */
public class Ejercicio06 {
	public static final int TAM=15;
	
	public static void main(String[] args) {
		int []numeros;
		int aux;
		
		numeros=new int[TAM];
		//llenar el array
		for(int pos=0;pos<TAM;pos++) {
			numeros[pos]=(int)(Math.random()*100+1);
			System.out.print(numeros[pos]+" ");
		}
		
		System.out.println();
		//DESPLAZAR EL CONTENIDO UNA POSICION A LA DERECHA
		aux=numeros[TAM-1];
		for(int pos=TAM-1;pos>0;pos--) {
			numeros[pos]=numeros[pos-1];
		}
		numeros[0]=aux;
		
		//VOLVER A MOSTRARLO
		System.out.println();
		for(int pos=0;pos<TAM;pos++) {
			System.out.print(numeros[pos]+" ");
		}
		
	}

}



