package controlador;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import vista.*;

public class AccionBotonFacturas implements ActionListener {
	
	public void actionPerformed(ActionEvent e) {
		
		LaminaPrincipal.PanelCentro.removeAll();
		JTable Table = new JTable();
		Table = ElejirTabla.Elige("FACTURAS");
		//Table.setBounds(30, 30, 1200, 800);
		
		Table.setFont(new Font("Serif", Font.PLAIN, 18));
		Table.setRowHeight(25);
		
		Table.getColumnModel().getColumn(0).setPreferredWidth(10);
		Table.getColumnModel().getColumn(1).setPreferredWidth(100);
		Table.getColumnModel().getColumn(2).setPreferredWidth(200);
		Table.getColumnModel().getColumn(3).setPreferredWidth(100);
		Table.getColumnModel().getColumn(4).setPreferredWidth(30);
		Table.getColumnModel().getColumn(5).setPreferredWidth(80);
		

		JScrollPane sc = new JScrollPane(Table);
		sc.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);// ELEJIMOS CUANDO APARECE EL SCROLL
		sc.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		sc.setPreferredSize(new java.awt.Dimension(1600, 800));
		LaminaPrincipal.PanelCentro.add(sc, BorderLayout.CENTER);
		
		JButton EditarCliente = new JButton("Editar Factura");
		LaminaPrincipal.PanelCentro.add(EditarCliente, BorderLayout.SOUTH);
		
		LaminaPrincipal.PanelCentro.revalidate();
		LaminaPrincipal.PanelCentro.repaint();
	}
	
	

}


