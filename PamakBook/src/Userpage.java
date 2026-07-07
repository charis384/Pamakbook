import java.awt.event.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class Userpage extends JFrame {
	private JPanel panel;
    private JTextField namef;
    private JTextField emailf;
    private JTextField addff;
    private JButton backbtn;
    private JTextArea post ;
    private JButton postbtn, addfriendbtn;
    private JLabel t1,t2;
    private JTextArea postsarea,friendsarea;
    
    
    
    private DefaultListModel<String> model;
    private JScrollPane scrollPane;
    private JList<String> glist;
    
    private User u;
    private ArrayList<User> allUsers;
    private ArrayList<Group> groups;
    
	
	
	public Userpage(User u, ArrayList<User> allUsers, ArrayList<Group> groups)
	{
		this.u=u;
		this.allUsers = allUsers;
		this.groups = groups;
		
		panel = new JPanel();
		
		post = new JTextArea(8,15);
		
	
		
		t1 = new JLabel("Recent Posts by Friends");
		postsarea = new JTextArea(15,15);
		postsarea.setEditable(false);
		
		t2 = new JLabel("Suggested Friends");
		friendsarea = new JTextArea(3,3);
		friendsarea.setEditable(false);
		
		addff = new JTextField("User name");
		addff.setPreferredSize(new Dimension(75, 25));
		
		
		namef = new JTextField(u.getName());
		namef.setEditable(false);
		emailf = new JTextField(u.getEmail());
		emailf.setEditable(false);
		backbtn = new JButton("Back to Login Screen");
		
		postbtn = new JButton("Post");
		addfriendbtn = new JButton("Add a friend");
		
		
		glist = new JList<String>();

		
		model = new DefaultListModel<String>();
		glist.setModel(model);
		
		for (Group g : groups)
		{
			model.addElement(g.getName());
		}
		
		
		scrollPane = new JScrollPane(glist);
		scrollPane.setPreferredSize(new Dimension(250, 150));
		
		panel.add(namef);
		panel.add(emailf);
		panel.add(backbtn);
		
		panel.add(post);
		panel.add(postbtn);
		
		panel.add(Box.createRigidArea(new Dimension(1000, 20)));
		
		//add the posts
		ArrayList<Post> list = new ArrayList<Post>(u.allposts());
		SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss a");
		for (Post p : list) 
		{
			String dateString = d.format(p.getDate());
			
			String line = p.getUser().getName() + ", " + dateString + ", " + p.getText() + "\n";
			
			postsarea.append(line);
		}
		
		
		panel.add(t1);
		panel.add(postsarea);
		
		panel.add(Box.createRigidArea(new Dimension(1000, 20)));
		
		//add the friends
		ArrayList<User> listoffriends = new ArrayList<User>(u.SuggestedFriends());
		
		for (User u1 : listoffriends) 
		{
			
			
			 String line = u1.getName() +"\n";
			
			 friendsarea.append(line);
		}
		
		panel.add(t2);
		panel.add(friendsarea);
		
		
		panel.add(addff);
		panel.add(addfriendbtn);
		
		
		panel.add(scrollPane);
		
		ButtonListener listener = new ButtonListener();
		
	
		
		postbtn.addActionListener(listener);
		backbtn.addActionListener(listener);
		addfriendbtn.addActionListener(listener);
		
		ListListener listener2 = new ListListener();
		glist.addListSelectionListener(listener2);
		
		
		this.setContentPane(panel);
		
		this.setVisible(true);
		this.setSize(500, 800);
		this.setTitle("Σελίδα Χρήστη");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}

	
	class ButtonListener implements ActionListener{
		

		@Override
		public void actionPerformed(ActionEvent e) {
			
			
			if(e.getSource()==postbtn)
			{
				Post p;
				// 1. Check for empty text
		        String text = post.getText();
		        if(text.isEmpty()) return;

		        // 2. Create the Post 
		        p = new Post(new Date(),post.getText(),u);
		        
		        
		       
		        
		        // Update the GUI immediately 
		        SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss a");
		        String dateString = d.format(p.getDate());
		        
		        String line = u.getName() + ", " + dateString + ", " + p.getText() + "\n";
		        postsarea.insert(line, 0);
		        
		        // Clear the typing area
		        post.setText("");
		        
		        
				
				
			}
			else if (e.getSource()==backbtn)
			{
				new Login(allUsers, groups);
				dispose();
			}
			else
			{
				
				for (User u1 : allUsers)
				{
					if (addff.getText().equals(u1.getName()))
					{
						if (!u.isafriend(u1))
						{
							u.addafriend(u1);
							
							ArrayList<User> listoffriends = new ArrayList<User>(u.SuggestedFriends());
							
							for (User u2 : listoffriends) 
							{
								
								
								 String line = u2.getName() +"\n";
								
								 friendsarea.append(line);
							}
							
							addff.setText("");
							
							
							new Graphinter(allUsers);
							
							
							
							
							
						}
						else
							new alreadyfriends(addff.getText());
						
						return;
					}
					
				}
				new notfound(addff.getText());
			}
			
			
			
			
			
		}
	
	}
	
	class ListListener implements ListSelectionListener{

		@Override
		public void valueChanged(ListSelectionEvent e) {
			
			if(e.getValueIsAdjusting())
				return;
			
			String GroupName = glist.getSelectedValue();
			
	        if (GroupName == null) return;

	        Group Group = null;

	        for (Group g : groups) 
	        {
	            if (g.getName().equals(GroupName)) 
	            {
	                Group = g;
	                break;
	            }
	        }
	        
	        
	        	
	        
	        	
	        
	        if(Group.isamember(u))
	        {
	        	new alreadygroup(GroupName);
	        	return;
	        }
	        
	        if (!Group.addamember(u))
	        {
	        	new norequairements(GroupName);
	        	return;
	        }
	        else
	        {
	        	new joinedgroup(GroupName);
	        	
	        	
	    	}
	        	
	        
	        }
	        
	        
	        
	        
	        
	        
			
		}
}

