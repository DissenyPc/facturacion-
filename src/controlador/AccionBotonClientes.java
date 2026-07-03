package controlador;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import vista.LaminaPrincipal;

public class AccionBotonClientes implements ActionListener {
	
	public void actionPerformed(ActionEvent e) {
		
		LaminaPrincipal.PanelCentro.removeAll();
		JTable Table = new JTable();
		Table = ElejirTabla.Elige("CLIENTES");
		
		//Table.setBounds(30, 30, 1200, 800);
		
		Table.setFont(new Font("Serif", Font.PLAIN, 16));
		Table.setRowHeight(25);
		
		Table.getColumnModel().getColumn(0).setPreferredWidth(20);
		Table.getColumnModel().getColumn(1).setPreferredWidth(100);
		Table.getColumnModel().getColumn(2).setPreferredWidth(250);
		Table.getColumnModel().getColumn(3).setPreferredWidth(250);
		Table.getColumnModel().getColumn(4).setPreferredWidth(250);
		Table.getColumnModel().getColumn(5).setPreferredWidth(120);
		Table.getColumnModel().getColumn(6).setPreferredWidth(90);
		Table.getColumnModel().getColumn(7).setPreferredWidth(100);
		Table.getColumnModel().getColumn(8).setPreferredWidth(50);
		

		JScrollPane sc = new JScrollPane(Table);
		//sc.setPreferredSize(new java.awt.Dimension(1600, 800));
		sc.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);// ELEJIMOS CUANDO APARECE EL SCROLL
		sc.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		LaminaPrincipal.PanelCentro.add(sc, BorderLayout.CENTER);
		
		JButton EditarCliente = new JButton("Editar Cliente");
		LaminaPrincipal.PanelCentro.add(EditarCliente, BorderLayout.SOUTH);
		
		LaminaPrincipal.PanelCentro.revalidate();
		LaminaPrincipal.PanelCentro.repaint();
	}
	
	

}
