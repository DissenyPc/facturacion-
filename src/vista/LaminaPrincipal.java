package vista;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.BorderLayout;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.BoxLayout;

import controlador.*;

public class LaminaPrincipal extends JPanel {

	public LaminaPrincipal() {
		setLayout(new BorderLayout(0, 0));
		
		PanelCentro = new JPanel();
		add(PanelCentro, BorderLayout.CENTER);
		PanelCentro.setLayout(new BorderLayout(0, 0));
		PanelCentro.setBorder(new EmptyBorder(25, 25, 25, 25));
				
		JPanel panelMenu = new JPanel();
		panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.X_AXIS));
		add(panelMenu, BorderLayout.NORTH);
		
		JButton BFacturas = new JButton("FACTURAS");
		AccionBotonFacturas ACBF = new AccionBotonFacturas();
		BFacturas.addActionListener(ACBF );
		panelMenu.add(BFacturas);
		
		JButton BClientes = new JButton("CLIENTES");
		AccionBotonClientes ACBC = new AccionBotonClientes();
		BClientes.addActionListener(ACBC); 
		panelMenu.add(BClientes);
		
		JButton BNFactura = new JButton("NUEVA FACTURA");
		AccionBotonNuevaFactura ABNF = new AccionBotonNuevaFactura();
		BNFactura.addActionListener(ABNF);
		panelMenu.add(BNFactura);
		
		JButton BNCliente = new JButton("NUEVO CLIENTE");
		panelMenu.add(BNCliente);

		
	}
	public static JPanel PanelCentro;
	public int a = 1;
}
