/* CREAR UN ARRAY PARA GESTIONAR UN TABLERO DE AJEDREZ
 * LLENARLO CON LAS PIEZAS EN SU POSICIÓN INICIAL
 * MOSTRARLO POR PANTALLA
 * 
 * 
 BLANCAS
 T C A K Q A C T
 P P P P P P P P
 . . . . . . . .
 . . . . . . . .
 . . . . . . . .
 . . . . . . . .
 P P P P P P P P
 T C A Q K A C T
 NEGRAS
 
 
 * 
 */
import java.util.Scanner;

public class Ejercicio08 {
	public static final int TAM=8;
	public static void main(String[] args) {
		char [][]tablero;
		tablero=new char[TAM][TAM];
		int filaOrig, colOrig, filaDest, colDest;
		Scanner sc=new Scanner(System.in);
		//inicializar el tablero
		 tablero[0][0]='T';
		 tablero[0][1]='C';
		 tablero[0][2]='A';
		 tablero[0][3]='Q';
		 tablero[0][4]='K';
		 tablero[0][5]='A';
		 tablero[0][6]='C';
		 tablero[0][7]='T';
		 
		 tablero[7][0]='T';
		 tablero[7][1]='C';
		 tablero[7][2]='A';
		 tablero[7][3]='Q';
		 tablero[7][4]='K';
		 tablero[7][5]='A';
		 tablero[7][6]='C';
		 tablero[7][7]='T';
		 	//peones y vacias
		 for(int fila=1;fila<7;fila++) { //PARA CADA FILA
			 for(int col=0;col<TAM;col++) {
				 //SI ESTAMOS EN LA FILA 1 o en la 6
				 if(fila==1 || fila==6) {
					 tablero[fila][col]='P';
				 }else {
					 tablero[fila][col]='.';
				 }
			 }
			 
		 }
		 
		//MOSTAR EL TABLERO CON LAS BLANCAS ARRIBA Y LAS NEGRAS ABAJO
		System.out.println("BLANCAS");
		System.out.println("  1 2 3 4 5 6 7 8");
		for(int fila=0;fila<tablero.length;fila++) {
			System.out.print((fila+1)+" ");
			for(int col=0;col<tablero[0].length;col++) {
				System.out.print(tablero[fila][col]+" ");
			}
			System.out.println();
		}
		System.out.println("NEGRAS");
		
		//MOSTRAR EL TABLERO CON LAS NEGRAS ARRIBA Y LAS BLANCAS ABAJO
		System.out.println();
		System.out.println("NEGRAS");
		System.out.println("  8 7 6 5 4 3 2 1");
		for(int fila=TAM-1;fila>=0;fila--) {
			System.out.print((fila+1)+" ");
			for(int col=TAM-1;col>=0;col--) {
				System.out.print(tablero[fila][col]+" ");
			}
			System.out.println();
		}
		System.out.println("BLANCAS");
		
		//PEDIR UNA JUGADA PIDIENDO ORIGEN Y DESTINO
			//ORIGEN: Fila y Columna: debe estar entre 1 y 8 y además debe haber una ficha
			//DESTINO: Fila y Columna: debe estar entre 1 y 8 
		System.out.println("Introduce casilla ORIGEN:");
		do {
			System.out.print("Introduce fila (1-8): ");
			filaOrig=sc.nextInt();
			System.out.print("Introduce columna (1-8): ");
			colOrig=sc.nextInt();
		} while(filaOrig<1 || filaOrig>8|| colOrig<1 || colOrig>8 || tablero[filaOrig-1][colOrig-1]=='.');		
		
		System.out.println("Introduce casilla DESTINO:");
		do {
			System.out.print("Introduce fila (1-8): ");
			filaDest=sc.nextInt();
			System.out.print("Introduce columna (1-8): ");
			colDest=sc.nextInt();
		} while(filaDest<1 || filaDest>8|| colDest<1 || colDest>8);		
		
		//MOVER LA PIEZA
		tablero[filaDest-1][colDest-1]=tablero[filaOrig-1][colOrig-1];
		tablero[filaOrig-1][colOrig-1]='.';
		
		//MOSTAR EL TABLERO CON LAS BLANCAS ARRIBA Y LAS NEGRAS ABAJO
		System.out.println("BLANCAS");
		System.out.println("  1 2 3 4 5 6 7 8");
		for(int fila=0;fila<tablero.length;fila++) {
			System.out.print((fila+1)+" ");
			for(int col=0;col<tablero[0].length;col++) {
				System.out.print(tablero[fila][col]+" ");
			}
			System.out.println();
		}
		System.out.println("NEGRAS");
				
		
	}//FIN DEL MAIN



}
