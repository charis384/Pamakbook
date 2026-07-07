import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class alreadytaken extends JFrame {

	private JPanel panel;
	private JTextField namef;
	
	
	
	public alreadytaken (String name)
	{
		
		panel = new JPanel();
		
		namef = new JTextField("User name " + name + " already taken" );
		namef.setEditable(false);
		
		panel.add(namef);
		
		
		
		this.setContentPane(panel);
		
		this.setVisible(true);
		this.setSize(400, 200);
		this.setTitle("Message");

	}
}
