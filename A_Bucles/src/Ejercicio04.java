import java.util.Scanner;

public class Ejercicio04 {

	public static void main(String[] args) {
		int num, cont;
		Scanner sc;

		sc=new Scanner(System.in);

		System.out.print("Introduce un numero positivo: ");
		num=sc.nextInt();
		if(num<3) {
			System.out.println("No existe ningun multiplo de 3 entre 1 y "+num);
			return;
		}

		cont=3;
		while(cont<=num) {
			System.out.print(cont+" ");
			cont+=3;
		}

		for(cont=3;cont<=num;cont+=3) {
			System.out.print(cont+" ");
		}

	}

}


