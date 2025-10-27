/* LLENAR UN ARRAY DE 20 ELEMENTOS CON NUMEROS ALEATORIOS ENTEROS POSITIVOS DE 2 
 * DIGITOS. MOSTRARLO.
 * A CONTINUACIÓN ORDENARLO DE FORMA ASCENDENTE
 * VOLVER A MOSTRARLO ORDENADO
 *  
 */
public class Ejercicio07 {
	public static final int TAM=50;
	public static void main(String[] args) {
		//DECLARACION+
		int []numeros;
		int aux;
		boolean ordenado;

		numeros=new int[TAM];
		//LLENAR Y MOSTRAR EL ARRAY
		for(int pos=0;pos<TAM;pos++) {
			numeros[pos]=(int)(Math.random()*90+10);
			System.out.print(numeros[pos]+" ");
		}
		//ORDENARLO DE MENOR A MAYOR - MÉTODO DE LA BURBUJA
		aux=0;

		for(int i=0;i<TAM;i++) {//tantas pasadas sobre el array como elementos tiene
			//recorrer el array comparando cada elemento con el siguiente
			//e intercambiandolos si el actual es mayor que el siguiente
			ordenado=true;
			for(int j=0;j<TAM-i-1;j++) {
				if(numeros[j]>numeros[j+1]) {
					aux=numeros[j];
					numeros[j]=numeros[j+1];
					numeros[j+1]=aux;
					ordenado=false;
				} 
			}
			if(ordenado) {
				break;
			}
		}

		//VOLVER A MOSTRAR EL ARRAY
		System.out.println();
		for(int pos=0;pos<TAM;pos++) {
			System.out.print(numeros[pos]+" ");
		}
	}

}



