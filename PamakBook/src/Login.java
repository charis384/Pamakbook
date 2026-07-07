import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.*;

import javax.swing.*;


public class Login extends JFrame {
	private JPanel panel;
	private JTextField namef,emailf;
	private JButton pagebtn;
	private JButton infectionsbtn;
	private JButton newuserbtn;
	
	private ArrayList<User> users ; 
	private ArrayList<Group> groups;
	
	
	
	
	public Login(ArrayList<User> users, ArrayList<Group> groups)  {
		this.users = users;
		this.groups = groups;
		
		panel = new JPanel();
		
		pagebtn = new JButton("Enter User Page");
		
		namef = new JTextField("user name");
		
		emailf = new JTextField("user email");
		
		newuserbtn = new JButton("New User");
		
		infectionsbtn = new JButton("Show Potential Infections");
		
		panel.add(newuserbtn);
		panel.add(namef);
		panel.add(emailf);		
		panel.add(pagebtn);
		panel.add(infectionsbtn);
		
		
		
		ButtonListener listener = new ButtonListener();
		
		newuserbtn.addActionListener(listener);
		pagebtn.addActionListener(listener);
		infectionsbtn.addActionListener(listener);
		
		this.setContentPane(panel);
		
		this.setVisible(true);
		this.setSize(350, 200);
		this.setTitle("Είσοδος Χρήστη");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	
	
	
	
	
	class ButtonListener implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			
			if(e.getSource() == newuserbtn)
			{
				if(finduser() == null)
				{
					User u = new User(namef.getText(), emailf.getText());
					users.add(u);
					
					
					
					
				}
				else
				{
					new alreadytaken(namef.getText());
				}
				return;
			}

				
			
			for (User u : users)
			{
				if (namef.getText().equals(u.getName()))
				{
					if(e.getSource() == pagebtn)
					{
						new Userpage(u, users , groups);
						dispose();
					}
					else
					{
						new InfectionPage(u,users);
						dispose();
					}
					
					return;
				}
			}
			
			new notfound(namef.getText());
			
			
		}
		
	}
	
	
	
	public User finduser()
	{
		for (User u : users)
		{
			if (namef.getText().equals(u.getName()))
			{
				return u;
			}
		}
		return null;
	}
	
	
	
	
	
	
	
	
	

}
