import java.awt.Color;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.Timer;

public class EventosAreaJuego {

	private AreaJuego areaJuego;
	private Timer reloj;
	private Circulo circuloSeleccionado;
	private int despX,despY;
	private Cuadrado cuadradoSeleccionado;
	
	public EventosAreaJuego(AreaJuego areaJuego){
		this.areaJuego=areaJuego;
		circuloSeleccionado=null;
		cuadradoSeleccionado=null;
		
		reloj=new Timer(40, new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				//MOVER TOOODOS LOS OBJETOS QUE FORMAN PARTE DEL JUEGO
				areaJuego.getCuadrado().mover();
				areaJuego.getCirculo().mover();
				//SI EL CUADRADO COLISIONA CON EL CIRCULO
				if(areaJuego.getCuadrado().getRect().intersects(areaJuego.getCirculo().getRect())) {
					reloj.stop();
				}
				areaJuego.repaint();
			}
		});
		
		reloj.start();
		
		areaJuego.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseReleased(MouseEvent e) {
				if(circuloSeleccionado!=null) {
					//SI NO HAY CUADRADO SELECCIONADO: DEVOLVEMOS EL CIRCULO A SU POSICION INICIAL
					if(cuadradoSeleccionado==null) {
						circuloSeleccionado.setPosX(circuloSeleccionado.getPosXinic());
						circuloSeleccionado.setPosY(circuloSeleccionado.getPosYinic());
					}else {
						cuadradoSeleccionado.setColor(Color.CYAN);
						circuloSeleccionado.setPosX(cuadradoSeleccionado.getPosX());
						circuloSeleccionado.setPosY(cuadradoSeleccionado.getPosY()+Cuadrado.TAM*2/3);
						circuloSeleccionado.setPareja(cuadradoSeleccionado);
						cuadradoSeleccionado.setEmparejado(true);
					}
					//SI HAY CUADRADO SELECCIONADO
						//EMPAREJARLO
							//ACTUALIZAR COLORES (EL DEL CUADRADO)
							//ACTUALIZAR POSICION DEL CIRCULO (ENSAMBLADO CON EL CUADRADO)
							//PONER LA PAREJA AL CIRCULO
					
					//PONER CIRCULO SELECCIONADO A NULL Y CUADRADADO SELECCIONADO A NULL
					circuloSeleccionado=null;
					cuadradoSeleccionado=null;
					
					if(todosEmparejados()) {
						//ACTIVAR BOTON EMPEZAR DEL JFRAME
						areaJuego.getJuegoLetras().getBtnEmpezar().setText("Comprobar");
						areaJuego.getJuegoLetras().getBtnEmpezar().setEnabled(true);
					}
					
					areaJuego.repaint();
				}
			}
			
			@Override
			public void mousePressed(MouseEvent e) {
				int mouseX,mouseY;
				
				Rectangle mouseRect;
				mouseRect=new Rectangle(e.getX(), e.getY(), 1, 1);
				//COMPROBAR SI HEMOS COGIDO UN CIRCULO Y ASIGNARLO
				for (Circulo circulo : areaJuego.getArrayCirculos()) {
					if(mouseRect.intersects(circulo.getRect()) && circulo.getPareja()==null) {
						circuloSeleccionado=circulo;
						despX=e.getX()-circuloSeleccionado.getPosX();
						despY=e.getY()-circuloSeleccionado.getPosY();
						break;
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
				Rectangle cirRect;
				if(circuloSeleccionado!=null) {
					circuloSeleccionado.setPosX(e.getX()-despX);
					circuloSeleccionado.setPosY(e.getY()-despY);
					cirRect=circuloSeleccionado.getRect();
					for(Cuadrado cuad : areaJuego.getArrayCuadrados()) {
						if(cirRect.intersects(cuad.getRect()) && !cuad.isEmparejado()) {
							cuad.setColor(Color.YELLOW);
							cuadradoSeleccionado=cuad;
							break;
						}else {
							cuad.setColor(Color.CYAN);
							cuadradoSeleccionado=null;
						}
					}
				}
				areaJuego.repaint();

				
			}
		});
		
	}

	protected boolean todosEmparejados() {
		for (Cuadrado cuad : areaJuego.getArrayCuadrados()) {
			if(!cuad.isEmparejado()) {
				return false;
			}
		}
		return true;
	}

	public AreaJuego getAreaJuego() {
		return areaJuego;
	}

	public void setAreaJuego(AreaJuego areaJuego) {
		this.areaJuego = areaJuego;
	}

	public Timer getReloj() {
		return reloj;
	}

	public void setReloj(Timer reloj) {
		this.reloj = reloj;
	}
}
