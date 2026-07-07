import java.io.Serializable;
import java.util.ArrayList;

public class Group implements Serializable{
	protected String name;
	private String description;
	protected ArrayList<User> members ;
	
	
	
	
	
	
	public Group(String name, String description) {
		this.name = name;
		this.description = description;
		
		members = new ArrayList<User>();
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	
	
	
	
	
	
	public boolean isamember(User u)
	{
		for (User user : this.members)
		{
			if (user==u)
				return true;
		}
		return false;
	}
	
	public Boolean addamember(User u)
	{
		
			if (!this.isamember(u))
			{
				this.members.add(u);
				u.addtoagroup(this);
				
				System.out.println(u.getName() + " has been successfully enrolled in group " + this.name);
				return true;
			}
			else
				return false;
		
	}
	
	
	
	
	public void printmembers()
	{
		System.out.println("*******************************");
		System.out.println("Members of group" + this.name);
		System.out.println("*******************************");
		
		for(int i=0;i<this.members.size();i++)
		{
			System.out.println((i+1) + ": " + this.members.get(i).getName());
		}
		System.out.println("-----------------------------");
	}
	
	
	
	

}
