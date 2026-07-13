import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;

public class MiJuegoCaballo extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private AreaJuego areaJuego;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MiJuegoCaballo frame = new MiJuegoCaballo();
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
	public MiJuegoCaballo() {
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1400, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		areaJuego=new AreaJuego();
		contentPane.add(areaJuego, BorderLayout.CENTER);
		areaJuego.setFocusable(true);
		areaJuego.requestFocus();
	}

}
