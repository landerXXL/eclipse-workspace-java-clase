import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;

public class Alfil extends Pieza{
	private Image[] imagen;
	private AreaJuego areaJuego;
	
	public Alfil(int color, int fila, int columna, int filaAnterior, int columnaAnteior) {
		super(color, fila, columna, filaAnterior, columnaAnteior);
		cargarImagenColor();
	}

	public void cargarImagenColor() {
	    this.imagen = new Image[2];
	    this.imagen[BLANCO] = new ImageIcon(getClass().getResource("AlfilB.png")).getImage();
	    this.imagen[NEGRO]  = new ImageIcon(getClass().getResource("AlfilN.png")).getImage();
	}

	public void dibujar(Graphics g) {
	    g.drawImage(this.imagen[getColor()], getColumna() * TAM, getFila() * TAM,TAM, TAM, areaJuego);
	}

	public Image[] getImagen() {
		return imagen;
	}

	public void setImagen(Image[] imagen) {
		this.imagen = imagen;
	}
}
