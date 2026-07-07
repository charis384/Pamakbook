
public class ClosedGroup extends Group {
	private int counter=0;
	
	public ClosedGroup(String name, String description) {
		super(name, description);
		
		this.counter=0;
	} 
	
	public Boolean addamember(User u) //use of (return;) in the method to end it 
	{
		
		
		if (counter==0)
		{
			super.addamember(u);
			counter++;
			return true;
		}
		else
		{
			
			for(User user : this.members)
			{
				if (user.isafriend(u) && u!=user)
				{
					super.addamember(u);
					counter++;
					return true;
				}
			}
			
		}
		
		System.out.println("FAILED: " + u.getName() + " cannot be enrolled in group " + this.name);
		return false;
	}
	

}
