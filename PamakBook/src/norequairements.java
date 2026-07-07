import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class norequairements extends JFrame {

	private JPanel panel;
	private JTextField namef;
	
	
	
	public norequairements (String name)
	{
		
		panel = new JPanel();
		
		namef = new JTextField("Doesn't meet the requirements to join the group " + name );
		namef.setEditable(false);
		
		panel.add(namef);
		
		
		
		this.setContentPane(panel);
		
		this.setVisible(true);
		this.setSize(400, 200);
		this.setTitle("Message");

	}
}
