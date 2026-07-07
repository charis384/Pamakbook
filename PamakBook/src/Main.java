import java.util.*;

public class Main {

	public static void main(String[] args) {
		
		User u1 = new User("Makis", "iis2598@uom.edu.gr");
		User u2 = new User("Petros", "ics2524@uom.edu.gr");
		User u3 = new User("Maria", "iis2512@uom.edu.gr");
		User u4 = new User("Gianna", "iis25133@uom.edu.gr");
		User u5 = new User("Nikos", "dai1758@uom.edu.gr");
		User u6 = new User("Babis", "ics25104@uom.edu.gr");
		User u7 = new User("Stella", "dai1827@uom.edu.gr");
		//User u8 = new User("Eleni", "ics2586@gmail.com");
		
		ArrayList<User> users = new ArrayList<>();
		users.add(u1);
		users.add(u2);
		users.add(u3);
		users.add(u4);
		users.add(u5);
		users.add(u6);
		users.add(u7);
		
		
		
		
		
		Group g1 = new Group("WebGurus","A group for web passionates");
		ClosedGroup g2 = new ClosedGroup("ExamSolutions","Solutions to common examquestions");
		
		ArrayList<Group> groups = new ArrayList<>();
		
		groups.add(g1);
		groups.add(g2);
		
		
		u1.addafriend(u2);
		u1.addafriend(u5);
		u5.addafriend(u6);
		u3.addafriend(u4);
		u3.addafriend(u2);
		u4.addafriend(u6);
		u5.addafriend(u3);
		u1.addafriend(u6);
		u5.addafriend(u2);
		u7.addafriend(u1);
		
		
		
		u5.printcommonfriends(u4);
		u1.printcommonfriends(u5);
		
		u1.printfriends();
		u3.printfriends();
		
		g1.addamember(u4);
		g1.addamember(u3);
		g1.addamember(u2);
		g2.addamember(u4);
		g2.addamember(u5);
		g2.addamember(u6);
		g2.addamember(u5);
		
		u4.printgroups();
		
		
		g1.printmembers();
		g2.printmembers();
		
		u4.printinfected();
		
		
		
		
		// Post for Petros
		Calendar c = new GregorianCalendar(2025, 2, 12, 17, 40, 25);
		Date date = c.getTime();
	    new Post(date,"Γνωρίζει κανείς πώς γράφουμε εξετάσεις στην Java;",u5);

	    // Post for Maria
	    c.set(2025, 2, 12, 17, 41, 10);
		date = c.getTime();
	    new Post(date, "Grafoume eksetaseis sto ergastirio.",u3);


	    // Post for Nikos 
	    c.set(2025, 2, 12, 17, 42, 10);
		date = c.getTime();
	    new Post(date, "Ναι.Επίσης, έχουμε ανοιχτά βιβλία",u2);
	
		
		
		new Login(users,groups);
		
	}

}
