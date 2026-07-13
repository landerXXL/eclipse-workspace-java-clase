import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class EventosRefranes {

	private Refranes refranes;
	
	public EventosRefranes(Refranes refranes) {
		this.refranes=refranes;
		
		refranes.getBtnCargar().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String fichero;
				Scanner scFichero;
				
				if(refranes.getRbRefran1().isSelected()) {
					fichero="Refran1.txt";
				}else if(refranes.getRbRefran2().isSelected()) {
					fichero="Refran2.txt";
				}else {
					fichero="Refran3.txt";
				}
				
				try {
					scFichero= new Scanner(new File(fichero));
					refranes.getModelo().clear();
					
					refranes.setStrRefran(scFichero.nextLine());
					while(scFichero.hasNext()) {
						refranes.getModelo().addElement(scFichero.nextLine());
					}
					scFichero.close();
				} catch (FileNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		
		refranes.getBtnSubir().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int pos;
				String palabra;
				palabra=refranes.getLstPalabras().getSelectedValue();
				pos=refranes.getLstPalabras().getSelectedIndex();
				if(pos>0) {
					refranes.getModelo().remove(pos);
					refranes.getModelo().add(pos-1, palabra);
					refranes.getLstPalabras().setSelectedIndex(pos-1);
				}
			}
		});
		
		refranes.getBtnEliminar().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				if(refranes.getLstPalabras().getSelectedIndex()!=-1) {
					refranes.getModelo().remove(refranes.getLstPalabras().getSelectedIndex());
				}
			}
		});
	}
}
