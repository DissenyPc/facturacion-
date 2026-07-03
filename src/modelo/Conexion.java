package modelo;

import java.sql.*;

public class Conexion {
	
	Connection miConexion = null;

	public Conexion() {
		
	}
	
	public Connection dameConexion() {
		
		try {
			// 1. CREAR CONEXION CON LA BASE DE DATOS
			// LE DAMOS LA DIRECCION, EL USUARIO Y LA CONTRASEÑA
			// EL PUERTO NO SERIA OBLIGATORIO PERO SI LO HUBIERAN CAMBIADO EN EL SERVIDOR, NO FUNCIONARIA.
			//CONNECTION ES UNA INTERFACE
			Class.forName("org.sqlite.JDBC");
			miConexion = DriverManager.getConnection("jdbc:sqlite:D:\\designer app web\\EJERCICIOS JAVA CON ECLIPSE\\Facturacion\\src\\BBDD_FACTURACION.db");

		} catch (Exception e) {
			System.out.println("zdsg<zasdg<as");
		}
		
		return miConexion;
	}
		
		
}
