import java.awt.EventQueue;
import java.awt.FileDialog;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Xagu extends JFrame {

	private static final long serialVersionUID = 1L;
	public static final int FILAS=10;
	public static final int COLS=10;
	private JPanel contentPane;
	private JButton btnCargar;
	private JButton btnBuscarSalida;
	private JButton btnSalir;

	private JLabel [][]casillas;
	private JPanel panelLaberinto;
	private int filaXagu, colXagu;
	private boolean salidaEncontrada;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Xagu frame = new Xagu();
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
	public Xagu() {
		setTitle("XAGU");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelBotones = new JPanel();
		contentPane.add(panelBotones, BorderLayout.NORTH);
		panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		btnCargar = new JButton("Cargar Mapa");
		panelBotones.add(btnCargar);

		btnBuscarSalida = new JButton("Buscar salida");
		panelBotones.add(btnBuscarSalida);

		btnSalir = new JButton("Salir");
		panelBotones.add(btnSalir);

		panelLaberinto = new JPanel();
		contentPane.add(panelLaberinto, BorderLayout.CENTER);
		panelLaberinto.setLayout(new GridLayout(FILAS, COLS, 0, 0));

		crearLabels();
		registarEventos();

	}//FIN CONSTRUCTOR

	private void registarEventos() {
		btnCargar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				cargarMapa();
			}
		});
		
		btnBuscarSalida.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				buscarSalida(casillas, filaXagu, colXagu);
			}
		});
	}//FIN REGISTRAR EVENTOS
	
	public void buscarSalida(JLabel [][]casillas, int filaXagu, int colXagu) {
		if(filaXagu==0 || filaXagu==FILAS-1 || colXagu==0 || colXagu==COLS-1) {
			//MARCAR CAMINO
			casillas[filaXagu][colXagu].setText("$");
			salidaEncontrada=true;
			return; //para evitar un else
		}
		try {
			Thread.sleep(200);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//llamadas ecursivas
		casillas[filaXagu][colXagu].setText("-");
		//Hacia arriba
		if(!salidaEncontrada && casillas[filaXagu-1][colXagu].getText().equals("")) {
			buscarSalida(casillas,filaXagu-1,colXagu);
		}
		//Hacia derecha
		if(!salidaEncontrada && casillas[filaXagu][colXagu+1].getText().equals("")) {
			buscarSalida(casillas,filaXagu,colXagu+1);
		}
		//Hacia abajo
		if(!salidaEncontrada && casillas[filaXagu+1][colXagu].getText().equals("")) {
			buscarSalida(casillas,filaXagu+1,colXagu);
		}
		//Hacia Izquierda
		if(!salidaEncontrada && casillas[filaXagu][colXagu-1].getText().equals("")) {
			buscarSalida(casillas,filaXagu,colXagu-1);
		}
		if(salidaEncontrada) {
			casillas[filaXagu][colXagu].setText("$");
		}
		
	}

	protected void cargarMapa() {
		Scanner scFich;
		FileDialog dlgMapa;
		String linea;
		String fich;
		salidaEncontrada=false;

		dlgMapa=new FileDialog(this, "CARGAR MAPA", FileDialog.LOAD);
		//dlgMapa.setDirectory(System.getProperty("user.home")+"\\Desktop");
		dlgMapa.setDirectory(".\\img");
		dlgMapa.setVisible(true);
		fich=dlgMapa.getFile();

		if(fich!=null) {
			try {
				scFich=new Scanner(new File(dlgMapa.getDirectory()+fich));
				
				int fila=0;
				while(scFich.hasNext()) {
					//LEER LINE
					linea=scFich.nextLine();
					//PROCESAR LINEA
					for(int col=0;col<COLS;col++) {
						//SI ES "0" -> QUITAR * (VACIAR CASILLA)
						//SI ES UN 1 -> CARGAR IMAGEN MURO.JPG
						//SI ES UN 2 -> CARGAR IMAGEN XAGU.JPG
						if(linea.charAt(col)=='0') {
							casillas[fila][col].setText("");
							casillas[fila][col].setIcon(null);
						}
						if(linea.charAt(col)=='1') {
							//casillas[fila][col].setIcon(new ImageIcon(".\\img\\muro.jpg"));
							//cargar el fichero como recurso
							casillas[fila][col].setIcon(new ImageIcon(getClass().getResource("muro.jpg")));
							casillas[fila][col].setText("*");
						}
						if(linea.charAt(col)=='2') {
							casillas[fila][col].setIcon(new ImageIcon(getClass().getResource("xagu.jpg")));
							casillas[fila][col].setText("*");
							filaXagu=fila;
							colXagu=col;
						}
					}
					fila++;
				}
				scFich.close();
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	public void crearLabels() {
		JLabel lblAux;
		//dimensionar el array de casillas
		casillas=new JLabel[FILAS][COLS];
		//crear los 100 JLabels con sus caracteristicas:
		//texto, tamaño,posicion,color, etc...
		//Añadirlo al panel
		//añadir al array
		for(int fila=0;fila<FILAS;fila++) {
			for(int col=0;col<COLS;col++) {
				lblAux=new JLabel("*");
				lblAux.setHorizontalAlignment(JLabel.CENTER);
				lblAux.setFont(new Font("Arial", Font.BOLD, 20));
				panelLaberinto.add(lblAux);
				casillas[fila][col]=lblAux;
			}
		}
	}
}
