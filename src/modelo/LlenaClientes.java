package modelo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import vista.LaminaNuevaFactura;

public class LlenaClientes {
	
	public static void Llena() {
		Conexion miConexion = new Conexion();
		Connection conecta = miConexion.dameConexion();
		try {
			Statement miStatement = conecta.createStatement();
			ResultSet rs2 = miStatement.executeQuery("SELECT * FROM CLIENTES");
			
			while (rs2.next()) {
				
				LaminaNuevaFactura.ListaClientes.addItem(rs2.getObject(3));
				
				}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
            try {
                if (conecta != null && !conecta.isClosed()) {
                    conecta.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
	}

}
