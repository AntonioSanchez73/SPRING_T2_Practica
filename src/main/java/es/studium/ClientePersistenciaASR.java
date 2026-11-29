package es.studium;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ClientePersistenciaASR {
	
	static String con 	= "jdbc:mariadb://localhost:3306/hotelASR";
	static String usu 	= "root";
	static String contr = "";

	
	public static int crearCliente(String dni, String nombre, String apellidos, String email, String clave) {
		
		Integer id = 0;
		
		try {
			
//			Se crea una conexión con los valores de nuestra BBDD
			Connection conexion = DriverManager.getConnection(con, usu, contr);
//			Generamos la query a ejecutar, pero sin valores, para que sea genérica
			String sql = "INSERT INTO clienteASR (dni, nombre, apellidos, email, clave) values (?, ?, ?, ?, ?)";
//			Preparamos la sentencia para que reciva los valores
			PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			
//			cargamos los valores en la sentencia, por cada ? se añade un valor
			sentencia.setString(1, dni);
			sentencia.setString(2, nombre);
			sentencia.setString(3, apellidos);
			sentencia.setString(4, email);
			sentencia.setString(5, clave);
			
//			Se ejecuta
			sentencia.executeUpdate();
			
//			Se recupera el resultado
			ResultSet resultado = sentencia.getGeneratedKeys();
			
//			Si el resultado tiene contenido se recorre y se recoje el id
			if (resultado.next()) {
				id = resultado.getInt(1);
			}
			
//			Se cierra la conexión
			resultado.close();
			sentencia.close();
			conexion.close();
			
	    } catch (SQLException e) {
	        e.printStackTrace();	
		} catch (Exception e) {
			System.out.println(e);
		}
		
		return id;
	}
		
	public static String leerCliente(Integer idCliente, String campo) {
		
		String valor = null;

	    try {
//	    	Se monta la conexión
	        Connection conexion = DriverManager.getConnection(con, usu, contr);
//	        se crea la query con el campo y el ? sobre el valor a rellenar
	        String sql = "SELECT " + campo + " FROM clienteASR WHERE idCliente = ?";
	        
//	        Se prepara la sentencia
	        PreparedStatement sentencia = conexion.prepareStatement(sql);
	        
//	        se añade el valor donde se encuentra el ? en la query
	        sentencia.setInt(1, idCliente);
	        
//	        Se obtiene el resultado
	        ResultSet resultado = sentencia.executeQuery();

//	        si se encuentran resultado significa que ha encontrado al cliente en la BBDD y los carga en la variable valor
	        if (resultado.next()) {
	            valor = resultado.getString(1);
	        }

//	        Se cierran las coexiones
	        resultado.close();
	        sentencia.close();
	        conexion.close();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } catch (Exception e) {
	        System.out.println(e);
	    }

	    return valor;
		
	}
	
	public static Boolean actualizarCliente(Integer idCliente, String campo, String nuevoValor) {
		
		
//		Llegados a este punto estas ejecuciones sobre la BBDD son siempre iguales, lo único que cambia son 
//		las queris usadas, que los valoes sustituidos también y a la hora de recojer los datos
		
		Boolean actualizado = false;

		try {

		    Connection conexion = DriverManager.getConnection(con, usu, contr);
		    String sql = "UPDATE clienteASR SET " + campo + " = ? WHERE idCliente = ?";
		    PreparedStatement sentencia = conexion.prepareStatement(sql);

		    sentencia.setString(1, nuevoValor);
		    sentencia.setInt(	2, idCliente);

		    Integer filas = sentencia.executeUpdate();

		    if (filas > 0) {
		        actualizado = true;
		    }

		    sentencia.close();
		    conexion.close();

		} catch (SQLException e) {
		    e.printStackTrace();
		} catch (Exception e) {
		    System.out.println(e);
		}

		return actualizado;
	}
	
	public static Boolean eliminarCliente(Integer idCliente) {
		
		Boolean eliminado = false;

		try {

		    Connection conexion = DriverManager.getConnection(con, usu, contr);
		    String sql = "DELETE FROM clienteASR WHERE idCliente = ?";
		    PreparedStatement sentencia = conexion.prepareStatement(sql);

		    sentencia.setInt(1, idCliente);

		    Integer filas = sentencia.executeUpdate();

		    if (filas > 0) {
		        eliminado = true;
		    }

		    sentencia.close();
		    conexion.close();

		} catch (SQLException e) {
		    e.printStackTrace();
		} catch (Exception e) {
		    System.out.println(e);
		}

		return eliminado;
		
	}
	
}

