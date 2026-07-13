import java.util.Scanner;

public class Ejercicio01 {

	public static void main(String[] args) {
		int num=1;
		
		int numeros[];
		
		int contador=0;
		
		
		Scanner sc;
		
		sc=new Scanner(System.in);
		numeros=new int[4];
				
		
		
		do {
			for(int pos=0;pos<numeros.length;pos++) {
				System.out.println("ESCRIBE UN NUMERO POR TECLADO (0 PARA DETENERLO): ");
				numeros[pos]=sc.nextInt();
				if(numeros[pos]==0) {
					num=0;
					break;
				}
			}
			if(numeros[0]==4 && numeros[1]==5 && numeros[2]==6 && numeros[3]==7) {
				contador+=1;
			}
			
			
		}while(num != 0);
		System.out.println("La secuencia se repite "+contador+" veces");

		
	}

}
