import java.awt.Graphics;
import java.awt.Rectangle;

public class Pieza {

    public static final int TAM = 60;

    public static final int BLANCO = 0;
    public static final int NEGRO = 1;

    private int color;
    private int fila;
    private int columna;
    private boolean estaViva;
    private int filaAnterior;
    private int columnaAnterior;

    public Pieza(int color, int fila, int columna, int filaAnterior, int columnaAnteior) {
        this.color = color;
        this.fila = fila;
        this.columna = columna;
        this.filaAnterior=filaAnterior;
        this.columnaAnterior=columnaAnteior;
        this.estaViva = true;
    }

    public boolean movimientoValido(int filaDestino, int colDestino, Tablero tablero) {
    	
        return false;
    }

    public void dibujar(Graphics g) {
    }

    public Rectangle getRect() {
		Rectangle rect;
		rect=new Rectangle(columna*TAM,fila*TAM, TAM,TAM);
		return rect;
	}


    public int getColor() {
        return color;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isEstaViva() {
        return estaViva;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public void setEstaViva(boolean estaViva) {
        this.estaViva = estaViva;
    }

	public int getFilaAnterior() {
		return filaAnterior;
	}

	public void setFilaAnterior(int filaAnterior) {
		this.filaAnterior = filaAnterior;
	}

	public int getColumnaAnterior() {
		return columnaAnterior;
	}

	public void setColumnaAnterior(int columnaAnterior) {
		this.columnaAnterior = columnaAnterior;
	}

	public void setColor(int color) {
		this.color = color;
	}
}
