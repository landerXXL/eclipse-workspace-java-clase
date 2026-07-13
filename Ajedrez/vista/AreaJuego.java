import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

public class AreaJuego extends JPanel {

	Tablero tablero;
	private EventosAreaJuego eventosAreaJuego;
	
	
	public AreaJuego() {
		tablero = new Tablero();
		setFocusable(true);
		setBackground(Color.WHITE);
		eventosAreaJuego=new EventosAreaJuego(this,tablero);
	}

	@Override
	public void paint(Graphics g) {
		super.paint(g);
		tablero.dibujarTablero(g);
		
	}

	
}