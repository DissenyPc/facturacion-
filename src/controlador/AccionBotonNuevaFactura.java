package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import modelo.Conexion;
import modelo.LlenaClientes;
import vista.*;

public class AccionBotonNuevaFactura implements ActionListener{

	public void actionPerformed(ActionEvent e) {
		
		Conexion miConexion = new Conexion();
		Connection conecta = miConexion.dameConexion(); // INSTANCIAMOS EL METODO DE DENTRO DE CONEXION QUE NOS DA LA CONEXION
		LaminaPrincipal.PanelCentro.removeAll();
		LaminaNuevaFactura LNF = new LaminaNuevaFactura();
		LaminaPrincipal.PanelCentro.add(LNF);
				
		
		try {
			
			Statement miStatement = conecta.createStatement(); //CREAMOS EL STATEMENT
			rs = miStatement.executeQuery("SELECT * FROM FACTURAS"); // CREAMOS EL RESULTSET
			
			PS= conecta.prepareStatement("INSERT INTO FACTURAS VALUES (?,?,?,?,?,?)");
			
			LNF.ListaClientes.addItem("Elije Cliente");		
			
			LlenaClientes.Llena();
						
			try {
			
				while (rs.next()) {
					UltimoId = rs.getObject(1);
					UltimaFra = rs.getObject(2);
					
				}
				
			}catch (Exception e3) {
				System.out.println("Fallo99999999");
			}
			
			try {
				int FraNueva = (Integer) UltimaFra;
				int idNuevo = (Integer) UltimoId;
				idNuevo++;
				FraNueva++;
				String Numero = FraNueva +"";
				LNF.ValorNFactura.setText(Numero);
			
			
				/*PS.setInt(1, idNuevo);
				PS.setInt(2, FraNueva);
				PS.setInt(3, 200);
				PS.setInt(4, 200);
				PS.setInt(5, 200);
				PS.setInt(6, 200);
				PS.executeUpdate();*/
			} catch (Exception e3) {
				System.out.println("Fallo11111111");
			}
			
			
		}catch (Exception e1) {
			System.out.println("Fallo");
		}finally {
            try {
                if (conecta != null && !conecta.isClosed()) {
                    conecta.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
		
		LaminaPrincipal.PanelCentro.revalidate();
		LaminaPrincipal.PanelCentro.repaint();
	}
	public ResultSet rs;
	
	public PreparedStatement PS;
	public Object UltimoId = 0;
	public Object UltimaFra = 0;
}
