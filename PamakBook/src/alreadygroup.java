import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class alreadygroup extends JFrame {
	
	private JPanel panel;
	private JTextField namef;
	
	
	
	public alreadygroup (String name)
	{
		
		panel = new JPanel();
		
		namef = new JTextField("Already in the group " + name );
		namef.setEditable(false);
		
		panel.add(namef);
		
		
		
		this.setContentPane(panel);
		
		this.setVisible(true);
		this.setSize(400, 200);
		this.setTitle("Message");

	}
}
