import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio02 {

	public static void main(String[] args) {
		//PROGRAMA QUE PIDA POR TECLADO LOS NOMBRES DE LOS FICHEROS ORIGEN Y DESTINO 
		//EL PROGRAMA REALIZARA UNA COPIA DEL ORIGEN SOBRE EL DESTINO
		//COSAS A CONTROLAR:
		//SI EL FICHERO ORIGEN NO EXISTE => NO SE PUEDE HACER NADA (SE ACABA EL PROGRAMA)
		//SI EL FICHERO DESTINO EXISTE => AVISO Y PREGUNTAR AL USUARIO
		//SI EL USUARIO QUIERE CONTINUAR => REALIZAR LA COPIA
		//SI NO => NO HACER LA COPIA (SE ACABA EL PROGRAMA)
		//DECLARACION
		Scanner scTeclado, scConfirmacion, scFich, scFich2;
		String strLinea, strFichero1, strFichero2;
		File fichero;

		scTeclado=new Scanner(System.in);
		scConfirmacion=new Scanner(System.in);

		PrintWriter pw;

		//PEDIR NOMBRE DEL FICHERO POR TECLADO
		System.out.println("DIME EL NOMBRE DEL ORIGEN DEL FICHERO ");
		strFichero1=scTeclado.nextLine();
		System.out.println("DIME EL NOMBRE DEL DESTINO DEL FICHERO ");
		strFichero2=scTeclado.nextLine();

		fichero=new File(strFichero2);

		try {
			scFich=new Scanner(new File(strFichero1));
			//TODO VA BIEN: LEEMOS EL FICHERO Y LO MOSTRAMOS POR PANTALLA


			if(fichero.exists()) {
				System.out.println("El fichero existe quieres sobrescribirlo si quiere continuar pulse S/N");
				String intConfirmacion=scTeclado.next();
				if(intConfirmacion.equalsIgnoreCase("S")) {
					pw=new PrintWriter(fichero);
					while(scFich.hasNext()) {
						strLinea=scFich.nextLine();
						pw.println(strLinea);

					}
					System.out.println("SOBRESCRIBIDO CORRECTAMENTE");
					pw.close();
					scFich.close();
				}else {
					System.out.println("CANCELADO");
					System.exit(0);
				}
			}else {
				pw=new PrintWriter(fichero);
				while(scFich.hasNext()) {
					strLinea=scFich.nextLine();
					pw.println(strLinea);

				}
				System.out.println("CREADO CORRECTAMENTE");
				pw.close();
				scFich.close();
			}

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			System.out.println("No se ha encontrado el fichero");
			System.exit(0);
		}




	}

}
