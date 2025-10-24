package HierarchicalClustering;
import java.util.ArrayList;

import HierarchicalClustering.DataProcessing.ReadCSV;
import HierarchicalClustering.Structures.Cluster;
import HierarchicalClustering.Structures.DoubleVector;

public class HierarchicalClustering<T> {
    public static Cluster<DoubleVector> DoubleVectorCompleteLinkageFromCSV(String pathToFile){
        return HierarchicalClustering.DoubleVectorCompleteLinkage(Cluster.Clusterize(ReadCSV.getDataFromCSV(pathToFile)));
    }
    public static  Cluster<DoubleVector> DoubleVectorCompleteLinkage(ArrayList<Cluster<DoubleVector>> Clusters){
        if (Clusters.size() == 0) return null;
        if (Clusters.size() == 1) return Clusters.get(0);
        if (Clusters.size() == 2) return Cluster.merge(Clusters.get(0), Clusters.get(1));
        ArrayList<Cluster<DoubleVector>> HC = Clusters;
        while (HC.size() != 1){
            // ArrayList<ArrayList<Double>> curProximityMatrix = MaxProximityMatrix(HC);
            Double min = Double.MAX_VALUE;
            int xM = -1;
            int yM = -1;
            for (int i = 0; i < HC.size(); i++) 
            for (int j = 0; j < HC.size(); j++) {
                if (i==j) {continue;};
                if (Cluster.DoubleVectorMaxDistance(HC.get(i),HC.get(j))  < min ) {
                    min = Cluster.DoubleVectorMaxDistance(HC.get(i),HC.get(j) );
                    xM = i; yM = j;
                    // System.out.println("" + xM + ", " + yM);
                }
            }
            // System.out.println("" + xM + ", " + yM + " min: "+ min);
            Cluster<DoubleVector> a = HC.get(xM);
            Cluster<DoubleVector> b = HC.get(yM);
            HC.remove(a); HC.remove(b);
            // System.out.println(""+HC.size());
            Cluster<DoubleVector> merged = Cluster.merge(a, b);
            merged.setCondition("" + min/2);
            HC.add(merged);

        // return min;
        } 
        return HC.get(0);
    }

    public static  Cluster<Double> DoubleCompleteLinkage(ArrayList<Cluster<Double>> Clusters){
        if (Clusters.size() == 0) return null;
        if (Clusters.size() == 1) return Clusters.get(0);
        if (Clusters.size() == 2) return Cluster.merge(Clusters.get(0), Clusters.get(1));
        ArrayList<Cluster<Double>> HC = Clusters;
        while (HC.size() != 1){
            // ArrayList<ArrayList<Double>> curProximityMatrix = MaxProximityMatrix(HC);
            Double min = Double.MAX_VALUE;
            int xM = -1;
            int yM = -1;
            for (int i = 0; i < HC.size(); i++) 
            for (int j = 0; j < HC.size(); j++) {
                if (i==j) {continue;};
                if (Cluster.DoubleMaxDistance(HC.get(i),HC.get(j))  < min ) {
                    min = Cluster.DoubleMaxDistance(HC.get(i),HC.get(j) );
                    xM = i; yM = j;
                    // System.out.println("" + xM + ", " + yM);
                }
            }
            // System.out.println("" + xM + ", " + yM + " min: "+ min);
            Cluster<Double> a = HC.get(xM);
            Cluster<Double> b = HC.get(yM);
            HC.remove(a); HC.remove(b);
            // System.out.println(""+HC.size());
            Cluster<Double> merged = Cluster.merge(a, b);
            merged.setCondition("" + min/2);
            HC.add(merged);

        // return min;
        } 
        return HC.get(0);
    }

}
