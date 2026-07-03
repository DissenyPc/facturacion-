package modelo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import vista.LaminaNuevaFactura;

public class ClienteSelecionado implements ActionListener{

	public void actionPerformed(ActionEvent e) {
		Conexion miConexion = new Conexion();
		Connection conecta = miConexion.dameConexion();
		try {
			Statement miStatement = conecta.createStatement();
			ResultSet rs2 = miStatement.executeQuery("SELECT * FROM CLIENTES");
			String Nombre = (String) LaminaNuevaFactura.ListaClientes.getSelectedItem();
			String DTO = "0";
			String IVA = "21";
			String IDCLIENTE = "0";
			String Dni = "";
			String TDireccion = "";
			String NPoblacion = "";
			String NProvincia ="";
			String NCodigoPostal = "";
			String NTelefono = "";
			
			
			while (rs2.next()) {
				String nombre = rs2.getObject(3).toString();
				if (nombre.equals(Nombre) ) {
					DTO = rs2.getInt(9) + "";
					IVA = rs2.getInt(10) + "";
					IDCLIENTE = rs2.getInt(1) + "";
					Dni = rs2.getString(2);
					TDireccion = rs2.getString(4);
					NPoblacion = rs2.getString(5);
					NProvincia = rs2.getString(6);
					NCodigoPostal = rs2.getInt(7) + "";
					NTelefono = rs2.getInt(8) + "";
					
				}
				
				}
			LaminaNuevaFactura.TextoDTO.setText(DTO);
			LaminaNuevaFactura.TextoIVA.setText(IVA);
			LaminaNuevaFactura.Dni.setText(Dni);
			LaminaNuevaFactura.TDireccion.setText(TDireccion);
			LaminaNuevaFactura.NPoblacion.setText(NPoblacion);
			LaminaNuevaFactura.NProvincia.setText(NProvincia);
			LaminaNuevaFactura.NCodigoPostal.setText(NCodigoPostal);
			LaminaNuevaFactura.NTelefono.setText(NTelefono);
			LaminaNuevaFactura.TextoIdCliente.setText(IDCLIENTE);
			LaminaNuevaFactura.Cliente.setText(Nombre);
			
			System.out.println(IDCLIENTE);
		} catch (SQLException e2) {
			System.out.println("Noooooo");
			
		} finally {
            try {
                if (conecta != null && !conecta.isClosed()) {
                    conecta.close();
                }
            } catch (SQLException ex) {
                System.out.println("22222222222222222222");
            }
        }
	}

}
