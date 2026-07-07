import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class alreadyfriends extends JFrame {

	private JPanel panel;
	private JTextField namef;
	
	
	
	public alreadyfriends (String name)
	{
		
		panel = new JPanel();
		
		namef = new JTextField("Already friends with " + name );
		namef.setEditable(false);
		
		panel.add(namef);
		
		
		
		this.setContentPane(panel);
		
		this.setVisible(true);
		this.setSize(400, 200);
		this.setTitle("Message");

	}
	
	
	
}
