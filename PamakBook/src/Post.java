import java.io.Serializable;
import java.util.Date;

public class Post implements Serializable{
	private Date date;
	private String text;
	private User user;
	
	
	
	
	public Post(Date date,String text,User user) {
		this.date = date;
		this.text = text;
		this.user = user;
		user.addpost(this);
	}
	
	public Post(String text,User user) {
		this.date = new Date();	
		this.text = text;
		this.user = user;
		user.addpost(this);
	}




	public Date getDate() {
		return date;
	}




	public String getText() {
		return text;
	}




	public User getUser() {
		return user;
	}
	

}
