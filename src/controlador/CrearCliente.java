package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import modelo.Conexion;
import vista.LaminaNuevaFactura;

public class CrearCliente {

	public static void Crear() {
		Conexion miConexion = new Conexion();
		Connection conecta = miConexion.dameConexion();
		
		try {
			
			PreparedStatement PS= conecta.prepareStatement("INSERT INTO CLIENTES VALUES (?,?,?,?,?,?,?,?,?,?)");
			Statement miStatement = conecta.createStatement();
			ResultSet rs2 = miStatement.executeQuery("SELECT * FROM CLIENTES");
			
			boolean Existe = false;
			
			if ( (LaminaNuevaFactura.Dni.getText().equals("")) || (LaminaNuevaFactura.TDireccion.getText().equals("")) || (LaminaNuevaFactura.NPoblacion.getText().equals(""))     )
				
				//TextoDTO, Dni, TDireccion, NPoblacion, NProvincia, NCodigoPostal, NTelefono, TextoIVA
			while (rs2.next()) {
				
				if ( rs2.getString(2).equals(LaminaNuevaFactura.Dni.getText()) ) {
					Existe = true;
				}
				
				}
			
			if (!Existe) {
				//Ps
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
