import java.util.Scanner;

public class Ejercicio01 {
	//PROGRAMA QUE LEA POR TECLADO DOS NUMEROS Y MUESTRE POR PANTALLA LA SUMA DE AMBOS
	public static void main(String[] args) {
		int result;
		Scanner sc;
		int num1, num2, resultado;
		
		sc=new Scanner(System.in);
		
		System.out.println("INTRODUCE NUMERO 1");
		num1=sc.nextInt();
		System.out.println("INTRODUCE NUMERO 2");
		num2=sc.nextInt();
		
		resultado=sumar(num1,num2);
		System.out.println("LA SUMA ES: "+resultado);
	}
	
	//FUNCION QUE REALICE LA SUMA DE DOS NUMEROS RECIBIDOS COMO PARAMETROS Y DEVUELVA EL RESULTA DE ESA SUMA
	public static int sumar(int n1, int n2) {
		int result;
		result=n1+n2;
		 
		return result;
	}
}
