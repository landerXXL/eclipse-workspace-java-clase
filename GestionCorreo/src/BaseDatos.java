import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BaseDatos {
	//DATOS
	private Connection cn;
	private String driver="com.mysql.jdbc.Driver";
	private String cadenaConex="jdbc:mysql://localhost:3306/gestioncorreo";

	public BaseDatos() {
		try {
			cn=DriverManager.getConnection(cadenaConex, "root","");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			cn=null;
		}
	}
	
	public int guardarEnvios(int idMail, String strMails) {
		String strSent;
		ResultSet rs;
		int idPersona;
		PreparedStatement sentencia;
		String mails[];
		mails=strMails.split(", ");
		for (String mail : mails) {
			//BUSCAR EL ID CORRESPONDIENTE A ESTE MAIL
			strSent="SELECT id FROM personas WHERE correo=?";
			try {
				sentencia=cn.prepareStatement(strSent, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
				sentencia.setString(1, mail);
				rs=sentencia.executeQuery();
				rs.first();
				idPersona=rs.getInt(1);
				
				strSent="INSERT INTO enviados VALUES(null, ?, ?)";
				sentencia=cn.prepareStatement(strSent, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
				sentencia.setInt(1, idMail);
				sentencia.setInt(2, idPersona);
				return sentencia.executeUpdate();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return 0;
	}
	
	public int guardarMail(String asunto, String texto) {
		String strSent;
		ResultSet rs;
		PreparedStatement sentencia;
		strSent="INSERT INTO mails(asunto, texto) VALUES(?,?)";
		try {
			//SENTENCIA PARA INSERTAR MAIL
			sentencia=cn.prepareStatement(strSent);
			sentencia.setString(1, asunto);
			sentencia.setString(2, texto);
			sentencia.executeUpdate();
			
			//SENTENCIA PARRA OBETENER MAIL
			strSent="SELECT MAX(idMail) FROM mails";
			sentencia=cn.prepareStatement(strSent, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
			rs=sentencia.executeQuery();
			rs.first();
			return rs.getInt(1);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
	}
	
	public ResultSet obtenerTodos() {
		String sentencia;
		PreparedStatement sqlSent;
		ResultSet rs;
		sentencia="SELECT * FROM personas";
		try {
			sqlSent=cn.prepareStatement(sentencia, ResultSet.TYPE_SCROLL_INSENSITIVE, 
					ResultSet.CONCUR_UPDATABLE);
			rs=sqlSent.executeQuery();
			return rs;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	//ACCIONES SOBRE LA BASE DE DATOS
	public int insertar(Persona per) {
		//ESCRIBIR LA SENTENCIA
		//PREPARARLA
		//LANZARLA
		String strSent;
		Empleado emp;
		PreparedStatement sentencia;
		strSent="INSERT INTO personas VALUES(null, ?, ?, ?, ?, ?, ?, ?)";
		//ASIGNAR LOS VALORES A LOS PARAMETROS (?) LOS DE EMPLEADO VACIOS (ESEMPLEADO A FALSE)
		try {
			sentencia=cn.prepareStatement(strSent);
			sentencia.setString(1, per.getNombre());
			sentencia.setString(2, per.getCorreo());
			sentencia.setString(3, per.getWeb());
			sentencia.setBoolean(4, false);
			sentencia.setInt(5, -1);
			sentencia.setString(6, null);
			sentencia.setString(7, null);

			if(per.getClass()==Persona.class) {
				emp=(Empleado) per;
				sentencia.setBoolean(4, false);
				sentencia.setInt(5, emp.getEdad());
				sentencia.setString(6, emp.getDireccion());
				sentencia.setString(7, emp.getTelefono());
			}
			return sentencia.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return 0;
	}

	public Connection getCn() {
		return cn;
	}

	public void setCn(Connection cn) {
		this.cn = cn;
	}
}
