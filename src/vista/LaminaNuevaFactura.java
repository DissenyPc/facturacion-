package vista;

import javax.swing.JPanel;
import javax.swing.JTextField;

import modelo.ClienteSelecionado;

import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JComboBox;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.ResultSet;

import javax.swing.JButton;

public class LaminaNuevaFactura extends JPanel {

	public LaminaNuevaFactura() {
		
		setLayout(new BorderLayout());
		
		JPanel PanelSuperior = new JPanel(); 
		PanelSuperior.setBounds(1, 10, 1920, 10);
		PanelSuperior.setLayout(new GridLayout(5,15));
		
		
		JLabel EtiqauetaNFactura = new JLabel("Nº Fra");
		EtiqauetaNFactura.setBounds(10, 31, 46, 22);
		PanelSuperior.add(EtiqauetaNFactura);
		
		ValorNFactura = new JLabel("New label");
		ValorNFactura.setBounds(50, 32, 46, 22);
		PanelSuperior.add(ValorNFactura);
		
		JButton BNuevoCliente = new JButton("Guardar Cliente");
		BNuevoCliente.setBounds(199, 32, 170, 23);
		
		PanelSuperior.add(BNuevoCliente);
		
		JButton BActualizarCliente = new JButton("Modificar Cliente");
		BActualizarCliente.setBounds(400, 32, 170, 23);
		PanelSuperior.add(BActualizarCliente);
		
		JButton BGuardarFactura = new JButton("Guardar Factura");
		BGuardarFactura.setBounds(600, 32, 170, 23);
		PanelSuperior.add(BGuardarFactura);
		
		JLabel EtiquetaCliente = new JLabel("Cliente");
		//EtiquetaCliente.setBounds(10, 67, 46, 22);
		PanelSuperior.add(EtiquetaCliente);
		
		ListaClientes = new JComboBox();
		ListaClientes.setBounds(55, 67, 160, 22);
		ClienteSelecionado CS = new ClienteSelecionado();
		ListaClientes.addActionListener(CS);
		PanelSuperior.add(ListaClientes);
		
		Cliente = new JTextArea("");
		Cliente.setLineWrap(true);
		//Cliente.setBounds(55, 100, 160, 22);
		Cliente.setSize(100, 50);
		PanelSuperior.add(Cliente);
		
		JLabel DNI = new JLabel("D.N.I.:");
		DNI.setBounds(225, 100, 34, 22);
		PanelSuperior.add(DNI);
		
		Dni = new JTextArea("");
		Dni.setLineWrap(true);
		//Dni.setBounds(266, 100, 115, 22);
		Dni.setSize(100,10);
		PanelSuperior.add(Dni);
		
		JLabel Direccion = new JLabel("Direccion:");
		Direccion.setBounds(391, 100, 60, 22);
		PanelSuperior.add(Direccion);
		
		TDireccion = new JTextArea("");
		TDireccion.setLineWrap(true);
		TDireccion.setSize(150,10);//setBounds(465, 100, 214, 22);
		PanelSuperior.add(TDireccion);
		
		JLabel POBLACION = new JLabel("Población:");
		POBLACION.setBounds(689, 100, 60, 22);
		PanelSuperior.add(POBLACION);
		
		NPoblacion = new JTextArea("");
		NPoblacion.setLineWrap(true);
		NPoblacion.setSize(150,10);//setBounds(758, 100, 166, 22);
		PanelSuperior.add(NPoblacion);
		
		JLabel PROVINCIA = new JLabel("Provincia:");
		PROVINCIA.setBounds(930, 100, 60, 22);
		PanelSuperior.add(PROVINCIA);
		
		NProvincia = new JTextArea("");
		NProvincia.setLineWrap(true);
		NProvincia.setSize(150,10);//setBounds(988, 100, 166, 22);
		PanelSuperior.add(NProvincia);
		
		JLabel CODIGOPOSTAL = new JLabel("CCPP:");
		CODIGOPOSTAL.setBounds(1163, 100, 40, 22);
		PanelSuperior.add(CODIGOPOSTAL);
		
		NCodigoPostal = new JTextArea("");
		NCodigoPostal.setLineWrap(true);
		NCodigoPostal.setSize(90,10);//setBounds(1203, 100, 62, 22);
		PanelSuperior.add(NCodigoPostal);
		
		JLabel Telefono = new JLabel("Telefono:");
		Telefono.setBounds(1274, 100, 63, 22);
		PanelSuperior.add(Telefono);
		
		NTelefono = new JTextArea("");
		NTelefono.setLineWrap(true);
		NTelefono.setSize(100,10);//setBounds(1334, 100, 97, 22);
		PanelSuperior.add(NTelefono);
		
		JLabel EtiquetaDTO = new JLabel("DTO:");
		EtiquetaDTO.setBounds(1439, 100, 46, 22);
		PanelSuperior.add(EtiquetaDTO);

		
		TextoDTO = new JTextArea("");
		TextoDTO.setLineWrap(true);
		TextoDTO.setText("0");
		TextoDTO.setSize(50,10);//setBounds(1481, 100, 41, 22);
		PanelSuperior.add(TextoDTO);
		
		JLabel EtiquetaIVA = new JLabel("IVA:");
		EtiquetaIVA.setBounds(1520, 100, 46, 22);
		PanelSuperior.add(EtiquetaIVA);
		
		TextoIVA = new JTextArea("");
		TextoIVA.setLineWrap(true);
		TextoIVA.setText("");
		TextoIVA.setSize(50,10);//setBounds(1550, 100, 41, 22);
		PanelSuperior.add(TextoIVA);
		
		JLabel IdCliente= new JLabel("IdCliente:");
		IdCliente.setBounds(1600, 100, 60, 22);
		PanelSuperior.add(IdCliente);
		
		TextoIdCliente = new JTextArea("");
		TextoIdCliente.setLineWrap(true);
		TextoIdCliente.setText("");
		TextoIdCliente.setBounds(1665, 100, 41, 22);
		PanelSuperior.add(TextoIdCliente);
		
		add(PanelSuperior, BorderLayout.NORTH);
	
	}
	public static JComboBox ListaClientes;
	public static JLabel ValorNFactura;
	
	public static JTextArea TextoDTO, Dni, TDireccion, NPoblacion, NProvincia, NCodigoPostal, NTelefono, TextoIVA, TextoIdCliente, Cliente;
	
}


