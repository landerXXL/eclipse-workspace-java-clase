import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JOptionPane;


public class GestionCorreo extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNombre;
	private JTextField txtCorreo;
	private JTextField txtWeb;
	private JButton btnAdd;
	private JCheckBox chkEmpleado;
	private JTextField txtEdad;
	private JTextField txtDireccion;
	private JTextField txtTelefono;
	private JList<String> lstNombres;
	private JList<String> lstWeb;
	private JList<String> lstCorreo;
	private DefaultListModel<String> modeloNombres, modeloCorreos, modeloWebs;
	private JPanel panelEmpleado;
	private ArrayList<Persona> arrayPersonas;
	private JButton btnGuardar;
	private JButton btnCargar;

	private BaseDatos bd;
	private JButton btnEnviarMail;
	private EnviarMail enviarMail;



	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GestionCorreo frame = new GestionCorreo();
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
	public GestionCorreo() {
		setTitle("GESTION CORREO");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 977, 589);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Nombre:");
		lblNewLabel.setBounds(64, 75, 46, 14);
		contentPane.add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("Correo:");
		lblNewLabel_1.setBounds(64, 116, 46, 14);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Web:");
		lblNewLabel_2.setBounds(64, 157, 46, 14);
		contentPane.add(lblNewLabel_2);

		txtNombre = new JTextField();
		txtNombre.setBounds(120, 72, 86, 20);
		contentPane.add(txtNombre);
		txtNombre.setColumns(10);

		txtCorreo = new JTextField();
		txtCorreo.setBounds(120, 113, 143, 20);
		contentPane.add(txtCorreo);
		txtCorreo.setColumns(10);

		txtWeb = new JTextField();
		txtWeb.setBounds(120, 154, 86, 20);
		contentPane.add(txtWeb);
		txtWeb.setColumns(10);

		btnAdd = new JButton("A\u00F1adir");
		btnAdd.setBounds(286, 137, 89, 23);
		contentPane.add(btnAdd);

		chkEmpleado = new JCheckBox("Empleado");
		chkEmpleado.setSelected(true);
		chkEmpleado.setBounds(286, 71, 97, 23);
		contentPane.add(chkEmpleado);

		panelEmpleado = new JPanel();
		panelEmpleado.setBounds(527, 59, 369, 121);
		contentPane.add(panelEmpleado);
		panelEmpleado.setLayout(null);

		JLabel lblNewLabel_3 = new JLabel("Edad:");
		lblNewLabel_3.setBounds(10, 11, 46, 14);
		panelEmpleado.add(lblNewLabel_3);

		JLabel lblNewLabel_4 = new JLabel("Direccion:");
		lblNewLabel_4.setBounds(10, 57, 62, 14);
		panelEmpleado.add(lblNewLabel_4);

		JLabel lblNewLabel_5 = new JLabel("Telefono:");
		lblNewLabel_5.setBounds(10, 101, 51, 14);
		panelEmpleado.add(lblNewLabel_5);

		txtEdad = new JTextField();
		txtEdad.setBounds(50, 8, 86, 20);
		panelEmpleado.add(txtEdad);
		txtEdad.setColumns(10);

		txtDireccion = new JTextField();
		txtDireccion.setBounds(61, 54, 86, 20);
		panelEmpleado.add(txtDireccion);
		txtDireccion.setColumns(10);

		txtTelefono = new JTextField();
		txtTelefono.setBounds(61, 98, 86, 20);
		panelEmpleado.add(txtTelefono);
		txtTelefono.setColumns(10);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(156, 210, 199, 314);
		contentPane.add(scrollPane);

		lstNombres = new JList<String>();
		scrollPane.setViewportView(lstNombres);
		//INSTANCIAR EL MODELO
		modeloNombres=new DefaultListModel<String>();
		//ASOCIAR EL MODELO CON EL JLIST CORRESPONDIENTE
		lstNombres.setModel(modeloNombres);

		JLabel lblNewLabel_6 = new JLabel("Nombres:");
		lblNewLabel_6.setToolTipText("");
		lblNewLabel_6.setBounds(156, 191, 46, 14);
		contentPane.add(lblNewLabel_6);

		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(365, 210, 214, 314);
		contentPane.add(scrollPane_1);

		lstCorreo = new JList<String>();
		scrollPane_1.setViewportView(lstCorreo);
		//INSTANCIAR EL MODELO
		modeloCorreos=new DefaultListModel<String>();
		//ASOCIAR EL MODELO CON EL JLIST CORRESPONDIENTE
		lstCorreo.setModel(modeloCorreos);

		JLabel lblNewLabel_7 = new JLabel("Correos:");
		lblNewLabel_7.setBounds(365, 191, 46, 14);
		contentPane.add(lblNewLabel_7);

		JScrollPane scrollPane_1_1 = new JScrollPane();
		scrollPane_1_1.setBounds(592, 210, 214, 314);
		contentPane.add(scrollPane_1_1);

		lstWeb = new JList<String>();
		scrollPane_1_1.setViewportView(lstWeb);
		//INSTANCIAR EL MODELO
		modeloWebs=new DefaultListModel<String>();
		//ASOCIAR EL MODELO CON EL JLIST CORRESPONDIENTE
		lstWeb.setModel(modeloWebs);

		JLabel lblNewLabel_8 = new JLabel("Webs:");
		lblNewLabel_8.setBounds(592, 191, 46, 14);
		contentPane.add(lblNewLabel_8);

		btnGuardar = new JButton("Guardar BD");
		btnGuardar.setBounds(843, 241, 89, 23);
		contentPane.add(btnGuardar);

		btnCargar = new JButton("Cargar BD");
		btnCargar.setBounds(843, 291, 89, 23);
		contentPane.add(btnCargar);
		
		btnEnviarMail = new JButton("Enviar Mail");
		btnEnviarMail.setBounds(843, 343, 89, 23);
		contentPane.add(btnEnviarMail);

		arrayPersonas=new ArrayList<Persona>();
		bd=new BaseDatos();
		registrarEventos();


	}//FIN DEL CONSTRUCTOR

	
	
	private void registrarEventos() {
		btnEnviarMail.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				//CREAR UNA NUEVA INSTANCIA DE CLASE ENVIAR MAIL Y PONERLA VISIBLE
				enviarMail=new EnviarMail(GestionCorreo.this);
				enviarMail.setVisible(true);
				GestionCorreo.this.setVisible(false);
				
				enviarMail.recibirDatos();
			}
		});
		
		btnCargar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				ResultSet rs;
				Persona per;
				Empleado emp;
				rs=bd.obtenerTodos();
				//MENSAJE PEDIR CONFIRMACION
				int respuesta = JOptionPane.showConfirmDialog(GestionCorreo.this, "¿Deseas continuar(LOS DATOS NO GUARDADOS SE BORRARAN)?", "Confirmación", JOptionPane.YES_NO_OPTION);
				if(respuesta==JOptionPane.YES_OPTION) {
					modeloNombres.clear();
					modeloCorreos.clear();
					modeloWebs.clear();
					try {
						if(rs.first()) {
							do {
								per=new Persona(rs.getString("nombre"), rs.getString("correo"), rs.getString("web"));
								per.setEstado(Persona.GUARDADO);
								per.setId(rs.getInt("id"));
								if(rs.getBoolean("esEmpleado")) {
									emp=new Empleado(per, rs.getInt("edad"), rs.getString("direccion"), rs.getString("telefono"));
									emp.setEstado(Persona.GUARDADO);
									arrayPersonas.add(emp);
								}else {
									arrayPersonas.add(per);
								}
								modeloNombres.addElement(per.getNombre());
								modeloCorreos.addElement(per.getCorreo());
								modeloWebs.addElement(per.getWeb());
							}while(rs.next());
						}
					} catch (SQLException e2) {
						// TODO: handle exception
					}

				}
			}

		});
		btnGuardar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				//RECORRER EL ARRAY LIST Y PARA CADA OBJETO INSERTARLO EN LA BD COMO PERSONA O COMO EMPLEADO, SOLO SI NO HA SIDO GUARDADO PREVIAMENTE
				for (Persona persona : arrayPersonas) {
					if(persona.getEstado()==Persona.NUEVO) {
						if(bd.insertar(persona)==1) {
							persona.setEstado(Persona.GUARDADO);
						}
					}
					if(persona.getEstado()==Persona.MODIFICADO) {

					}
					if(persona.getEstado()==Persona.GUARDADO) {

					}
				}
			}
		});

		lstNombres.addListSelectionListener(new ListSelectionListener() {

			@Override
			public void valueChanged(ListSelectionEvent e) {
				seleccionarListas(lstNombres.getSelectedIndex());
			}
		});

		lstCorreo.addListSelectionListener(new ListSelectionListener() {

			@Override
			public void valueChanged(ListSelectionEvent e) {
				seleccionarListas(lstCorreo.getSelectedIndex());
			}
		});

		lstWeb.addListSelectionListener(new ListSelectionListener() {

			@Override
			public void valueChanged(ListSelectionEvent e) {
				seleccionarListas(lstWeb.getSelectedIndex());
			}
		});

		btnAdd.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				Persona per;
				Empleado emp;
				//EL NOMBRE ES OBLIGATORIO				

				if(txtNombre.getText().trim().equals("")) {
					txtNombre.requestFocus();
					txtNombre.selectAll();
					return;
				}
				per=new Persona(txtNombre.getText().trim(), txtCorreo.getText().trim(), txtWeb.getText().trim());

				if(!per.esCorreoCorrecto()) {
					txtCorreo.requestFocus();
					txtCorreo.selectAll();
					return;
				}
				//CREAR UN OBJETO DE CLASE PERSONA o EMPLEADO CON LOS DATOS DE LOS JTextFIeld y AÑADIR AL 
				//ARRAYLIST 

				if(chkEmpleado.isSelected()) {
					try {
						emp=new Empleado(per, Integer.parseInt(txtEdad.getText().trim()),txtDireccion.getText().trim(),txtTelefono.getText().trim());
						arrayPersonas.add(emp);
					}catch(NumberFormatException e1) {
						txtEdad.requestFocus();
						txtEdad.selectAll();
						return;
					}
				}else {//ES UNA PERSONA
					arrayPersonas.add(per);
				}

				//AÑADIR LOS DATOS DE LOS JTEXTFIELD A LOS JList
				modeloNombres.addElement(per.getNombre());
				if(per.getCorreo().trim().equals("")) {
					modeloCorreos.addElement(" ");
				}else {
					modeloCorreos.addElement(per.getCorreo());
				}
				if(per.getWeb().trim().equals("")) {
					modeloWebs.addElement(" ");
				}else {
					modeloWebs.addElement(per.getWeb());

				}
				txtNombre.setText("");
				txtCorreo.setText("");
				txtWeb.setText("");
				txtEdad.setText("");
				txtDireccion.setText("");
				txtTelefono.setText("");
				txtNombre.requestFocus();
			}
		});

		chkEmpleado.addItemListener(new ItemListener() {

			@Override
			public void itemStateChanged(ItemEvent e) {
				panelEmpleado.setVisible(chkEmpleado.isSelected());
				/*
				if(chkEmpleado.isSelected()) {
					panelEmpleado.setVisible(true);
				}else {
					panelEmpleado.setVisible(false);
				}*/
			}
		});
	}

	protected void seleccionarListas(int selectedIndex) {
		lstNombres.setSelectedIndex(selectedIndex);
		lstCorreo.setSelectedIndex(selectedIndex);
		lstWeb.setSelectedIndex(selectedIndex);
	}

	public JList<String> getLstNombres() {
		return lstNombres;
	}

	public void setLstNombres(JList<String> lstNombres) {
		this.lstNombres = lstNombres;
	}

	public JList<String> getLstWeb() {
		return lstWeb;
	}

	public void setLstWeb(JList<String> lstWeb) {
		this.lstWeb = lstWeb;
	}

	public JList<String> getLstCorreo() {
		return lstCorreo;
	}

	public void setLstCorreo(JList<String> lstCorreo) {
		this.lstCorreo = lstCorreo;
	}

	public ArrayList<Persona> getArrayPersonas() {
		return arrayPersonas;
	}

	public void setArrayPersonas(ArrayList<Persona> arrayPersonas) {
		this.arrayPersonas = arrayPersonas;
	}

	public BaseDatos getBd() {
		return bd;
	}

	public void setBd(BaseDatos bd) {
		this.bd = bd;
	}
}


