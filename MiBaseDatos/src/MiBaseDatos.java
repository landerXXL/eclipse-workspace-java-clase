import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComponent;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.Component;

public class MiBaseDatos extends JFrame {

	private static final long serialVersionUID = 1L;
	private static final int NAVEGACION=0;
	private static final int EDICION=1;
	private static final int ADD=2;

	private JPanel contentPane;
	private JTextField txtNumSocio;
	private JTextField txtNombre;
	private JTextField txtDireccion;
	private JTextField txtTelefono;
	private JButton btnEditar;
	private JButton btnAdd;
	private JButton btnEliminar;
	private JButton btnOk;
	private JButton btnCancelar;
	private JButton btnPrim;
	private JButton btnAnt;
	private JButton btnSig;
	private JButton btnUlt;
	private JTextField txtNumReg;
	private JButton btnSalir;

	private BaseDatos baseDatos; 
	private ResultSet rs;
	private int regActual;
	private JPanel panelNavegacion;
	private int modo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MiBaseDatos frame = new MiBaseDatos();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 * @throws SQLException 
	 */
	public MiBaseDatos() throws SQLException {
		setResizable(false);
		setTitle("AlmiSocios");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 703, 420);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Nº Socio:");
		lblNewLabel.setBounds(72, 76, 46, 14);
		contentPane.add(lblNewLabel);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(72, 121, 46, 14);
		contentPane.add(lblNombre);

		JLabel lblDireccin = new JLabel("Dirección:");
		lblDireccin.setBounds(72, 166, 59, 14);
		contentPane.add(lblDireccin);

		JLabel lblTelfono = new JLabel("Teléfono:");
		lblTelfono.setBounds(72, 214, 46, 14);
		contentPane.add(lblTelfono);

		txtNumSocio = new JTextField();
		txtNumSocio.setEditable(false);
		txtNumSocio.setBounds(128, 73, 65, 20);
		contentPane.add(txtNumSocio);
		txtNumSocio.setColumns(10);

		txtNombre = new JTextField();
		txtNombre.setEditable(false);
		txtNombre.setColumns(10);
		txtNombre.setBounds(128, 118, 139, 20);
		contentPane.add(txtNombre);

		txtDireccion = new JTextField();
		txtDireccion.setEditable(false);
		txtDireccion.setColumns(10);
		txtDireccion.setBounds(128, 163, 199, 20);
		contentPane.add(txtDireccion);

		txtTelefono = new JTextField();
		txtTelefono.setEditable(false);
		txtTelefono.setColumns(10);
		txtTelefono.setBounds(128, 211, 99, 20);
		contentPane.add(txtTelefono);

		btnEditar = new JButton("Editar");
		btnEditar.setBounds(396, 72, 89, 23);
		contentPane.add(btnEditar);

		btnAdd = new JButton("Añadir");
		btnAdd.setBounds(396, 129, 89, 23);
		contentPane.add(btnAdd);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(396, 210, 89, 23);
		contentPane.add(btnEliminar);

		btnOk = new JButton("Ok");
		btnOk.setEnabled(false);
		btnOk.setBounds(496, 100, 59, 23);
		contentPane.add(btnOk);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.setEnabled(false);
		btnCancelar.setBounds(565, 100, 80, 23);
		contentPane.add(btnCancelar);

		btnSalir = new JButton("Salir");
		btnSalir.setBounds(556, 334, 89, 23);
		contentPane.add(btnSalir);

		JLabel lblNewLabel_1 = new JLabel("SOCIOS DE ALMI");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblNewLabel_1.setBounds(215, 22, 255, 27);
		contentPane.add(lblNewLabel_1);

		panelNavegacion = new JPanel();
		panelNavegacion.setBounds(72, 281, 382, 45);
		contentPane.add(panelNavegacion);
		panelNavegacion.setLayout(null);

