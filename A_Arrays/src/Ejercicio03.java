/*
 * LLENAR UN ARRAY CON 35 NUMEROS ALEATORIOS ENTEROS POSITIVOS DE DOS DIGITOS.
 * MOSTRARLO POR PANTALLA 10 por linea
 * 
 */
public class Ejercicio03 {
	public static final int TAM=35;
	
	public static void main(String[] args) {
		//DECLARAR VARIABLES: ARRAY
		int []numeros;
		int suma, cont;
		//INSTANCIAR EL ARRAY (DIMENSIONARLO)
		numeros=new int [TAM];
		
		System.out.println("Contenido del array:");
		for(int pos=0;pos<TAM;pos++) {
			numeros[pos]=(int)(Math.random()*90+10);
			System.out.print(numeros[pos]+" ");
			if((pos+1)%10==0){
				System.out.println();
			}
		}
		
		//MOSTRAR POR PANTALLA, SUMAR Y CONTAR LOS ELEMENTOS PARES DEL ARRAY.
		//Los elementos pares son:
			//52 34 68 74 92 42 84 24 14 94 92 52.....34
			//La suma es: 856
			//El numero de elementos pares es: 18
		/*para cada numero del array
			si el numero es par
				lo mostramos
				los sumamos
				lo contamos*/
		suma=0;
		cont=0;
		System.out.println();
		System.out.println("Los numeros pares son:");
		for(int pos=0;pos<TAM;pos++) {
			if(numeros[pos]%2==0) {
				System.out.print(numeros[pos]+" ");
				suma+=numeros[pos];
				cont++;
			}
		}
		System.out.println();
		System.out.println("El numero de elementos pares es: "+cont);
		System.out.println("la suma es: "+suma);

	}

}
