import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder; 
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.JTextArea;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JOptionPane;

public class EnviarMail extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtPara;
	private JTextField txtCC;
	private JTextField txtAsunto;
	private JTextArea txtMensaje;
	private JButton btnEnviar;
	private JList<String> lstMails;
	private JButton btnVolver;
	private JButton btnResize;
	private GestionCorreo gestionCorreo;
	private DefaultListModel<String> modeloMails;
	private Timer reloj;

	/**
	 * Create the frame.
	 */
	public EnviarMail(GestionCorreo gestionCorreo) {
		setResizable(false);
		this.gestionCorreo=gestionCorreo;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 789, 464);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Para:");
		lblNewLabel.setBounds(10, 33, 46, 14);
		contentPane.add(lblNewLabel);

		txtPara = new JTextField();
		txtPara.setEditable(false);
		txtPara.setBounds(66, 30, 454, 20);
		contentPane.add(txtPara);
		txtPara.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("CC:");
		lblNewLabel_1.setBounds(10, 76, 46, 14);
		contentPane.add(lblNewLabel_1);

		txtCC = new JTextField();
		txtCC.setBounds(66, 73, 454, 20);
		contentPane.add(txtCC);
		txtCC.setColumns(10);

		JLabel lblNewLabel_2 = new JLabel("Asunto:");
		lblNewLabel_2.setBounds(10, 116, 46, 14);
		contentPane.add(lblNewLabel_2);

		txtAsunto = new JTextField();
		txtAsunto.setBounds(66, 113, 454, 20);
		contentPane.add(txtAsunto);
		txtAsunto.setColumns(10);

		JLabel lblNewLabel_3 = new JLabel("Mensaje:");
		lblNewLabel_3.setBounds(10, 162, 46, 14);
		contentPane.add(lblNewLabel_3);

		txtMensaje = new JTextArea();
		txtMensaje.setLineWrap(true);
		txtMensaje.setBounds(66, 162, 454, 220);
		contentPane.add(txtMensaje);

		btnEnviar = new JButton("Enviar");
		btnEnviar.setBounds(530, 184, 89, 23);
		contentPane.add(btnEnviar);

		btnVolver = new JButton("Volver");
		btnVolver.setBounds(530, 236, 89, 23);
		contentPane.add(btnVolver);

		btnResize = new JButton("<");
		btnResize.setBounds(530, 30, 89, 64);
		contentPane.add(btnResize);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(629, 33, 131, 349);
		contentPane.add(scrollPane);

		lstMails = new JList<String>();
		scrollPane.setViewportView(lstMails);
		modeloMails=new DefaultListModel<String>();
		lstMails.setModel(modeloMails);
		registrarEventos();

	}

	public void recibirDatos() {
		if(gestionCorreo.getLstCorreo().getSelectedIndex()!=-1) {
			txtPara.setText(gestionCorreo.getLstCorreo().getSelectedValue());
		}
		for(int i=0;i<gestionCorreo.getLstCorreo().getModel().getSize();i++) {
			if(i!=gestionCorreo.getLstCorreo().getSelectedIndex()) {
				modeloMails.addElement(gestionCorreo.getLstCorreo().getModel().getElementAt(i));
			}
		}
	}

	private void registrarEventos() {
		btnEnviar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int idMail;
				if((idMail=gestionCorreo.getBd().guardarMail(txtAsunto.getText(),txtMensaje.getText()))==0) {
					JOptionPane.showMessageDialog(null, "no se ha podido guardar el mensaje");
					return;
				}
				
				if(gestionCorreo.getBd().guardarEnvios(idMail, txtPara.getText())==0) {
					JOptionPane.showMessageDialog(null, "no se han podido guardar todos los envios");
					return;
				}
				
			}
		});
		lstMails.addMouseListener(new MouseAdapter() {
		
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getClickCount()==2) {
					if(lstMails.getSelectedIndex()!=-1) {
						if(txtPara.getText().equals("")) {
							txtPara.setText(txtPara.getText()+""+lstMails.getSelectedValue());
						}else {
							txtPara.setText(txtPara.getText()+", "+lstMails.getSelectedValue());
						}
						modeloMails.remove(lstMails.getSelectedIndex());
					}
				}
				
			}
		});
		
		reloj=new Timer(25, new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				EnviarMail enviarMail=EnviarMail.this;
				if(btnResize.getText().equals(">")) {
					enviarMail.setSize(enviarMail.getWidth()+5, enviarMail.getHeight());
					if(enviarMail.getWidth()>=790) {
						btnResize.setText("<");
						reloj.stop();
					}
				}
				else{
					enviarMail.setSize(enviarMail.getWidth()-5, enviarMail.getHeight());
					if(enviarMail.getWidth()<=633) {
						btnResize.setText(">");
						reloj.stop();
					}
				}
			}
		});

		btnResize.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				reloj.start();
			}
		});

		btnVolver.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				gestionCorreo.setVisible(true);
				EnviarMail.this.dispose();
			}
		});
	}
}
