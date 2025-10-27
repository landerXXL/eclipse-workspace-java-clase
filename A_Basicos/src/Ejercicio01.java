
public class Ejercicio01 {

	public static void main(String[] args) {
		//DECLARACION DE VARIABLES
		int num;
		String nombre;
		
		//INICIALIZAR LAS VARIABLES
		num=25;
		nombre="DAM1";
		
		//MOSTRAR VALORES
		//El valor del numero es: 25.
		System.out.println("El valor del numero es: "+num);
		//Estamos en clase de DAM1
		System.out.println("Estamos en clase de: "+nombre);		
		
		//MODIFICAR EL VALOR DEL NUMERO: SUMARLE 35
		num=num+35;  //num=60
		num+=5;	//num=65
		num=num+1; //num=66
		num++;	//num=67
		System.out.println(num+1);	//num=67
			
		//VOLVER A MOSTRAR EL VALOR DEL NUMERO
		System.out.println("El valor del numero es: "+num);
		
		System.out.println("Hola Mundo!!!");
	}

}
