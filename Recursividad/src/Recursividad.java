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

public class Recursividad extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNum;
	private JTextField txtFact;
	private JButton btnFact;
	private JTextField txtbase;
	private JTextField txtExponente;
	private JTextField txtPotencia;
	private JButton btnPotencia;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Recursividad frame = new Recursividad();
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
	public Recursividad() {
		setTitle("RECURSIVIDAD");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 528, 452);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("NUMERO:");
		lblNewLabel.setBounds(44, 78, 53, 14);
		contentPane.add(lblNewLabel);

		txtNum = new JTextField();
		txtNum.setBounds(93, 75, 86, 20);
		contentPane.add(txtNum);
		txtNum.setColumns(10);

		JLabel lblFactorial = new JLabel("FACTORIAL:");
		lblFactorial.setBounds(214, 81, 72, 14);
		contentPane.add(lblFactorial);

		txtFact = new JTextField();
		txtFact.setColumns(10);
		txtFact.setBounds(282, 78, 86, 20);
		contentPane.add(txtFact);

		btnFact = new JButton("CALCULAR FACT");
		btnFact.setBounds(389, 77, 113, 23);
		contentPane.add(btnFact);

		JLabel lblNumero = new JLabel("BASE:");
		lblNumero.setBounds(44, 150, 72, 14);
		contentPane.add(lblNumero);
		
		txtbase = new JTextField();
		txtbase.setBounds(104, 147, 86, 20);
		contentPane.add(txtbase);
		txtbase.setColumns(10);
		
		JLabel lblNumero_2 = new JLabel("EXPONENTE:");
		lblNumero_2.setBounds(44, 178, 72, 14);
		contentPane.add(lblNumero_2);
		
		txtExponente = new JTextField();
		txtExponente.setColumns(10);
		txtExponente.setBounds(104, 175, 86, 20);
		contentPane.add(txtExponente);
		
		JLabel lblNumero_1_1 = new JLabel("Potencia:");
		lblNumero_1_1.setBounds(222, 164, 72, 14);
		contentPane.add(lblNumero_1_1);
		
		txtPotencia = new JTextField();
		txtPotencia.setColumns(10);
		txtPotencia.setBounds(282, 161, 86, 20);
		contentPane.add(txtPotencia);
		
		btnPotencia = new JButton("CALCULAR POTENCIA");
		btnPotencia.setBounds(389, 160, 113, 23);
		contentPane.add(btnPotencia);

		registrarEventos();

	}//FIN CONSTRUCOTR

	private void registrarEventos() {
		btnPotencia.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int base, exponente;
				//con try...catch recoger los valores de la base y del exponente
				//comprobar que son numeros
				try {
					base=Integer.parseInt(txtbase.getText());
					exponente=Integer.parseInt(txtExponente.getText());
					
					//si son correctos hacer la llamada a la funcion potencia
					;
					txtPotencia.setText(potencia(base, exponente)+"");

				}catch (NumberFormatException po){
					
				}
			}
		});
		
		btnFact.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				int num;
				double resultado;
				//COGER EL VALOR DEL NUMERO
				try {
					num=Integer.parseInt(txtNum.getText());
					//LLAMAR A LA FUNCION FACTORIAL PARA QUE LO CALCULE Y ME DEVUELVA EL RESULTADO
					resultado=factorial(num);
					if(num < 0) {
						JOptionPane.showMessageDialog(null, "No existe factorial de numeros negativos");
					}else {
						txtFact.setText(Double.toString(resultado));
						//txtFact.setText(resultado+"");
						//txtFact.setText(factorial(num)+"");
					}
					
					
				} catch (NumberFormatException ex) {
					return;
				}

			}
		});
	}//fin de registrar eventos

	public double factorial(int num) {
		double result;
		if(num==0 || num==1) {
			return 1;
		}
		result=num*factorial(num-1);
		return result;
		
	}
	
	public double potencia(int base, int exponente) {
		Double resultado;
		int expInic=exponente;
		if(exponente<0) {
			exponente=-exponente;
		}
		if(exponente==0) {
			return 1;
		}else if(exponente==1){
			return base;
		}else {
			resultado=base*potencia(base, exponente-1);
			if(expInic<0) {
				resultado=1/resultado;
			}
		}
		
		return resultado;
	}
}
