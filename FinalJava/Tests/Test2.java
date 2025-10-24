package Tests;

import HierarchicalClustering.HierarchicalClustering;

import HierarchicalClustering.Structures.Cluster;
import HierarchicalClustering.Structures.DoubleVector;
public class Test2 {
    public static void main(String[] args) {
        Cluster<DoubleVector> daCluster = HierarchicalClustering.DoubleVectorCompleteLinkageFromCSV("Tests/flores.csv");
        System.out.println(daCluster);
    }
}
