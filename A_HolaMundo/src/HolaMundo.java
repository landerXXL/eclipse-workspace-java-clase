import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;

public class HolaMundo extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtTexto;
	private JTextField txtNum1;
	private JTextField txtNum2;
	private JButton btnSalir;
	private JButton btnSumar;
	private JButton btnMostarTexto;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					HolaMundo frame = new HolaMundo();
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
	public HolaMundo() {
		setTitle("HolaMundo");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 406, 389);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Texto:");
		lblNewLabel.setBounds(66, 42, 46, 14);
		contentPane.add(lblNewLabel);

		txtTexto = new JTextField();
		txtTexto.setBounds(104, 39, 104, 20);
		contentPane.add(txtTexto);
		txtTexto.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Numero 1:");
		lblNewLabel_1.setBounds(66, 83, 58, 14);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Numero 2:");
		lblNewLabel_2.setBounds(66, 122, 58, 14);
		contentPane.add(lblNewLabel_2);

		txtNum1 = new JTextField();
		txtNum1.setBounds(122, 80, 86, 20);
		contentPane.add(txtNum1);
		txtNum1.setColumns(10);

		txtNum2 = new JTextField();
		txtNum2.setBounds(122, 119, 86, 20);
		contentPane.add(txtNum2);
		txtNum2.setColumns(10);

		btnSalir = new JButton("SALIR");
		btnSalir.setBounds(147, 225, 89, 23);
		contentPane.add(btnSalir);

		btnMostarTexto = new JButton("Mostrar");
		btnMostarTexto.setBounds(253, 38, 89, 23);
		contentPane.add(btnMostarTexto);

		btnSumar = new JButton("Sumar");
		btnSumar.setBounds(253, 98, 89, 23);
		contentPane.add(btnSumar);

		registrarEventos();
	}

	public void registrarEventos() {
		btnSalir.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(HolaMundo.this, "¿ESTAS SEGURO QUE QUIERES SALIR?","WARNING", JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
					System.exit(0);
				}
			}
		});
		btnMostarTexto.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {

				txtTexto.setText("HolaMundo");
			}
		});
		
		btnSumar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int num1, num2, result;
				
				try {
					num1=Integer.parseInt(txtNum1.getText());
					num2=Integer.parseInt(txtNum2.getText());
					result=num1+num2;
					txtTexto.setText(String.valueOf(result));
					//otra forma
					//txtTexto.setText(result+"");
				} catch(NumberFormatException ex) {
					//System.out.println("tienes que escribir dos numero");
					JOptionPane.showMessageDialog(HolaMundo.this, "Tienes que introducir dos numeros enteros");
				}
				
				

				
			}
		});
	}
}
