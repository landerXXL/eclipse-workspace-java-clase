
import java.awt.Rectangle;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;


public class EventosAreaJuego {
	private AreaJuego areaJuego;
	private Pieza piezaSeleccionada;
	private int mouseX,mouseY;

	public EventosAreaJuego(AreaJuego areaJuego, Tablero tablero) {
		this.areaJuego=areaJuego;
		piezaSeleccionada=null;

		areaJuego.addMouseListener(new MouseAdapter() {

			public void mouseReleased(MouseEvent e) {
				
			}

			@Override
			public void mousePressed(MouseEvent e) {
				Rectangle mouseRect = new Rectangle(e.getX(), e.getY(), 1, 1);
				Pieza[][] casillas = tablero.getCasillas();

				for (int fila = 0; fila < casillas.length; fila++) {
					for (int columna = 0; columna < casillas[fila].length; columna++) {
						if (casillas[fila][columna] != null && mouseRect.intersects(casillas[fila][columna].getRect())) {
							piezaSeleccionada = casillas[fila][columna];
							mouseX = e.getX() - piezaSeleccionada.getColumna();
							mouseY = e.getY() - piezaSeleccionada.getFila();
							piezaSeleccionada.setColumnaAnterior(piezaSeleccionada.getColumna());
							piezaSeleccionada.setFilaAnterior(piezaSeleccionada.getFilaAnterior());
							break;
						}
					}
				}
			}
			

		});
		areaJuego.addMouseMotionListener(new MouseMotionListener() {

			@Override
			public void mouseMoved(MouseEvent e) {


			}

			@Override
			public void mouseDragged(MouseEvent e) {
				if(piezaSeleccionada!=null) {
					piezaSeleccionada.setColumna(e.getX()/Pieza.TAM);
					piezaSeleccionada.setFila(e.getY()/Pieza.TAM);
					areaJuego.repaint();

				}
			}
		});
		areaJuego.repaint();
	}
}
