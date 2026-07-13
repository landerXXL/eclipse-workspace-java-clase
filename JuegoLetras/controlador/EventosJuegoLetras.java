import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventosJuegoLetras {

	private JuegoLetras juegoLetras;
	
	public EventosJuegoLetras(JuegoLetras juegoLetras) {
		this.juegoLetras=juegoLetras;
		
		juegoLetras.getBtnEmpezar().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				if(juegoLetras.getBtnEmpezar().getText().equalsIgnoreCase("Empezar")) {
					//DESACTIVAR BOTON EMPEZAR
					juegoLetras.getBtnEmpezar().setEnabled(false);
					//DESACTIVAR RADIOBUTTONS DE NIVEL
					juegoLetras.getRbFacil().setEnabled(false);
					juegoLetras.getRbMedio().setEnabled(false);
					juegoLetras.getRbDificil().setEnabled(false);
					//CREAR LOS ARRAYS DE CIRCULOS Y CUADRADOS EN AREADIBUJO
					juegoLetras.getAreaJuego().crearObjetos();
					//PARA EL RELOJ
					juegoLetras.getAreaJuego().getEventosAreaJuego().getReloj().stop();
					//CAMBIAR EL ESTADO JUEGO
					juegoLetras.getAreaJuego().setEstadoJuego(AreaJuego.JUEGO);
				}else {
					juegoLetras.getAreaJuego().comprobar();
					juegoLetras.getBtnEmpezar().setText("Empezar");
					juegoLetras.getRbFacil().setEnabled(true);
					juegoLetras.getRbMedio().setEnabled(true);
					juegoLetras.getRbDificil().setEnabled(true);

				}
				
				//REPAINT
				juegoLetras.getAreaJuego().repaint();
			}
		});
		
	}
}
