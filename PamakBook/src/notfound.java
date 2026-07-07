import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

import javax.swing.*;

public class notfound extends JFrame {
	private JPanel panel;
	private JTextField namef;
	
	
	
	public notfound (String name)
	{
		
		panel = new JPanel();
		
		namef = new JTextField("User " + name + " Not Found" );
		namef.setEditable(false);
		
		panel.add(namef);
		
		
		
		this.setContentPane(panel);
		
		this.setVisible(true);
		this.setSize(400, 200);
		this.setTitle("Message");

	}

}
