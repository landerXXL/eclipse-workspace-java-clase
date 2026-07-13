import java.awt.Color;
import java.awt.Graphics;

public class Tablero {
    public static final int TAM = 60;

    private Pieza[][] casillas;  

    public Tablero() {
        casillas = new Pieza[8][8];
        crearObjetos();
    }

    void dibujarTablero(Graphics g) {
        for (int fila = 0; fila < 8; fila++) {
            for (int col = 0; col < 8; col++) {
            	
            	if ((fila + col) % 2 == 0) {
            	    g.setColor(Color.WHITE);
            	} else {
            	    g.setColor(Color.GRAY);
            	}
                g.fillRect(col * TAM, fila * TAM, TAM, TAM);
            }
        }
        
        for (int fila = 0; fila < 8; fila++) {
            for (int col = 0; col < 8; col++) {
                if (casillas[fila][col] != null) {
                    casillas[fila][col].dibujar(g);
                }
            }
        }
    }

    public void crearObjetos() {
        for (int col = 0; col < 8; col++) {
            casillas[1][col] = new Peon(Pieza.NEGRO,  1, col, 0, 0);
            casillas[6][col] = new Peon(Pieza.BLANCO, 6, col, 0, 0);
        }
        casillas[7][0]= new Torre(Pieza.BLANCO, 7,0, 0, 0);
        casillas[7][7]= new Torre(Pieza.BLANCO, 7,7, 0, 0);
        casillas[0][0]= new Torre(Pieza.NEGRO, 0,0, 0, 0);
        casillas[0][7]= new Torre(Pieza.NEGRO, 0,7, 0, 0);
        casillas[7][1]= new Caballo(Pieza.BLANCO, 7,1, 0, 0);
        casillas[7][6]= new Caballo(Pieza.BLANCO, 7,6, 0, 0);
        casillas[0][1]= new Caballo(Pieza.NEGRO, 0,1, 0, 0);
        casillas[0][6]= new Caballo(Pieza.NEGRO, 0,6, 0, 0);
        casillas[7][2]=new Alfil(Pieza.BLANCO, 7, 2, 0, 0);
        casillas[7][5]=new Alfil(Pieza.BLANCO, 7, 5, 0, 0);
        casillas[0][2]=new Alfil(Pieza.NEGRO, 0, 2, 0, 0);
        casillas[0][5]=new Alfil(Pieza.NEGRO, 0, 5, 0, 0);
        casillas[7][3]=new Reina(Pieza.BLANCO, 7, 3, 0, 0);
        casillas[0][3]=new Reina(Pieza.NEGRO, 0, 3, 0, 0);
        casillas[7][4]=new Rey(Pieza.BLANCO, 7, 4, 0, 0);
        casillas[0][4]=new Rey(Pieza.NEGRO, 0, 4, 0, 0);
    }

	public Pieza[][] getCasillas() {
		return casillas;
	}

	public void setCasillas(Pieza[][] casillas) {
		this.casillas = casillas;
	}
}