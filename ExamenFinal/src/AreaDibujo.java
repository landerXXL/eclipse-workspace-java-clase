import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;

public class AreaDibujo extends Canvas{

	//PARA EL DOBLE BUFFFER
	private Graphics pantVirtual;
	private Examen examen;

	
	public AreaDibujo(Examen examen) {
		this.examen=examen;
		this.setBackground(Color.cyan);
		
	}
	

	@Override
	public void paint(Graphics g) {
		// TODO Auto-generated method stub
		super.paint(g);
		int posicion=10;
		//DIBUJA TOOOOOOODOS LOS ELEMENTOS QUE FORMAN PARTE DEL JUEGO
		//dibujarAhorcado(g);
		//imagenesAhorcado();
		for(int i=0;i<examen.getModelo2().size();i++) {
			//modelo2.get(i)
			g.setColor(Color.BLACK);
			g.setFont(new Font("Arial", Font.BOLD, 10));
			g.drawString((String) examen.getModelo2().get(i), 10, posicion);
			System.out.println("dibujpoo");
			posicion+=10;
		}
	}
	


}
