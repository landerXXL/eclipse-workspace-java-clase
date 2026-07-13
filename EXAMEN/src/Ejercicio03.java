import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		Scanner scFich;
		String strLinea, strFichero;
		int num;
		int suma=0;
		
		strFichero="Juegos.txt";
		
		scFich=new Scanner(System.in);

		PrintWriter pw;

		System.out.println("LISTADO DE JUEGOS:");
		try {
			scFich=new Scanner(new File(strFichero));
			
			while(scFich.hasNext()) {
				strLinea=scFich.nextLine();
				num=scFich.nextInt();
				suma+=num;
				scFich.nextLine();
				System.out.print(strLinea+", ");
			}
			System.out.println();
			System.out.println("TOTAL PRECIOS: "+suma);
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			System.out.println("No se ha encontrado el fichero");
		}
	}

}
