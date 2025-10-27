import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		int num1, num2;
		int mayor, menor;
		Scanner sc;
		
		sc=new Scanner(System.in);
		
		System.out.println("introduce numero 1: ");
		num1=sc.nextInt();
		System.out.println("introduce numero 2: ");
		num2=sc.nextInt();
		
		if(num1>num2) {
			mayor=num1;
			menor=num2;
		}else {
			mayor=num2;
			menor=num1;
		}
		while(menor<=mayor) {
			System.out.print(menor+" ");
			menor++;
		}

	}

}








