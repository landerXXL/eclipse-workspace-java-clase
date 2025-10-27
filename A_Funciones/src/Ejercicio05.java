import java.util.Scanner;

public class Ejercicio05 {

	public static void main(String[] args) {
		//UTILIZANDO FUNCIONES:
		//LLENAR UN ARRAY CON 20 NUMEROS ALEATORIOS ENTRE 1 y 100
		//MOSTRARLO PARA PODER COMPROBAR
		//PEDIR POR TECLADO DOS VALORES NUMERICOS
		//MEDIANTE UNA LLAMADA A LA FUNCION MOSTRAR UN MENSAJE POR PANTALLA INDICANDO SI LOS DOS NUMEROS ESTAN EN EL ARRAY O NO
		int []numeros;
		int num1, num2;
		Scanner sc;

		sc=new Scanner(System.in);
		numeros=new int[20];



		llenar(numeros);
		mostrar(numeros);

		System.out.println("DIME UN NUMERO");
		num1=sc.nextInt();
		System.out.println("DIME OTRO NUMERO");
		num2=sc.nextInt();

		if(confirmar(numeros,num1,num2)) {
			System.out.println("LOS DOS NUMEROS ESTAN EN EL ARRAY");
		}else {
			System.out.println("LOS DOS NUMEROS NO ESTAN EN EK ARRAY");
		}

	}

	public static void llenar(int []numeros) {
		for(int i=0;i<numeros.length;i++) {
			numeros[i]=(int)(Math.random()*99+1);
		}
	}


	//FUNCION PARA MOSTRAR POR PANTALLA UN ARRAY RECIBIDO COMO PARAMETRO
	public static void mostrar(int []numeros) {
		for(int i=0;i<numeros.length;i++) {
			System.out.print(" "+numeros[i]+" ");
		}
		System.out.println();
	}

	//FUNCION QUE RECIBA COMO PARAMETROS UN ARRAY DE NUMEROS ENTEROS Y DOS NUMEROS Y DEVUELVA
	//EL VALOR VERDADERO SOLO SI LOS DOS NUMEROS ESTAN EN EL ARRAY FALSO EN CASO CONTRARIO
	public static boolean confirmar(int []numeros, int num1, int num2) {
		boolean check1=false;
		boolean check2=false;
		for(int i=0; i<numeros.length-1;i++) {
			
			if(numeros[i]==num1) {
				check1=true;
			}
			if(numeros[i]==num2) {
				check2=true;
			}
		}
		/*if(check1 && check2) {
			return true;
		}else {
			return false;
		}*/
		return (check1 && check2);
	}
}
