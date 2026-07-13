import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;

public class AreaDibujo extends Canvas{

	private Ahorcado ahorcado;
	private EventosAreaDibujo eventosAreaDibujo;
	private int desplazamiento;
	//PARA EL DOBLE BUFFFER
	private Image imagen;
	private Graphics pantVirtual;
	private Image []arrayImagenes;
	private Fichero fichero;


	
	public AreaDibujo(Ahorcado ahorcado) {
		this.ahorcado=ahorcado;
		this.setBackground(Color.cyan);
		eventosAreaDibujo=new EventosAreaDibujo(this);
		desplazamiento=0;
		cargarImagenes();
	}
	
	private void cargarImagenes() {
		fichero=new Fichero();
		//CARGAMOS LAS IMAGENES DE FICHEROSPNG INDEPENDIENTES
		//arrayImagenes=fichero.leerImagenes();
		//CARGAMOS LAS IMAGENES DE UN SPRITE
		arrayImagenes=fichero.leerSprite();
	}

	@Override
	public void paint(Graphics g) {
		// TODO Auto-generated method stub
		super.paint(g);
		
		//DIBUJA TOOOOOOODOS LOS ELEMENTOS QUE FORMAN PARTE DEL JUEGO
		//dibujarAhorcado(g);
		//imagenesAhorcado();
		dibujarImagenes(g);
	}
	
	private void dibujarImagenes(Graphics g) {
		g.drawImage(arrayImagenes[ahorcado.getNumFallos()], 0, 0, this.getWidth(), this.getHeight(), ahorcado);
		if(ahorcado.getNumFallos()==7) {
			g.setColor(Color.GREEN);
			g.setFont(new Font("Arial", Font.BOLD, 30));
			g.drawString(ahorcado.getTeclado().getPalabra(), 80, 370);
			g.setColor(Color.BLACK);
		}
		
	}

	@Override
	public void update(Graphics g) {
		// TODO Auto-generated method stub
		//super.update(g);
		imagen=createImage(this.getWidth(), this.getHeight());
		pantVirtual=imagen.getGraphics();
		paint(pantVirtual);
		g.drawImage(imagen, 0, 0, null);//EL TAMAÑO DE LA IMAGEN EL EL MISMO QUE EL DEL CANVAS
	}

	private void dibujarAhorcado(Graphics g) {
		//DIBUJAR PATIBULO
		//g.setColor(Color.BLUE);
		g.drawLine(45, 270, 45, 320);
		g.drawLine(45, 270, 95, 270);
		if(ahorcado.getNumFallos()<7) {
			g.drawLine(95, 270, 195, 270);
		}else {
			g.drawLine(95, 270, 95, 320);
			g.drawLine(195, 270, 195, 320);
		}
		g.drawLine(195, 270, 245, 270);
		g.drawLine(245, 320, 245, 50);
		g.drawLine(245, 50, 145, 50);
		//DIBUJAR PARTES DEL CUERPO
		switch (ahorcado.getNumFallos()) {
		case 7://SIMULAR CAIDA
			desplazamiento+=5;
			//DIBUJAR CUERDA
			g.drawLine(145, 50, 145, 50+desplazamiento);
			//ESCRIBIR LA PALABRA CORRECTA
			g.setColor(Color.GREEN);
			g.setFont(new Font("Arial", Font.BOLD, 30));
			g.drawString(ahorcado.getTeclado().getPalabra(), 80, 370);
			g.setColor(Color.BLACK);
			if(desplazamiento>=100) {
				eventosAreaDibujo.getReloj().stop();
			}
		case 6://PIERNA DCHO
			g.drawLine(145, 160+desplazamiento, 185, 210+desplazamiento);
		case 5://PIERNA IZQ
			g.drawLine(145, 160+desplazamiento, 105, 210+desplazamiento);
		case 4://BRAZO DCHO
			g.drawLine(145, 120+desplazamiento, 185, 160+desplazamiento);
		case 3://BRAZO IZQ
			g.drawLine(145, 120+desplazamiento, 105, 160+desplazamiento);
		case 2://CUERPO
			g.drawLine(145, 100+desplazamiento, 145, 160+desplazamiento);
		case 1://CABEZA
			g.drawOval(120, 50+desplazamiento, 50, 50);
		}
		
	}

	public EventosAreaDibujo getEventosAreaDibujo() {
		return eventosAreaDibujo;
	}

	public void setEventosAreaDibujo(EventosAreaDibujo eventosAreaDibujo) {
		this.eventosAreaDibujo = eventosAreaDibujo;
	}

	public int getDesplazamiento() {
		return desplazamiento;
	}

	public void setDesplazamiento(int desplazamiento) {
		this.desplazamiento = desplazamiento;
	}
	


}
