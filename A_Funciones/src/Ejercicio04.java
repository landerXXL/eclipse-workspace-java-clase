
public class Ejercicio04 {
	//MEDIANTE LLAMADAS A LAS FUNCIONES:
	//LLENAR UN ARRAY DE 20 ELEMENTOS CON NUMEROS ENTEROS
	//MOSTRAR DOS ARRAYS DE NUMEROS ENTEROS
	//ORDENAR LOS DOS ARRAYS Y MOSTRARLOS ORDENADOS
	//TENEMOS UN TERCER ARRAY DE 40 ELEMENTOS VACIO
	public static final int TAM=20;

	public static void main(String[] args) {
		int []numeros;
		int []numeros2;
		int []numeros3;

		numeros=new int [TAM];
		numeros2=new int [TAM];
		numeros3=new int [TAM*2];

		llenar(numeros);
		llenar(numeros2);
		System.out.println("PRIMER ARRAY:");
		mostrar(numeros);
		System.out.println("SEGUNDO ARRAY:");
		mostrar(numeros2);
		ordenar(numeros);
		ordenar(numeros2);
		System.out.println("PRIMER ARRAY ORDENADO:");
		mostrar(numeros);
		System.out.println("SEGUNDO ARRAY ORDENADO:");
		mostrar(numeros2);
		juntos(numeros,numeros2,numeros3);
		System.out.println("JUNTOS:");
		mostrar(numeros3);
	}

	//HACER LAS SIGUIENTES FUNCIONES:

	//FUNCION QUE RECIBA DOS ARRAYS ORDENADOS COMO PARAMETROS Y META EN UN TERCER ARRAY
	//TAMBIEN RECIBIDO COMO PARAMETRO LOS ELEMENTOS DE LOS DOS ARRAYS ANTERIORES DE FORMA ORDENADA

	//FUNCION PARA LLENAR UN ARRAY RECIBIDO COMO PARAMETRO CON NUMEROS ENTEROS ALEATORIOS DE DOS DIGITOS
	public static void llenar(int []numeros) {
		for(int i=0;i<TAM;i++) {
			numeros[i]=(int)(Math.random()*90+10);
		}
	}


	//FUNCION PARA MOSTRAR POR PANTALLA UN ARRAY RECIBIDO COMO PARAMETRO
	public static void mostrar(int []numeros) {
		for(int i=0;i<numeros.length;i++) {
			System.out.print(" "+numeros[i]+" ");
		}
		System.out.println();
	}

	//FUNCION QUE ORDENE DE FORMA ASCENDENTE UN ARRAY RECIBIDO COMO PARAMETRO (METODO BURBUJA)
	public static void ordenar(int []numeros) {
		boolean ordenado;
		int aux=0;
		for(int i=0;i<TAM;i++) {
			ordenado=true;
			for(int j=0;j<TAM-i-1;j++) {
				if(numeros[j]>numeros[j+1]) {
					aux=numeros[j];
					numeros[j]=numeros[j+1];
					numeros[j+1]=aux;
					ordenado=false;
				}
			}
			if(ordenado){
				break;
			}
		}
	}

	public static void juntos(int []numeros1, int []numeros2, int []numeros3) {
		int array1=0;
		int array2=0;

		for(int i=0; i<numeros3.length-1;i++) {
			
			if(array1<20 && array2<20) {
				if(numeros1[array1]>numeros2[array2]) {
					numeros3[i]=numeros2[array2];
					array2++;
				}
				else {
					numeros3[i]=numeros1[array1];
					array1++;
				}
			}
			if(array1<20) {
				for(int j=0; j<numeros1.length-1;j++) {
					numeros3[i+1]=numeros1[array1];
				}
			}else {
				for(int j=0; j<numeros2.length-1;j++) {
					numeros3[i+1]=numeros2[array2];
				}
			}	
		}
	}
}
