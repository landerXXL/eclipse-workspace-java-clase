import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.BoxLayout;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import java.awt.GridLayout;
import javax.swing.JRadioButton;

public class MiTuning extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JComboBox comboBox_1;
	private JComboBox comboBox;
	private JRadioButton rdbtnNewRadioButton;
	private JRadioButton rdbtnNewRadioButton_1;
	private JRadioButton rdbtnNewRadioButton_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MiTuning frame = new MiTuning();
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
	public MiTuning() {
		setTitle("MiTuning");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 628);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelSur = new JPanel();
		contentPane.add(panelSur, BorderLayout.SOUTH);
		
		JButton btnEnviar = new JButton("ENVIAR");
		panelSur.add(btnEnviar);
		
		JButton btnCancelar = new JButton("CANCELAR");
		panelSur.add(btnCancelar);
		
		JLabel lblTitulo = new JLabel("TALLER DE TUNING");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(lblTitulo, BorderLayout.NORTH);
		
		JPanel panelCentral = new JPanel();
		contentPane.add(panelCentral, BorderLayout.CENTER);
		panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
		
		JPanel panelContenido = new JPanel();
		panelCentral.add(panelContenido);
		panelContenido.setLayout(new GridLayout(6, 2, 0, 0));
		
		JLabel lblNewLabel = new JLabel("NOMBRE:");
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		panelContenido.add(lblNewLabel);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		panelContenido.add(textField_2);
		
		JLabel lblNewLabel_3 = new JLabel("APELLIDOS:");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		panelContenido.add(lblNewLabel_3);
		
		textField = new JTextField();
		textField.setColumns(10);
		panelContenido.add(textField);
		
		JLabel lblNewLabel_5 = new JLabel("DIRECCION:");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.RIGHT);
		panelContenido.add(lblNewLabel_5);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		panelContenido.add(textField_1);
		
		JLabel lblNewLabel_2 = new JLabel("PROVINCIA:");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		panelContenido.add(lblNewLabel_2);
		
		comboBox_1 = new JComboBox();
		panelContenido.add(comboBox_1);
		
		JLabel lblNewLabel_1 = new JLabel("EDAD:");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		panelContenido.add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		panelContenido.add(comboBox);
		
		JLabel lblNewLabel_4 = new JLabel("SEXO:");
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.RIGHT);
		panelContenido.add(lblNewLabel_4);
		
		JPanel panelSexo = new JPanel();
		panelContenido.add(panelSexo);
		panelSexo.setLayout(new GridLayout(1, 3, 0, 0));
		
		rdbtnNewRadioButton = new JRadioButton("HOMBRE");
		panelSexo.add(rdbtnNewRadioButton);
		
		rdbtnNewRadioButton_1 = new JRadioButton("MUJER");
		panelSexo.add(rdbtnNewRadioButton_1);
		
		rdbtnNewRadioButton_2 = new JRadioButton("NO QUIERO DECIRLO");
		panelSexo.add(rdbtnNewRadioButton_2);
		
		JPanel panelPreferencias = new JPanel();
		panelCentral.add(panelPreferencias);
		panelPreferencias.setLayout(new GridLayout(5, 2, 0, 0));
		
		JLabel lblNewLabel_6 = new JLabel("PREFERENCIAS:");
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.RIGHT);
		panelPreferencias.add(lblNewLabel_6);
		
		JLabel label = new JLabel("");
		panelPreferencias.add(label);
		
		JCheckBox chckbxNewCheckBox_2 = new JCheckBox("PUESTA A PUNTO");
		panelPreferencias.add(chckbxNewCheckBox_2);
		
		JCheckBox chckbxNewCheckBox_3 = new JCheckBox("COMPETICION");
		panelPreferencias.add(chckbxNewCheckBox_3);
		
		JCheckBox chckbxNewCheckBox_4 = new JCheckBox("EQUIPAMIENTO");
		panelPreferencias.add(chckbxNewCheckBox_4);
		
		JCheckBox chckbxNewCheckBox_5 = new JCheckBox("REPARACIONES");
		panelPreferencias.add(chckbxNewCheckBox_5);
		
		JCheckBox chckbxNewCheckBox_7 = new JCheckBox("VEHICULOS OCASION");
		panelPreferencias.add(chckbxNewCheckBox_7);
		
		JCheckBox chckbxNewCheckBox_1 = new JCheckBox("RECAMBIOS");
		panelPreferencias.add(chckbxNewCheckBox_1);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("TUNNING");
		panelPreferencias.add(chckbxNewCheckBox);
		
		JCheckBox chckbxNewCheckBox_6 = new JCheckBox("MANTENIMIENTO");
		panelPreferencias.add(chckbxNewCheckBox_6);
		
		JPanel panelComentarios = new JPanel();
		panelCentral.add(panelComentarios);
		panelComentarios.setLayout(new GridLayout(0, 2, 0, 0));
		
		JLabel lblNewLabel_8 = new JLabel("COMENTARIOS:");
		lblNewLabel_8.setHorizontalAlignment(SwingConstants.RIGHT);
		panelComentarios.add(lblNewLabel_8);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		panelComentarios.add(textField_3);
		
		JLabel lblNewLabel_9 = new JLabel("");
		panelComentarios.add(lblNewLabel_9);
		
		JLabel lblNewLabel_11 = new JLabel("");
		panelComentarios.add(lblNewLabel_11);
		
		JLabel lblNewLabel_10 = new JLabel("PEDIDOS:");
		lblNewLabel_10.setHorizontalAlignment(SwingConstants.RIGHT);
		panelComentarios.add(lblNewLabel_10);
		
		textField_4 = new JTextField();
		textField_4.setColumns(10);
		panelComentarios.add(textField_4);

	}

}
