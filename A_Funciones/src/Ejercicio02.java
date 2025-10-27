import java.util.Scanner;


public class Ejercicio02 {
	public static final int TAM=10;
	public static void main(String[] args) {
		//PROGRAMA QUE CALCULE EL FACTORIAL DE LOS NUMEROS INTRODUCIDOS POR TECLADO. EL PROGRAMA TERMINARA
		//CUANDO TECLEEMOS EL NUMERO -99
		//EL PROGRAMA MOSTRARA UN MENSAJE DE ERROR Y NO LLAMARA A LA FNCION PARA NUMEROS NEGATIVOS
		int num;
		double resultado;

		int []numeros;

		numeros=new int[TAM];

		Scanner sc;

		sc=new Scanner(System.in);

		do {
			System.out.print("INTRODUCE UN NUMERO PARA CALCULAR SU FACTORIAL (-99 PARA TERMINAR): ");
			num=sc.nextInt();
			if(num>=0) {
				resultado=factorial(num);
				System.out.println(resultado);
			}else {
				System.err.println("NO EXISTE FACTORIAL DE NUMEROS NEGATIVOS....");
			}
		}while(num!=-99);



		//A CONTINUACION LLENAR UN ARRAY DE 10 ELEMENTOS CON LOS 10 PRIMEROS NUMEROS POSITIVOS IMPARES (FUNCION) y mostrarlos con otra funcion
		llenar(numeros);
		mostrar(numeros);

	}//FINAL MAIN
	
	
	//FUNCION QUE CALCULE EL FACTORIAL DE UN NUMERO RECIBIDO COMO PARAMETRO Y DEVUELVA SI RESULTADO
	//NUMERO RECIBIDO COMO PARAMETRO: INT
	//RESULTADO: DOUBLE
	public static double factorial(int num) {

		double resultado = 1;

		for(int cont=num; cont>=1; cont--) {
			resultado*=cont;
		}

		return resultado;
	}

	//FUNCION QUE LLENE UN ARRAY CON LOS 10 PRIMEROS NUMEROS IMPARES POSITIVOS 
	public static void llenar(int numeros[]) {
		int pos;
		int aux;

		aux=1;
		pos=0;

		
		for(int posi=0; posi<TAM; posi++) {
			numeros[posi]=aux;
			aux+=2;
		}
		
		//OTRA FORMA
		for(int i=0; i<=19; i++) {
			if(i%2!=0) {
				numeros[pos]=i;
				pos++;
			}
		}

		//otra dorma
		for(int posi=0; posi<TAM; posi++) {
			numeros[posi]=posi*2+1;

		}
	}
	
	public static void mostrar(int []numeros) {
		for(int i=0; i<TAM; i++) {
			System.out.println(numeros[i]+" ");
		}
	}


}
