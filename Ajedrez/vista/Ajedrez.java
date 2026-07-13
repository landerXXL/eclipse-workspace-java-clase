import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JButton;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SpringLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import net.miginfocom.swing.MigLayout;
import java.awt.CardLayout;
import javax.swing.SwingConstants;

public class Ajedrez extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNombreN;
	private JTextField txtNombreB;
	private JPanel panel_1;
	private JButton btnEmpezar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ajedrez frame = new Ajedrez();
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
	public Ajedrez() {
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 620, 523);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(0, 0, 0)));
		contentPane.add(panel, BorderLayout.WEST);
		ImageIcon imagenOriginal = new ImageIcon("./imagenes/start.png");
		Image imagen = imagenOriginal.getImage();
		Image imagenEscalada = imagen.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon imagenFinal = new ImageIcon(imagenEscalada);
		panel.setLayout(new BorderLayout(0, 0));

		txtNombreN = new JTextField();
		txtNombreN.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(txtNombreN, BorderLayout.NORTH);
		txtNombreN.setColumns(10);

		txtNombreB = new JTextField();
		txtNombreB.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(txtNombreB,BorderLayout.SOUTH);
		txtNombreB.setColumns(10);

		panel_1 = new JPanel();
		panel.add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(null);

		btnEmpezar = new JButton("");
		btnEmpezar.setIcon(imagenFinal);
		btnEmpezar.setBounds(0, 166, 115, 66);
		panel_1.add(btnEmpezar);

		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(panel, BorderLayout.WEST);


		AreaJuego areaJuego = new AreaJuego();
		contentPane.add(areaJuego, BorderLayout.CENTER);
	}

}
