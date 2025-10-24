package HierarchicalClustering.DataProcessing;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import HierarchicalClustering.Structures.DoubleVector;



public class ReadCSV {
@SuppressWarnings("finally")
public static ArrayList<DoubleVector> getDataFromCSV(String pathToFile){
    String line;
    BufferedReader read;
	String[] filas;
	ArrayList<DoubleVector> datos = new ArrayList<DoubleVector>();
	try {
		read = new BufferedReader(new FileReader(pathToFile));
		line = read.readLine(); // this kills any and all headers. If there were no headers then oopsie.
    	while( (line = read.readLine()) != null) {			
				filas = line.split(",");
				if (line.length() > 0) {
					// this initializes the super di duper di appropriately name ArrayList for Doubles, datoss and fills it with doubles
					// those doubles are then stored in a doubleVector
					ArrayList<Double> datoss = new ArrayList<>();
					for (int i = 1; i < filas.length; i++) {
						Double d = Double.parseDouble(filas[i]);
						datoss.add(d);
					}
					datos.add(new DoubleVector(datoss));
					
				}//fin if
		}		//fin while
		      read.close();}
		      //fin try
		catch (IOException e) {
				// e.printStackTrace();
			}
		finally {
		// System.out.println(datos.size());
			return datos;
		}//fin finally
	}
}