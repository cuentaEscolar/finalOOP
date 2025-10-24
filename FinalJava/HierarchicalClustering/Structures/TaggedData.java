package HierarchicalClustering.Structures;

import java.util.ArrayList;
import java.util.List;

public class TaggedData<T> {
	// por Ximena
	
		    private String col1;
		    private ArrayList<Double> datoss;
		    private ArrayList<TaggedData> listaa;

		    
		    public TaggedData(String col1, ArrayList<Double> datoss) {
		    	this.col1 = col1;
		    	this.datoss = datoss;
		    }
		    
		    public List<Double> getData() {
		        return datoss;
		    }
		    
		    public String getId() {
		        return col1;
		    }

			public static void add(TaggedData data ) {
				data.add(data);
			}
		    
		

	}