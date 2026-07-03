package vista;

import javax.swing.JFrame;

public class MarcoPrincipal extends JFrame {

		
	public MarcoPrincipal() {
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(30,30,500,500);
		this.setExtendedState(this.MAXIMIZED_BOTH);
		
		
		LaminaP = new LaminaPrincipal();
		add(LaminaP);
		
	}
	
	public static LaminaPrincipal LaminaP;
	
}
