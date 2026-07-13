import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;

public class Refranes extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JRadioButton rbRefran1;
	private JRadioButton rbRefran2;
	private JRadioButton rbRefran3;
	private JList<String> lstPalabras;
	private JScrollPane scrollPane;
	private JButton btnCargar;
	private JButton btnSubir;
	private JButton btnBajar;
	private JButton btnEliminar;
	private JButton btnSalir;

	private ButtonGroup grpBotones;
	
	private String strRefran;
	private DefaultListModel<String> modelo;
	private EventosRefranes eventosRefranes;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Refranes frame = new Refranes();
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
	public Refranes() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 733, 633);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		rbRefran1 = new JRadioButton("Refran1");
		rbRefran1.setSelected(true);
		rbRefran1.setBounds(41, 30, 109, 23);
		contentPane.add(rbRefran1);
		
		rbRefran2 = new JRadioButton("Refran2");
		rbRefran2.setBounds(173, 30, 109, 23);
		contentPane.add(rbRefran2);
		
		rbRefran3 = new JRadioButton("Refran3");
		rbRefran3.setBounds(303, 30, 109, 23);
		contentPane.add(rbRefran3);
		
		grpBotones = new ButtonGroup();
		grpBotones.add(rbRefran1);
		grpBotones.add(rbRefran2);
		grpBotones.add(rbRefran3);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(41, 100, 251, 414);
		contentPane.add(scrollPane);
		
		lstPalabras = new JList();
		scrollPane.setViewportView(lstPalabras);
		
		modelo = new DefaultListModel<String>();
		lstPalabras.setModel(modelo);
		
		btnCargar = new JButton("CArgar Refran");
		btnCargar.setBounds(350, 98, 89, 23);
		contentPane.add(btnCargar);
		
		btnSubir = new JButton("Subir");
		btnSubir.setBounds(41, 547, 89, 23);
		contentPane.add(btnSubir);
		
		btnBajar = new JButton("Bajar");
		btnBajar.setBounds(152, 547, 89, 23);
		contentPane.add(btnBajar);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(264, 547, 89, 23);
		contentPane.add(btnEliminar);
		
		btnSalir = new JButton("Salir");
		btnSalir.setBounds(380, 547, 89, 23);
		contentPane.add(btnSalir);
		
		eventosRefranes = new EventosRefranes(this);

	}

	public JRadioButton getRbRefran1() {
		return rbRefran1;
	}

	public void setRbRefran1(JRadioButton rbRefran1) {
		this.rbRefran1 = rbRefran1;
	}

	public JRadioButton getRbRefran2() {
		return rbRefran2;
	}

	public void setRbRefran2(JRadioButton rbRefran2) {
		this.rbRefran2 = rbRefran2;
	}

	public JRadioButton getRbRefran3() {
		return rbRefran3;
	}

	public void setRbRefran3(JRadioButton rbRefran3) {
		this.rbRefran3 = rbRefran3;
	}

	public JList getList() {
		return lstPalabras;
	}

	public void setList(JList list) {
		this.lstPalabras = list;
	}

	public JScrollPane getScrollPane() {
		return scrollPane;
	}

	public void setScrollPane(JScrollPane scrollPane) {
		this.scrollPane = scrollPane;
	}

	public JButton getBtnCargar() {
		return btnCargar;
	}

	public void setBtnCargar(JButton btnCargar) {
		this.btnCargar = btnCargar;
	}

	public JButton getBtnSubir() {
		return btnSubir;
	}

	public void setBtnSubir(JButton btnSubir) {
		this.btnSubir = btnSubir;
	}

	public JButton getBtnBajar() {
		return btnBajar;
	}

	public void setBtnBajar(JButton btnBajar) {
		this.btnBajar = btnBajar;
	}

	public JButton getBtnEliminar() {
		return btnEliminar;
	}

	public void setBtnEliminar(JButton btnEliminar) {
		this.btnEliminar = btnEliminar;
	}

	public JButton getBtnSalir() {
		return btnSalir;
	}

	public void setBtnSalir(JButton btnSalir) {
		this.btnSalir = btnSalir;
	}

	public ButtonGroup getGrpBotones() {
		return grpBotones;
	}

	public void setGrpBotones(ButtonGroup grpBotones) {
		this.grpBotones = grpBotones;
	}

	public JList<String> getLstPalabras() {
		return lstPalabras;
	}

	public void setLstPalabras(JList<String> lstPalabras) {
		this.lstPalabras = lstPalabras;
	}

	public String getStrRefran() {
		return strRefran;
	}

	public void setStrRefran(String strRefran) {
		this.strRefran = strRefran;
	}

	public DefaultListModel<String> getModelo() {
		return modelo;
	}

	public void setModelo(DefaultListModel<String> modelo) {
		this.modelo = modelo;
	}
}
