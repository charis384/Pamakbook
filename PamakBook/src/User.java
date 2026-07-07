import java.io.Serializable;
import java.util.*;


public class User implements Serializable{
	private String email;
	private String name;
	private ArrayList <User> friends ;
	private ArrayList <Group> groups ;
	private ArrayList <Post> posts ;
	
	
	public User( String name,String email) {
		if (email.endsWith("@uom.edu.gr") && (email.charAt(0)=='i' || email.charAt(0)=='d')
				&& (email.charAt(1)=='i' || email.charAt(1)=='c' || email.charAt(1)=='a')
				&& (email.charAt(2)=='s' || email.charAt(2)=='i') && email.length()>=17 && email.length()<=19) 
		{
			this.email = email;
			this.name = name;
			friends = new ArrayList<User>();
			groups = new ArrayList<Group>();
			posts = new ArrayList<Post>();
		}
		else
		{
			System.out.println("User " + name + " has not been created. Email format is not acceptable.");
			new fmailformat(name);
		}
		
		
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		
		this.email = email;
	}

	public String getName() {
		return name;
	}
	

	
	public ArrayList<User> getFriends() {
		return friends;
	}
	
	

	public ArrayList<Group> getGroups() {
		return groups;
	}

	public void setName(String name) {
		this.name = name;
	}

	

	public boolean isafriend(User u)
	{
		for(User user : this.friends  )
		{
			if(user == u)
				return true;
		}
		return false;
	}
	
	public void addafriend(User u)
	{
		if(!this.isafriend(u) &&  u != this)
		{
			this.friends.add(u);
			u.friends.add(this);
			
			System.out.println(this.name + " and " + u.name + " are now friends!");
		}
	}
	
	public ArrayList<User> commonfriends(User u)
	{
		ArrayList<User> list = new ArrayList<User>();
		
		for(User user : this.friends  )
		{
			if(u.isafriend(user))
			{
				list.add(user);
			}
		}
		
		return list;
	}
	
	public void addtoagroup(Group g)
	{
		this.groups.add(g);
	}
	
	
	public ArrayList<User> infected()
	{
		ArrayList<User> list = new ArrayList<User>();
		
		list.addAll(this.friends);
		
		for(User user : this.friends) //the friends of the infected
		{
			for (User u : user.friends)//the friends of the friends of the infected
			{
				if (!u.inlist(list) && this!=u)
				{
					list.add(u);
				}
			}
		}
		
		return list;
	}
	
	public boolean inlist(ArrayList<User> list)
	{
		for (User u : list)
		{
			if(this==u)
				return true;
		}
		
		return false;
	}
	
	public void addpost(Post p)
	{
		this.posts.add(p);
	}
	
	public ArrayList<Post> allposts()
	{
		ArrayList<Post> list = new ArrayList<Post>();
		
		for (User user : this.friends)
		{
			list.addAll(user.posts);
		}
		list.addAll(this.posts);
		
		
		for (int i=1; i <= list.size() ; i++)
		{
			for (int j=list.size()-1; j>=i ;j--)
			{
				if (list.get(j-1).getDate().before(list.get(j).getDate()))
				{
					Collections.swap(list, j, j-1);
				}
			}
		}
		
		
		
		return list;
	}
	
	
	public ArrayList<User> SuggestedFriends()
	{
		ArrayList<User> list = new ArrayList<User>();

		for (User u1 : this.friends)
		{
			for(User u2 : u1.friends )
			{
				if(!this.friends.contains(u2) && !this.equals(u2)&& !list.contains(u2))
				{
					list.add(u2);
				}
			}
		}
		
		
		return list;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void printInfo()
	{
		System.out.println("Name:" + name);
		System.out.println("Email: " + email );
	}
	
	public void printfriends()
	{
		int i=1;
		
		System.out.println("************************");
		System.out.println("Friends of " + this.name);
		System.out.println("************************");
		for(User u : friends)
		{
			System.out.println(i+": " + u.name);
			i+=1;
		}
		System.out.println("-----------------------");
		
	}
	
	public void printcommonfriends(User u)
	{
		int i=1;
		
		System.out.println("**************************************");
		System.out.println("Common friends of " + this.name + " and " + u.name);
		System.out.println("**************************************");
		for(User user : this.commonfriends(u) )
		{
			System.out.println( i + ": " + user.name);
			i+=1;
		}
		System.out.println("--------------------------------------");
		
	}
	public void printgroups()
	{
		int i=1;
		
		System.out.println("**************************************");
		System.out.println("Groups that " + this.name + " has been enrolled in");
		System.out.println("**************************************");
		
		for(Group g :groups)
		{
			System.out.println(i + ": " + g.getName());
		}
		
		System.out.println("--------------------------------------");
	}
	
	public void printinfected()
	{
		
		
		System.out.println("**************************************");
		System.out.println(this.name + " has been infected. The following users have to be tested ");
		System.out.println("**************************************");
		for(User user : this.infected() )
		{
			System.out.println( user.name);
			
		}
		
		
		System.out.println("--------------------------------------");
	}
	

}
