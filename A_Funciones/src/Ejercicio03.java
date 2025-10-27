import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		//PROGRAMA QUE PIDA LA BASE Y EL EXPONENTE Y MEDIANTE UNA LLAMADA A LA FUNCION POTENCIA
		//CALCULE LA POTENCIA DEL PRIMERO ELEVADO AL SEGUNDO
		int base, exp;
		double resultado;

		Scanner sc;

		sc=new Scanner(System.in);

		System.out.print("DIME LA BASE: ");
		base=sc.nextInt();
		System.out.print("DIME EL EXPONENTE: ");
		exp=sc.nextInt();
		resultado=potencia(base,exp);
		System.out.println(resultado);


	}

	//HAZ UNA FUNCION QUE RECIBA COMO PARAMETROS ENTEROS Y DEVUELVA EL RESULTADO DE LA POTENCIA DEL PRIMERO ELEVADO AL SEGUNDO (NO VALE UTILIZAR 
	//LA FUNCION POW RESULTADO DOUBLE

	public static double potencia(int base, int exponente) {
		double resultado=1;
		int comodin=0;

		if(exponente>0) {
			for(int exp=exponente;exp>0;exp--) {
				resultado*=base;
			}
		}else {
			comodin=exponente*(-1);
			for(int exp=comodin;exp>0;exp--) {
				resultado*=base;
			}
			resultado=1/resultado;
		}


		return resultado;

	}


}
