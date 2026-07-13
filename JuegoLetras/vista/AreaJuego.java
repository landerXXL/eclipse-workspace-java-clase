import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

import javax.swing.JPanel;

public class AreaJuego extends JPanel{
	public static final int PRESENT=0;
	public static final int JUEGO=1;
	public static final int COMPROBAR=2;
	
	private String letras="ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
	private Cuadrado cuadrado;
	private Circulo circulo;
	private ArrayList<Cuadrado> arrayCuadrados;
	private ArrayList<Circulo> arrayCirculos;

	private JuegoLetras juegoLetras;
	private EventosAreaJuego eventosAreaJuego;
	private int estadoJuego;
	
	private int aciertos;
	private int fallos;
	
	
	//CONSTRUCTOR
	public AreaJuego(JuegoLetras juegoLetras) {
		setBackground(Color.WHITE);
		this.juegoLetras=juegoLetras;
		estadoJuego=PRESENT;
		aciertos=fallos=0;
		circulo=new Circulo(Color.PINK, Cuadrado.TAM, Cuadrado.TAM, "G", 10, 500, 5, 1, -1);
		cuadrado=new Cuadrado(Color.CYAN, Cuadrado.TAM, Cuadrado.TAM, "g", 700, 10, 5, -1, 1);
		
		arrayCuadrados=new ArrayList<Cuadrado>();
		arrayCirculos=new ArrayList<Circulo>();
		
		eventosAreaJuego=new EventosAreaJuego(this);
		
	}//FIN DEL CONSTRUCTOR
	
	@Override
	public void paint(Graphics g) {
		//DIBUJA TOOOOOOOOOOOOODOS 
		// TODO Auto-generated method stub
		super.paint(g);
		if(estadoJuego==PRESENT) {
			cuadrado.dibujar(g);
			circulo.dibujar(g);
			
		}else {//ESTAMOS EN MODO JUEGO
			for (Cuadrado cuadrado: arrayCuadrados) {
				cuadrado.dibujar(g);
			}
			for (Circulo circulo : arrayCirculos) {
				circulo.dibujar(g);
			}
			if(estadoJuego==COMPROBAR) {
				g.setColor(Color.GREEN);
				g.drawString("ACIERTOS:"+aciertos, 300, 300);
				g.setColor(Color.RED);
				g.drawString("FALLOS:"+fallos, 300, 350);
				
			}
			
		}
	}

	public void crearObjetos() {
		int cantidad;
		Cuadrado cuadrado;
		Circulo circulo;
		//INSTANCIAR LOS ARRAYLIST
		arrayCuadrados.clear();
		arrayCirculos.clear();
		
		//CREAR CUADRADOS Y CIRCULOS, POSICIONARLOS y meterlos al arraylist
		if(juegoLetras.getRbFacil().isSelected()) {
			cantidad=5;
		}else if(juegoLetras.getRbMedio().isSelected()) {
			cantidad=10;
		}else {
			cantidad=15;
		}
		
		for(int cont=0;cont<cantidad;cont++) {
			cuadrado=new Cuadrado();
			circulo=new Circulo();
			//falta la posicion
			cuadrado.setPosX(50+(Cuadrado.TAM+Cuadrado.SEP)*(cont%5));
			cuadrado.setPosY(20+(Cuadrado.TAM+Cuadrado.SEP)*(cont/5));
			arrayCuadrados.add(cuadrado);
			circulo.setPosX(50+(Circulo.TAM+Circulo.SEP)*(cont%5));
			circulo.setPosY(250+(Circulo.TAM+Circulo.SEP)*(cont/5));
			circulo.setPosXinic(circulo.getPosX());
			circulo.setPosYinic(circulo.getPosY());
			circulo.setColor(Color.pink);
			arrayCirculos.add(circulo);
		}
		
		//CREAR LETRAS ALEATORIAS PARA LOS CUADRADOS
		crearLetrasCuadrados();
		crearLetrasCirculos();
		
	}
	
	private void crearLetrasCirculos() {
		Collections.shuffle(arrayCirculos);
		//COPIAR LAS LETRAS DE LOS CUADRADOS A LOS CIRCULOS CONVERTIDAS A MINUSCULAS
		for (int i=0;i<arrayCuadrados.size();i++) {
			arrayCirculos.get(i).setLetra(arrayCuadrados.get(i).getLetra().toLowerCase());
		}
		
	}

	private void crearLetrasCuadrados() {
		Random r;
		int pos;
		String letra;
		r=new Random();
		for(int i=0;i<arrayCuadrados.size();i++) {
			//GENERAR LETRA Y GUARDARLA EN EL CUADRDADO ACTUAL
			pos=r.nextInt(letras.length());
			letra=letras.charAt(pos)+"";
			arrayCuadrados.get(i).setLetra(letra);
			for(int j=0;j>i;j++) {
				//COMPROBAR QUE EN LAS ANTERIORES NO ESTA REPETIDA
				if(arrayCuadrados.get(j).getLetra().equals(letra)) {
					i--;
					break;
				}
			}
		}
	}

	//GETTERS Y SETTERS
	public String getLetras() {
		return letras;
	}

	public void setLetras(String letras) {
		this.letras = letras;
	}

	public Cuadrado getCuadrado() {
		return cuadrado;
	}

	public void setCuadrado(Cuadrado cuadrado) {
		this.cuadrado = cuadrado;
	}

	public Circulo getCirculo() {
		return circulo;
	}

	public void setCirculo(Circulo circulo) {
		this.circulo = circulo;
	}

	public ArrayList<Cuadrado> getArrayCuadrados() {
		return arrayCuadrados;
	}

	public void setArrayCuadrados(ArrayList<Cuadrado> arrayCuadrados) {
		this.arrayCuadrados = arrayCuadrados;
	}

	public ArrayList<Circulo> getArrayCirculos() {
		return arrayCirculos;
	}

	public void setArrayCirculos(ArrayList<Circulo> arrayCirculos) {
		this.arrayCirculos = arrayCirculos;
	}

	public JuegoLetras getJuegoLetras() {
		return juegoLetras;
	}

	public void setJuegoLetras(JuegoLetras juegoLetras) {
		this.juegoLetras = juegoLetras;
	}

	public EventosAreaJuego getEventosAreaJuego() {
		return eventosAreaJuego;
	}

	public void setEventosAreaJuego(EventosAreaJuego eventosAreaJuego) {
		this.eventosAreaJuego = eventosAreaJuego;
	}

	public int getEstadoJuego() {
		return estadoJuego;
	}

	public void setEstadoJuego(int estadoJuego) {
		this.estadoJuego = estadoJuego;
	}

	public void comprobar() {
		aciertos=fallos=0;
		estadoJuego=COMPROBAR;
		for(int i=0;i<arrayCirculos.size();i++) {
			if(arrayCirculos.get(i).getLetra().equalsIgnoreCase(arrayCirculos.get(i).getPareja().getLetra())) {
				arrayCirculos.get(i).setColor(Color.GREEN);
				aciertos++;
			}else {
				arrayCirculos.get(i).setColor(Color.RED);
				fallos++;
			}
		}
	}


}





