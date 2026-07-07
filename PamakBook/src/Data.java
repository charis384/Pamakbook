import java.io.Serializable;
import java.util.ArrayList;

public class Data implements Serializable {
	
	private ArrayList<User> users;
    private ArrayList<Group> groups;
    private ArrayList<Post> posts;
	
	
	public Data() {
	
	    users = new ArrayList<>();
        groups = new ArrayList<>();
        posts = new ArrayList<>();
	}

}
