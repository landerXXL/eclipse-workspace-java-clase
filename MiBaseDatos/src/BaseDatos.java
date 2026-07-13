import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BaseDatos {
	private Connection cn;
	private String driver, cadenaConexion;

	public BaseDatos() {
		cadenaConexion="jdbc:mysql://localhost:3306/socios";
		driver="com.mysql.jdbc.Driver";
		try {
			cn=DriverManager.getConnection(cadenaConexion, "root","");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}
	}

	//FUNCIONES
	//OBTENER DATOS (RESULTADO DE SELECT)
	public ResultSet obtenerTodos() { //DEVUELVE TODOS LOS DATOS DE TODOS LOS SOCIOS
		String sentencia;
		PreparedStatement sqlSent;
		ResultSet rs;
		sentencia="SELECT * FROM socios";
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

	public ResultSet obtenerDatos(String sentencia) {
		PreparedStatement sqlSent;
		ResultSet rs;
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

	public int actualizarSocio(int numSocio, String nombre, String direccion, String telefono) {
		String sent;

		sent="UPDATE socios SET nombre=?, direccion=?, telefono=? WHERE numSocio=?";
		PreparedStatement sentencia;
		

		try {
			sentencia=cn.prepareStatement(sent);
			sentencia.setString(1, nombre);
			sentencia.setString(2, direccion);
			sentencia.setString(3, telefono);
			sentencia.setInt(4, numSocio);

			return sentencia.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}return 0;

	}

	public int actualizarSocio(String sent) {
		PreparedStatement sentencia;

		try {
			sentencia=cn.prepareStatement(sent);
			return sentencia.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}return 0;
	}

	public int insertarSocio(String nombre, String direccion, String telefono) {
		//DEVUELVE EL NUMERO DE FILAS INSERTADAS

		//PREPARAR LA SENTENCIA
		String sent;
		//SIN PARÁMETROS
		//sent="INSERT INTO socios VALUES (null, '"+nombre+"', '"+direccion+"', '"+telefono+"')";

		//CON PARÁMETROS
		sent="INSERT INTO socios VALUES(null, ?, ?, ?)";
		PreparedStatement sentencia;
		try {
			sentencia=cn.prepareStatement(sent);
			sentencia.setString(1, nombre);
			sentencia.setString(2, direccion);
			sentencia.setString(3, telefono);
			return sentencia.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
	}
	
	public int eliminarSocio(int id) {
		String sent;
		PreparedStatement sentencia;
		sent="DELETE FROM socios where numSocio=?";
		try {
			sentencia=cn.prepareStatement(sent);
			sentencia.setInt(1, id);
			return sentencia.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
				
	}

	/*public int insertarSocio(Socio socio) {
		//DEVUELVE EL NUMERO DE FILAS INSERTADAS

	}*/



	//INSETTAR DATOS EN LA BD

	//GETTERS/SETTERS
	public Connection getCn() {
		return cn;
	}

	public void setCn(Connection cn) {
		this.cn = cn;
	}

}
