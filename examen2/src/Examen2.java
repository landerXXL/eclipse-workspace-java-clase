import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JTextArea;

public class Examen2 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JList<String> lstNombres;
	private JTextField txtNombre;
	private JTextField txtNombre1;
	private JButton btnAnadir;
	private JTextField txtNombre2;
	private JTextField txtNombre3;
	private JTextField txtNombre4;
	private JTextField txtNombre5;
	private JTextField txtNombre6;
	private JTextField txtNombre7;
	private JTextField txtNombre8;
	private JCheckBox chGuardar1;
	private JCheckBox chGuardar8;
	private JCheckBox chGuardar7;
	private JCheckBox chGuardar6;
	private JCheckBox chGuardar5;
	private JCheckBox chGuardar4;
	private JCheckBox chGuardar3;
	private JCheckBox chGuardar2;
	private JCheckBox chTodos;
	private JButton btnGuardarFichero;
	private JButton btnSalir;
	private JTextField []arrayJTextField;
	private JCheckBox []arrayJCheckBox;
	private DefaultListModel<String> modelo;
	private EventosExamen2 eventosExamen2;
	private int pos=0;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Examen2 frame = new Examen2();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Examen2() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1021, 625);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(27, 24, 222, 436);
		contentPane.add(scrollPane);

		lstNombres = new JList<String>();
		scrollPane.setViewportView(lstNombres);

		modelo = new DefaultListModel<String>();
		lstNombres.setModel(modelo);

		JLabel lblNewLabel = new JLabel("Nombre");
		lblNewLabel.setBounds(27, 471, 46, 14);
		contentPane.add(lblNewLabel);

		txtNombre = new JTextField();
		txtNombre.setBounds(27, 499, 222, 20);
		contentPane.add(txtNombre);
		txtNombre.setColumns(10);

		btnAnadir = new JButton("anadir");
		btnAnadir.setBounds(87, 530, 89, 23);
		contentPane.add(btnAnadir);

		txtNombre1 = new JTextField();
		txtNombre1.setEnabled(false);
		txtNombre1.setBounds(276, 23, 86, 20);
		contentPane.add(txtNombre1);
		txtNombre1.setColumns(10);

		txtNombre2 = new JTextField();
		txtNombre2.setEnabled(false);
		txtNombre2.setColumns(10);
		txtNombre2.setBounds(276, 70, 86, 20);
		contentPane.add(txtNombre2);

		txtNombre3 = new JTextField();
		txtNombre3.setEnabled(false);
		txtNombre3.setColumns(10);
		txtNombre3.setBounds(276, 114, 86, 20);
		contentPane.add(txtNombre3);

		txtNombre4 = new JTextField();
		txtNombre4.setEnabled(false);
		txtNombre4.setColumns(10);
		txtNombre4.setBounds(276, 160, 86, 20);
		contentPane.add(txtNombre4);

		txtNombre5 = new JTextField();
		txtNombre5.setEnabled(false);
		txtNombre5.setColumns(10);
		txtNombre5.setBounds(276, 207, 86, 20);
		contentPane.add(txtNombre5);

		txtNombre6 = new JTextField();
		txtNombre6.setEnabled(false);
		txtNombre6.setColumns(10);
		txtNombre6.setBounds(276, 243, 86, 20);
		contentPane.add(txtNombre6);

		txtNombre7 = new JTextField();
		txtNombre7.setEnabled(false);
		txtNombre7.setColumns(10);
		txtNombre7.setBounds(276, 287, 86, 20);
		contentPane.add(txtNombre7);

		JLabel lblNewLabel_1 = new JLabel("guardar");
		lblNewLabel_1.setBounds(388, 0, 46, 14);
		contentPane.add(lblNewLabel_1);

		chGuardar1 = new JCheckBox("");
		chGuardar1.setEnabled(false);
		chGuardar1.setBounds(398, 22, 21, 23);
		contentPane.add(chGuardar1);

		txtNombre8 = new JTextField();
		txtNombre8.setEnabled(false);
		txtNombre8.setColumns(10);
		txtNombre8.setBounds(276, 325, 86, 20);
		contentPane.add(txtNombre8);

		chGuardar2 = new JCheckBox("");
		chGuardar2.setEnabled(false);
		chGuardar2.setBounds(398, 69, 21, 23);
		contentPane.add(chGuardar2);

		chGuardar3 = new JCheckBox("");
		chGuardar3.setEnabled(false);
		chGuardar3.setBounds(398, 113, 21, 23);
		contentPane.add(chGuardar3);

		chGuardar4 = new JCheckBox("");
		chGuardar4.setEnabled(false);
		chGuardar4.setBounds(398, 159, 21, 23);
		contentPane.add(chGuardar4);

		chGuardar5 = new JCheckBox("");
		chGuardar5.setEnabled(false);
		chGuardar5.setBounds(398, 206, 21, 23);
		contentPane.add(chGuardar5);

		chGuardar6 = new JCheckBox("");
		chGuardar6.setEnabled(false);
		chGuardar6.setBounds(398, 242, 21, 23);
		contentPane.add(chGuardar6);

		chGuardar7 = new JCheckBox("");
		chGuardar7.setEnabled(false);
		chGuardar7.setBounds(398, 286, 21, 23);
		contentPane.add(chGuardar7);

		chGuardar8 = new JCheckBox("");
		chGuardar8.setEnabled(false);
		chGuardar8.setBounds(398, 324, 21, 23);
		contentPane.add(chGuardar8);

		chTodos = new JCheckBox("Todos");
		chTodos.setBounds(398, 378, 89, 23);
		contentPane.add(chTodos);

		JLabel lblNewLabel_2 = new JLabel("texto");
		lblNewLabel_2.setBounds(492, 0, 46, 14);
		contentPane.add(lblNewLabel_2);

		JTextArea textArea = new JTextArea();
		textArea.setBounds(492, 21, 503, 301);
		contentPane.add(textArea);

		btnGuardarFichero = new JButton("Guardar Fichero");
		btnGuardarFichero.setBounds(697, 333, 135, 23);
		contentPane.add(btnGuardarFichero);

		btnSalir = new JButton("salir");
		btnSalir.setBounds(753, 498, 89, 23);
		contentPane.add(btnSalir);

		arrayJTextField=new JTextField[8];
		arrayJCheckBox=new JCheckBox[8];

		llenarArray(arrayJTextField, arrayJCheckBox);

		//eventosExamen2 = new EventosExamen2(this);
		registrarEventos();
	}

	private void registrarEventos() {
		btnAnadir.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				if(pos>7) {
					JOptionPane.showMessageDialog(rootPane, e);

				}

				String nombre=getTxtNombre().getText();
				modelo.add(pos, nombre);
				if(pos>7) {
					JOptionPane.showMessageDialog(rootPane, e);
					return;
				}
				arrayJTextField[pos].setText(nombre);
				arrayJCheckBox[pos].setEnabled(true);
				txtNombre.setText("");
				txtNombre.requestFocus();

				pos++;

			}
		});

		lstNombres.addListSelectionListener(new ListSelectionListener() {

			@Override
			public void valueChanged(ListSelectionEvent e) {
				for(int i=0;i<arrayJTextField.length;i++) {
					arrayJTextField[i].setBackground(null);
				}
				int seleccionado=lstNombres.getSelectedIndex();
				arrayJTextField[seleccionado].setBackground(Color.CYAN);

			}
		});


		chTodos.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				
				
				
				
				for(int i=0; i<pos;i++) {
					arrayJCheckBox[i].setSelected(true);
				}
			}
		});
		lstNombres.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getClickCount()==2) {
					if(lstNombres.getSelectedIndex()!=-1) {
						
						estadoch(true);
						//activar();
					}
				}


			}
		});
	}
	public void estadoch(boolean estado) {
		int seleccionado=lstNombres.getSelectedIndex();
		arrayJCheckBox[seleccionado].setSelected(estado);
		/*for(int i=0;i<pos;i++) {
			arrayJCheckBox[i].setEnabled(estado);
		}*/
	}
	/*
	public void activar() {

		int seleccionado=lstNombres.getSelectedIndex();
		if(!arrayJCheckBox[seleccionado].isSelected()) {
			arrayJCheckBox[seleccionado].setSelected(true);
		}
	}
	public void desactivar() {
		int seleccionado=lstNombres.getSelectedIndex();
		if(arrayJCheckBox[seleccionado].isSelected()) {
			arrayJCheckBox[seleccionado].setSelected(false);
		}
	}
*/
	private void llenarArray(JTextField []arrayJTextField, JCheckBox[] arrayJCheckBox2) {
		arrayJTextField[0]=txtNombre1;
		arrayJTextField[1]=txtNombre2;
		arrayJTextField[2]=txtNombre3;
		arrayJTextField[3]=txtNombre4;
		arrayJTextField[4]=txtNombre5;
		arrayJTextField[5]=txtNombre6;
		arrayJTextField[6]=txtNombre7;
		arrayJTextField[7]=txtNombre8;

		arrayJCheckBox2[0]=chGuardar1;
		arrayJCheckBox2[1]=chGuardar2;
		arrayJCheckBox2[2]=chGuardar3;
		arrayJCheckBox2[3]=chGuardar4;
		arrayJCheckBox2[4]=chGuardar5;
		arrayJCheckBox2[5]=chGuardar6;
		arrayJCheckBox2[6]=chGuardar7;
		arrayJCheckBox2[7]=chGuardar8;



	}




	public JPanel getContentPane() {
		return contentPane;
	}





	public JTextField getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(JTextField txtNombre) {
		this.txtNombre = txtNombre;
	}

	public JTextField getTxtNombre1() {
		return txtNombre1;
	}

	public void setTxtNombre1(JTextField txtNombre1) {
		this.txtNombre1 = txtNombre1;
	}

	public JButton getBtnAnadir() {
		return btnAnadir;
	}

	public void setBtnAnadir(JButton btnAnadir) {
		this.btnAnadir = btnAnadir;
	}

	public JTextField getTxtNombre2() {
		return txtNombre2;
	}

	public void setTxtNombre2(JTextField txtNombre2) {
		this.txtNombre2 = txtNombre2;
	}

	public JTextField getTxtNombre3() {
		return txtNombre3;
	}

	public void setTxtNombre3(JTextField txtNombre3) {
		this.txtNombre3 = txtNombre3;
	}

	public JTextField getTxtNombre4() {
		return txtNombre4;
	}

	public void setTxtNombre4(JTextField txtNombre4) {
		this.txtNombre4 = txtNombre4;
	}

	public JTextField getTxtNombre5() {
		return txtNombre5;
	}

	public void setTxtNombre5(JTextField txtNombre5) {
		this.txtNombre5 = txtNombre5;
	}

	public JTextField getTxtNombre6() {
		return txtNombre6;
	}

	public void setTxtNombre6(JTextField txtNombre6) {
		this.txtNombre6 = txtNombre6;
	}

	public JTextField getTxtNombre7() {
		return txtNombre7;
	}

	public void setTxtNombre7(JTextField txtNombre7) {
		this.txtNombre7 = txtNombre7;
	}

	public JTextField getTxtNombre8() {
		return txtNombre8;
	}

	public void setTxtNombre8(JTextField txtNombre8) {
		this.txtNombre8 = txtNombre8;
	}

	public JCheckBox getChGuardar1() {
		return chGuardar1;
	}

	public void setChGuardar1(JCheckBox chGuardar1) {
		this.chGuardar1 = chGuardar1;
	}

	public JCheckBox getChGuardar8() {
		return chGuardar8;
	}

	public void setChGuardar8(JCheckBox chGuardar8) {
		this.chGuardar8 = chGuardar8;
	}

	public JCheckBox getChGuardar7() {
		return chGuardar7;
	}

	public void setChGuardar7(JCheckBox chGuardar7) {
		this.chGuardar7 = chGuardar7;
	}

	public JCheckBox getChGuardar6() {
		return chGuardar6;
	}

	public void setChGuardar6(JCheckBox chGuardar6) {
		this.chGuardar6 = chGuardar6;
	}

	public JCheckBox getChGuardar5() {
		return chGuardar5;
	}

	public void setChGuardar5(JCheckBox chGuardar5) {
		this.chGuardar5 = chGuardar5;
	}

	public JCheckBox getChGuardar4() {
		return chGuardar4;
	}

	public void setChGuardar4(JCheckBox chGuardar4) {
		this.chGuardar4 = chGuardar4;
	}

	public JCheckBox getChGuardar3() {
		return chGuardar3;
	}

	public void setChGuardar3(JCheckBox chGuardar3) {
		this.chGuardar3 = chGuardar3;
	}

	public JCheckBox getChGuardar2() {
		return chGuardar2;
	}

	public void setChGuardar2(JCheckBox chGuardar2) {
		this.chGuardar2 = chGuardar2;
	}

	public JCheckBox getChTodos() {
		return chTodos;
	}

	public void setChTodos(JCheckBox chTodos) {
		this.chTodos = chTodos;
	}

	public JButton getBtnGuardarFichero() {
		return btnGuardarFichero;
	}

	public void setBtnGuardarFichero(JButton btnGuardarFichero) {
		this.btnGuardarFichero = btnGuardarFichero;
	}

	public JButton getBtnSalir() {
		return btnSalir;
	}

	public void setBtnSalir(JButton btnSalir) {
		this.btnSalir = btnSalir;
	}

	public JTextField[] getArrayJTextField() {
		return arrayJTextField;
	}

	public void setArrayJTextField(JTextField[] arrayJTextField) {
		this.arrayJTextField = arrayJTextField;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public JCheckBox[] getArrayJCheckBox() {
		return arrayJCheckBox;
	}

	public void setArrayJCheckBox(JCheckBox[] arrayJCheckBox) {
		this.arrayJCheckBox = arrayJCheckBox;
	}

	public DefaultListModel<String> getModelo() {
		return modelo;
	}

	public void setModelo(DefaultListModel<String> modelo) {
		this.modelo = modelo;
	}

	public void setLstNombres(JList<String> lstNombres) {
		this.lstNombres = lstNombres;
	}

	public JList<String> getLstNombres() {
		return lstNombres;
	}

	public int getPos() {
		return pos;
	}

	public void setPos(int pos) {
		this.pos = pos;
	}
}
