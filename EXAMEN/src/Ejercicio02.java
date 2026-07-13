import java.util.Scanner;

public class Ejercicio02 {
	public static final int TAM=40;
	public static void main(String[] args) {
		int []numeros;
		int numero, max;
		
		numeros=new int[TAM];

		llenar(numeros);

		mostrar(numeros);
		max=max(numeros);
		System.out.println();
		System.out.println("SE REPITE UN NUMERO TOTAL DE "+max+" ESAS SON LAS VECES QUE SE REPITE EL MAYOR");


	}

	public static void llenar(int numeros[]) {

		for(int pos=0;pos<numeros.length;pos++) {
			int aux=(int)(Math.random()*20-10);
			numeros[pos]=aux;
			
		}

	}
	public static void mostrar(int numeros[]) {
		for(int pos=0;pos<numeros.length;pos++) {
			System.out.print(numeros[pos]+" ");
			if(pos==19) {
				System.out.println();
			}
		}
	}
	
	public static int max(int numeros[]) {
		int mayor=numeros[0];
		int contar=0;
		System.out.println();
		for(int pos=0;pos<TAM;pos++) {
			if(numeros[pos]>mayor) {
				mayor=numeros[pos];
				contar+=1;
			}
		}
		return contar;
	}
	

	


}
