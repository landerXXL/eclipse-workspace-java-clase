import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JCheckBox;
import javax.swing.JTextField;

public class EventosExamen2 {
	
	private Examen2 examen2;

	/*public EventosExamen2(Examen2 examen2) {
		this.examen2 = examen2;
		
		examen2.getBtnAnadir().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int pos=examen2.getPos();
				JTextField []arrayjtextdlied;
				JCheckBox []arrayjcheckbox;
				
				arrayjtextdlied=examen2.getArrayJTextField();
				arrayjcheckbox=examen2.getArrayJCheckBox();
				
				String nombre=examen2.getTxtNombre().getText();
				examen2.getModelo().add(pos, nombre);
				arrayjtextdlied[pos].setText(nombre);
				arrayjcheckbox[pos].setEnabled(true);
				examen2.getTxtNombre().setText("");
				
				examen2.setPos(+1);
				
			}
		});
	}*/

	
}
