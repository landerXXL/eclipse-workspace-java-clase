/* PROGRAMA QUE LLENE UN ARRAY DE 30 ELEMENTOS CON NUMEROS ALEATORIOS ENTEROS POSITIVOS 
 * ENTRE 1 Y 100 AMBOS INCLUIDOS.
 * 
 * Generar un número aleatorios:
 * 		int num;
 * 		num= (int) (Math.random()*100+1);
 */
public class Ejercicio02 {
	//CONSTANTE PARA EL TAMAÑO DEL ARRAY
	public static final int TAM=30;
	public static void main(String[] args) {
		//DECLARAR VARIABLES: ARRAY
		int []numeros;
		int num;
		//INSTANCIAR EL ARRAY (DIMENSIONARLO)
		numeros=new int [TAM];
		
		//BUCLE PARA LLENAR EL ARRAY CON NUMEROS ALEATORIOS
		/*int pos=0;
		while(pos<TAM) {
			num=(int)(Math.random()*100+1);
			numeros[pos]=num;
			pos++;
		}*/
		
		for(int pos=0;pos<numeros.length;pos++){
			numeros[pos]=(int)(Math.random()*100+1);
		}
		
		//MOSTRAR EL CONTENIDO DEL ARRAY POR PANTALLA (6 por linea)
		System.out.println("Este es el contenido del array: ");
		int cont=0;
		for(int pos=0;pos<numeros.length;pos++) {
			System.out.print(numeros[pos]+" ");
			/*cont++;
			if(cont==6) {
				System.out.println();
				cont=0;
			}*/
			if((pos+1)%6==0) {
				System.out.println();
			}
		}
		
		//MOSTRAR EL CONTENIDO DEL ARRAY EN ORDEN INVERSO: 6 POR LINEA
		System.out.println("Ahora los mostramos al revés");
		for(int pos=numeros.length-1;pos>=0;pos--) {
			System.out.print(numeros[pos]+" ");
			if(pos%6==0) {
				System.out.println();
			}
		}
		
		

	}

}





