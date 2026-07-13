import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;

import javax.swing.ButtonGroup;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JButton;
import javax.swing.border.LineBorder;
import java.awt.Color;

public class JuegoLetras extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JRadioButton rbFacil;
	private JRadioButton rbMedio;
	private JRadioButton rbDificil;
	private JButton btnEmpezar;
	private JButton btnSalir;
	private ButtonGroup grpNivel;
	private AreaJuego areaJuego;
	private EventosJuegoLetras eventosJuegoLetras;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JuegoLetras frame = new JuegoLetras();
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
	public JuegoLetras() {
		setTitle("JuegoLetrasALMI");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(0, 0, 0)));
		contentPane.add(panel, BorderLayout.WEST);
		
		JLabel lblNewLabel = new JLabel("Elige Nivel:");
		
		rbFacil = new JRadioButton("Fácil");
		rbFacil.setSelected(true);
		
		rbMedio = new JRadioButton("Medio");
		
		rbDificil = new JRadioButton("Dificil");
		
		grpNivel=new ButtonGroup();
		grpNivel.add(rbFacil);
		grpNivel.add(rbDificil);
		grpNivel.add(rbMedio);
		
		btnSalir = new JButton("Salir");
		
		btnEmpezar = new JButton("Empezar");
		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_panel.createSequentialGroup()
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel.createSequentialGroup()
							.addContainerGap()
							.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
								.addComponent(rbDificil)
								.addComponent(lblNewLabel)
								.addComponent(rbFacil)
								.addComponent(rbMedio)))
						.addGroup(Alignment.TRAILING, gl_panel.createSequentialGroup()
							.addGap(19)
							.addGroup(gl_panel.createParallelGroup(Alignment.TRAILING)
								.addComponent(btnSalir, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 73, Short.MAX_VALUE)
								.addComponent(btnEmpezar, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
							.addGap(12)))
					.addGap(0))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblNewLabel)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addComponent(rbFacil)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(rbMedio)
					.addGap(3)
					.addComponent(rbDificil)
					.addPreferredGap(ComponentPlacement.RELATED, 259, Short.MAX_VALUE)
					.addComponent(btnEmpezar)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(btnSalir)
					.addContainerGap())
		);
		panel.setLayout(gl_panel);

		areaJuego=new AreaJuego(this);
		contentPane.add(areaJuego, BorderLayout.CENTER);
		//PASAMOS AL CUADRADO Y AL CIRCULO EL OBJETO areaAjuego para que puedan conocer su Tamaño
		areaJuego.getCuadrado().setAreaJuego(areaJuego);
		areaJuego.getCirculo().setAreaJuego(areaJuego);
		eventosJuegoLetras=new EventosJuegoLetras(this);
		
	}

	public JRadioButton getRbFacil() {
		return rbFacil;
	}

	public void setRbFacil(JRadioButton rbFacil) {
		this.rbFacil = rbFacil;
	}

	public JRadioButton getRbMedio() {
		return rbMedio;
	}

	public void setRbMedio(JRadioButton rbMedio) {
		this.rbMedio = rbMedio;
	}

	public JRadioButton getRbDificil() {
		return rbDificil;
	}

	public void setRbDificil(JRadioButton rbDificil) {
		this.rbDificil = rbDificil;
	}

	public JButton getBtnEmpezar() {
		return btnEmpezar;
	}

	public void setBtnEmpezar(JButton btnEmpezar) {
		this.btnEmpezar = btnEmpezar;
	}

	public JButton getBtnSalir() {
		return btnSalir;
	}

	public void setBtnSalir(JButton btnSalir) {
		this.btnSalir = btnSalir;
	}

	public ButtonGroup getGrpNivel() {
		return grpNivel;
	}

	public void setGrpNivel(ButtonGroup grpNivel) {
		this.grpNivel = grpNivel;
	}

	public AreaJuego getAreaJuego() {
		return areaJuego;
	}

	public void setAreaJuego(AreaJuego areaJuego) {
		this.areaJuego = areaJuego;
	}
}