		btnPrim = new JButton("<<");
		btnPrim.setBounds(10, 11, 49, 23);
		panelNavegacion.add(btnPrim);

		btnAnt = new JButton("<");
		btnAnt.setBounds(69, 11, 59, 23);
		panelNavegacion.add(btnAnt);

		txtNumReg = new JTextField();
		txtNumReg.setBounds(138, 12, 86, 20);
		panelNavegacion.add(txtNumReg);
		txtNumReg.setColumns(10);

		btnSig = new JButton(">");
		btnSig.setBounds(234, 11, 59, 23);
		panelNavegacion.add(btnSig);

		btnUlt = new JButton(">>");
		btnUlt.setBounds(303, 11, 59, 23);
		panelNavegacion.add(btnUlt);

		registrarEventos();

		baseDatos=new BaseDatos();
		if(baseDatos.getCn()==null) {
			//System.out.println("No se ha podido hacer la conexion");
			//JOptionPane INFORMANDO DE QUE NO SE HA PODIDO CONECTAR Y
			//DESACTIVAR TOOOOOOODOS LOS CONTROLES DEL FORMULARIO
			System.exit(1);
		}
		rs=baseDatos.obtenerTodos();
		modo=NAVEGACION;
		if(rs.first()) {
			regActual=1;
			cargarDatos();
		}

	}//FIN DEL CONSTRUCTOR

	private void registrarEventos() {
		btnCancelar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				modo=NAVEGACION;
				modoEdicion(false);
				cargarDatos();	
			}
		});

		btnOk.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				//DEPENDIENDO DEL modo HACER INSERT O UPDATE
				if(modo==EDICION) {
					if(baseDatos.actualizarSocio(Integer.parseInt(txtNumSocio.getText()), txtNombre.getText().trim(), 
							txtDireccion.getText().trim(), txtTelefono.getText().trim())==0) {
						JOptionPane.showMessageDialog(MiBaseDatos.this, "NO SE HA PODIDO ACTUALIZAR LOS DATOS");
						txtNombre.requestFocus();
						return;
					}
					modo=NAVEGACION;
					modoEdicion(false);
					rs=baseDatos.obtenerTodos();//VOLVER A CARGAR EL RESULSET DESDE LA BASE DE DATOS
					try {
						rs.absolute(regActual);
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					cargarDatos();
				}
				if(modo==ADD) {
					if(baseDatos.insertarSocio(txtNombre.getText(), txtDireccion.getText(), txtTelefono.getText())==0) {
						JOptionPane.showMessageDialog(MiBaseDatos.this, "NO SE HA PODIDO ACTUALIZAR LOS DATOS");
					}	
					modo=NAVEGACION;
					modoEdicion(false);
					rs=baseDatos.obtenerTodos();//VOLVER A CARGAR EL RESULSET DESDE LA BASE DE DATOS
					try {
						ResultSet rsAux=baseDatos.obtenerDatos("SELECT COUNT(*) FROM SOCIOS");
						rsAux.first();
						regActual=rsAux.getInt(1);
						rs.last();
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					cargarDatos();
				}

			}
		});

		btnEliminar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(MiBaseDatos.this, "¿estas seguro?"+txtNombre.getText(), "Eliminar", JOptionPane.YES_NO_OPTION )==JOptionPane.YES_OPTION) {
					if(baseDatos.eliminarSocio(Integer.parseInt(txtNumSocio.getText()))==0) {
						JOptionPane.showMessageDialog(null, "NO PUEDES ELMINAR");
					}else {
						try {//si borramos el ultimo habra que mostrar el anterior
							if(rs.isLast()) {
								rs=baseDatos.obtenerTodos();
								regActual--;
								rs.last();
								cargarDatos();
							}else {//NO estamos borrando el ultimo
								rs=baseDatos.obtenerTodos();
								rs.absolute(regActual);
								cargarDatos();
							}
						} catch (SQLException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
					}
				}

			}
		});

		btnEditar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				modoEdicion(true);
				modo=EDICION;
				txtNombre.requestFocus();
			}
		});

		btnAdd.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				modoEdicion(true);
				modo=ADD;
				txtNumSocio.setText("");
				txtNombre.setText("");
				txtDireccion.setText("");
				txtTelefono.setText("");
				txtNumReg.setText("");
				txtNombre.requestFocus();
			}
		});

		btnSig.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				//AVANZAR AL SIGUIENTE
				//CARGAR LOS DATOS LOS DATOS
				try {
					if(rs.next()) {
						regActual++;
						cargarDatos();
					}
					if(rs.isAfterLast()) {
						rs.previous();
					}
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}

			}
		});

		btnAnt.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				//AVANZAR AL SIGUIENTE
				//CARGAR LOS DATOS LOS DATOS
				try {
					if(rs.previous()) {
						regActual--;
						cargarDatos();
					}
					if(rs.isBeforeFirst()) {
						rs.next();
					}
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}

			}
		});

		btnPrim.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				//IR AL PRIMERO
				//CARGAR LOS DATOS LOS DATOS
				try {
					if(rs.first()) {
						regActual=1;
						cargarDatos();
					}
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}

			}
		});

		btnUlt.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				//IR AL ULTIMO
				//CARGAR LOS DATOS LOS DATOS
				try {
					while(!rs.isLast()) {
						regActual++;
						rs.next();
					}
					cargarDatos();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}

			}
		});

		txtNumReg.addActionListener(new ActionListener() {//PULSAR ENTER EN EL JTextField

			@Override
			public void actionPerformed(ActionEvent e) {
				int num, numReg;
				ResultSet rsAux;
				//COGER EL NUMERO ESCRITO (CONTROLAR ERROR SI NO ES NUMERO)

				try {
					num=Integer.parseInt(txtNumReg.getText().trim());
					//comprobar que esiste ese numero de registros e ir a esa posicion
					rsAux=baseDatos.obtenerDatos("SELECT COUNT(*) FROM SOCIOS");
					rsAux.first();
					numReg=rsAux.getInt(1);
					if(num>0 && num<=numReg) {
						rs.absolute(num);
						regActual=num;
						cargarDatos();
					}else {
						cargarDatos();
					}
				} catch(NumberFormatException ex) {
					cargarDatos();
					txtNumReg.selectAll();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}


			}
		});

	}//FIN DE REGISTRAR EVENTOS

	public void modoEdicion(boolean modo) {
		//SI RECIBE TRUE
		//PONE EDITABLE A TRUE: JTextField de Datos (excepto IdSocio)
		//PONE ENABLED A TRUE: JButtons Ok y Cancelar
		//PONE ENABLED A FALSE: JButtons Editar, Añadir, Eliminar
		//CONTROLES DE NAVEGACIÓN: Enabled a FALSE

		//si recibe false:
		//TODO LO ANTERIOR AL REVÉS
		txtNombre.setEditable(modo);
		txtDireccion.setEditable(modo);
		txtTelefono.setEditable(modo);
		btnOk.setEnabled(modo);
		btnCancelar.setEnabled(modo);
		btnEditar.setEnabled(!modo);
		btnAdd.setEnabled(!modo);
		btnEliminar.setEnabled(!modo);
		for(Component comp:panelNavegacion.getComponents()) {
			comp.setEnabled(!modo);
		}
	}

	public void cargarDatos()  {
		//CARGA LOS DATOS DE REGISTRO ACTUAL EN LOS JTextField DEL jfRAME
		try {
			txtNumSocio.setText(rs.getInt("numSocio")+"");
			txtNombre.setText(rs.getString("nombre"));
			txtDireccion.setText(rs.getString("direccion"));
			txtTelefono.setText(rs.getString("telefono"));
			txtNumReg.setText("Reg. "+regActual);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}














