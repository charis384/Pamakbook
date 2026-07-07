import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class fmailformat extends JFrame {
	
	private JPanel panel;
	private JTextField namef;
	
	public fmailformat(String name)
	{
		panel = new JPanel();
		
		namef = new JTextField("User " + name + " has not been created. Email format is not acceptable." );
		namef.setEditable(false);
		
		panel.add(namef);
		
		
		
		this.setContentPane(panel);
		
		this.setVisible(true);
		this.setSize(400, 200);
		this.setTitle("Message");

	}

}
