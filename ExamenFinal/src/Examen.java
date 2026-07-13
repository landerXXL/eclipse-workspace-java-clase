import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;


import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;

public class Examen extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnTodos;
	private JButton btna;
	private JButton btne;
	private JButton btni;
	private JButton btno;
	private JButton btnU;
	private JButton btnguardarpeli;
	private JComboBox comboBoxano;
	private DefaultListModel<String> modelo;
	private DefaultListModel modelo2;
	private JScrollPane scrollPane;
	private JScrollPane scrollPane_1;
	private JList list;
	private JList list_1;
	private JButton btnGuardarFichero;
	private JButton btnguardarpeli_1;
	private AreaDibujo areaDibujo;
	private JPanel dibujar;
	//private JPanel panel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Examen frame = new Examen();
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
	public Examen() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1059, 594);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnTodos = new JButton("Todos");
		btnTodos.setBounds(51, 40, 89, 23);
		contentPane.add(btnTodos);

		btna = new JButton("A");
		btna.setBounds(10, 74, 39, 23);
		contentPane.add(btna);

		btne = new JButton("E");
		btne.setBounds(61, 74, 39, 23);
		contentPane.add(btne);

		btni = new JButton("I");
		btni.setBounds(115, 74, 39, 23);
		contentPane.add(btni);

		btno = new JButton("O");
		btno.setBounds(166, 74, 51, 23);
		contentPane.add(btno);

		btnU = new JButton("U");
		btnU.setBounds(237, 74, 51, 23);
		contentPane.add(btnU);

		modelo = new DefaultListModel<String>();

		modelo2 = new DefaultListModel<String>();

		JLabel lblNewLabel = new JLabel("A\u00F1o");
		lblNewLabel.setBounds(10, 436, 46, 14);
		contentPane.add(lblNewLabel);


		//panel = new JPanel();
		//panel.setBounds(748, 127, 285, 258);


		btnguardarpeli = new JButton(">>");
		btnguardarpeli.setBounds(294, 224, 57, 23);
		contentPane.add(btnguardarpeli);

		btnguardarpeli_1 = new JButton(">>");
		btnguardarpeli_1.setBounds(667, 234, 57, 23);
		contentPane.add(btnguardarpeli_1);

		comboBoxano = new JComboBox();
		comboBoxano.setToolTipText("2026");
		comboBoxano.setBounds(51, 432, 237, 22);
		contentPane.add(comboBoxano);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 143, 278, 248);
		contentPane.add(scrollPane);
		list = new JList(modelo);
		scrollPane.setViewportView(list);

		scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(367, 143, 290, 248);
		contentPane.add(scrollPane_1);
		list_1 = new JList(modelo2);
		scrollPane_1.setViewportView(list_1);

		comboBoxano.addItem("2026");
		comboBoxano.addItem("Desconocido");

		btnGuardarFichero = new JButton("GUARDAR");
		btnGuardarFichero.setBounds(480, 432, 89, 23);
		contentPane.add(btnGuardarFichero);

		dibujar = new JPanel();
		dibujar.setBounds(758, 143, 247, 248);
		contentPane.add(dibujar);
		dibujar.setLayout(new BorderLayout(0, 0));
		areaDibujo=new AreaDibujo(this);
		dibujar.add(areaDibujo);


		for(int i=1930;i<=2035;i++) {

			comboBoxano.addItem(""+i);
		}

		RegistrarEventos();

	}




	private void RegistrarEventos() {

		Scanner scFich;
		String strLinea, strFichero;
		int num;
		int suma=0;
		int fechaActual = 2026;
		String inception = "Inception";
		String insideOut = "Inside Out";
		String ironMan3 = "Iron Man 3";

		modelo.addElement(inception);
		modelo.addElement(insideOut);
		modelo.addElement(ironMan3);

		btnTodos.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				modelo.clear();
				Scanner scFich;
				String strLinea, strFichero;

				int suma=0;

				strFichero="peliculas.txt";

				scFich=new Scanner(System.in);

				try {
					scFich=new Scanner(new File(strFichero));

					while(scFich.hasNext()) {
						strLinea=scFich.nextLine();
						scFich.nextInt();
						if(scFich.hasNext()) {
							scFich.nextLine();
						}
						modelo.addElement(strLinea);

					}


				} catch (FileNotFoundException e1) {
					// TODO Auto-generated catch block
					//e.printStackTrace();
					System.out.println("No se ha encontrado el fichero");
				}
			}
		});

		btnguardarpeli.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub

				int seleccionado=list.getSelectedIndex();

				if(comboBoxano.getSelectedItem()=="Desconocido") {
					String lista2contenido= "???? - "+list.getSelectedValue();
					modelo2.addElement(lista2contenido);
				}else {
					String lista2contenido= comboBoxano.getSelectedItem()+" - "+list.getSelectedValue();
					modelo2.addElement(lista2contenido);
				}

				//modelo2.addElement(list.getSelectedValue());

			}
		});
		btnGuardarFichero.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub

			}
		});

		btnguardarpeli_1.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				areaDibujo.repaint();
			}
		});


		btna.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				
				filtro("A");
			}
		});
		btne.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				filtro("E");
			}
		});
		btni.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				filtro("I");
			}
		});
		btno.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				filtro("O");
			}
		});
		btnU.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				
				filtro("U");
			}
		});


	}
	
	public void filtro(String letra) {
		modelo.clear();
		Scanner scFich;
		String strLinea, strFichero;

		int suma=0;

		strFichero="peliculas.txt";

		scFich=new Scanner(System.in);

		try {
			scFich=new Scanner(new File(strFichero));

			while(scFich.hasNext()) {
				strLinea=scFich.nextLine();
				scFich.nextInt();
				if(scFich.hasNext()) {
					scFich.nextLine();
				}
				if(strLinea.indexOf(letra)==0) {
					modelo.addElement(strLinea);
				}

			}


		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			System.out.println("No se ha encontrado el fichero");
		}
	}


	public JButton getBtnTodos() {
		return btnTodos;
	}

	public void setBtnTodos(JButton btnTodos) {
		this.btnTodos = btnTodos;
	}

	public JButton getBtna() {
		return btna;
	}

	public void setBtna(JButton btna) {
		this.btna = btna;
	}

	public JButton getBtne() {
		return btne;
	}

	public void setBtne(JButton btne) {
		this.btne = btne;
	}

	public JButton getBtni() {
		return btni;
	}

	public void setBtni(JButton btni) {
		this.btni = btni;
	}

	public JButton getBtno() {
		return btno;
	}

	public void setBtno(JButton btno) {
		this.btno = btno;
	}

	public JButton getBtnU() {
		return btnU;
	}

	public void setBtnU(JButton btnU) {
		this.btnU = btnU;
	}

	public JButton getBtnguardarpeli() {
		return btnguardarpeli;
	}

	public void setBtnguardarpeli(JButton btnguardarpeli) {
		this.btnguardarpeli = btnguardarpeli;
	}

	public JComboBox getComboBoxano() {
		return comboBoxano;
	}

	public void setComboBoxano(JComboBox comboBoxano) {
		this.comboBoxano = comboBoxano;
	}

	public DefaultListModel<String> getModelo() {
		return modelo;
	}

	public void setModelo(DefaultListModel<String> modelo) {
		this.modelo = modelo;
	}

	public DefaultListModel getModelo2() {
		return modelo2;
	}

	public void setModelo2(DefaultListModel modelo2) {
		this.modelo2 = modelo2;
	}

	public JScrollPane getScrollPane() {
		return scrollPane;
	}

	public void setScrollPane(JScrollPane scrollPane) {
		this.scrollPane = scrollPane;
	}

	public JScrollPane getScrollPane_1() {
		return scrollPane_1;
	}

	public void setScrollPane_1(JScrollPane scrollPane_1) {
		this.scrollPane_1 = scrollPane_1;
	}

	public JList getList() {
		return list;
	}

	public void setList(JList list) {
		this.list = list;
	}

	public JList getList_1() {
		return list_1;
	}

	public void setList_1(JList list_1) {
		this.list_1 = list_1;
	}

	public JButton getBtnGuardarFichero() {
		return btnGuardarFichero;
	}

	public void setBtnGuardarFichero(JButton btnGuardarFichero) {
		this.btnGuardarFichero = btnGuardarFichero;
	}

	public JButton getBtnguardarpeli_1() {
		return btnguardarpeli_1;
	}

	public void setBtnguardarpeli_1(JButton btnguardarpeli_1) {
		this.btnguardarpeli_1 = btnguardarpeli_1;
	}

	public AreaDibujo getAreaDibujo() {
		return areaDibujo;
	}

	public void setAreaDibujo(AreaDibujo areaDibujo) {
		this.areaDibujo = areaDibujo;
	}

	public JPanel getDibujar() {
		return dibujar;
	}

	public void setDibujar(JPanel dibujar) {
		this.dibujar = dibujar;
	}
}
