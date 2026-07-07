import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class InfectionPage extends JFrame {
	private JPanel panel;
    private JTextArea displayArea;
    private JButton backbtn;
    private ArrayList<User> users;
    private ArrayList<Group> groups;
	
	public InfectionPage(User infectedUser, ArrayList<User> users)
	{
		
		this.users = users;
		this.groups = groups;
		
		panel = new JPanel();
		
		displayArea = new JTextArea();
		displayArea.setEditable(false); // Read-only
		
		StringBuilder sb = new StringBuilder();
        
        sb.append("**********************************************************************\n");
        sb.append(infectedUser.getName() + " has been infected. The following users have to be tested\n");
        sb.append("**********************************************************************\n");
		
        ArrayList<User> riskyUsers = infectedUser.infected();
        
        for (User u : riskyUsers) {
            sb.append(u.getName() + "\n");
        }
        
        displayArea.setText(sb.toString());
        
        
        
        backbtn = new JButton("Back to Login Screen");
        
        panel.add(displayArea);
        panel.add(backbtn);
        
        
        ButtonListener listener = new ButtonListener();
        backbtn.addActionListener(listener);
		
		this.setContentPane(panel);
		
		this.setVisible(true);
		this.setTitle("Πιθανή Μετάδοση Ιού");
        this.setSize(400, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	
	class ButtonListener implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource()==backbtn)
			{
				new Login(users, groups);
				dispose();
			}
		}
	}
}
