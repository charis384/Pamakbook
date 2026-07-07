import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import edu.uci.ics.jung.algorithms.layout.CircleLayout;
import edu.uci.ics.jung.algorithms.layout.Layout;
import edu.uci.ics.jung.algorithms.shortestpath.DistanceStatistics;
import edu.uci.ics.jung.graph.Graph;
import edu.uci.ics.jung.graph.UndirectedSparseMultigraph;
import edu.uci.ics.jung.visualization.VisualizationViewer;
import edu.uci.ics.jung.visualization.decorators.ToStringLabeller;



public class Graphinter extends JFrame {
	
	private JPanel panel;
	private JLabel label;
    private Graph<String, Integer> graph;
    private ArrayList<User> users;
    private int edgeCount = 0;
    private double diameter = 0;
    
    private VisualizationViewer<String, Integer> vv;
    private Layout<String, Integer> layout;
	
	
	public Graphinter(ArrayList<User> users) {
		panel = new JPanel();
		
		
		graph = new UndirectedSparseMultigraph<>();
		this.users = users;
		
		
		//vert
		for (User u : users) {
            graph.addVertex(u.getName());
        }
		
		//edges
		for (User u : users) 
		{
            
            ArrayList<User> friends = u.getFriends();
            
            if (friends != null) 
            {
                for (User u1 : friends) 
                {
                    if (graph.findEdge(u.getName(), u1.getName()) == null) 
                    {
                        
                        // Add the edge: (ID, User A, User B)
                    	edgeCount++;
                        graph.addEdge(edgeCount, u.getName(), u1.getName());
                        
                    }
                }
            }
        }
		
		
		// --- VISUALIZATION PART ---
		layout = new CircleLayout<String, Integer>(graph);
        layout.setSize(new Dimension(500, 500));
		
        vv = new VisualizationViewer<String, Integer>(layout);
        vv.setPreferredSize(new Dimension(650, 650));
        
        vv.getRenderContext().setVertexLabelTransformer(new ToStringLabeller());
        
        panel.add(vv, BorderLayout.EAST);
        
        
        //diameter
        diameter = DistanceStatistics.diameter(graph);
        
        
        

        label = new JLabel("Diameter=" + diameter);
        panel.add(label, BorderLayout.SOUTH);
        
        this.setContentPane(panel);
        
		this.setVisible(true);
		this.pack();
		this.setTitle("Friend Graph");
	}

}
