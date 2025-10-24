package Tests;

import java.util.ArrayList;
import java.util.HashSet;

import HierarchicalClustering.HierarchicalClustering;
import HierarchicalClustering.Structures.Cluster;

public class Test1 {
    public static void main(String[] args) {

        HashSet<Double> dummy = new HashSet<>();
        dummy.add(1.0);dummy.add(1.0);dummy.add(3.0);
        Cluster<Double> a = new Cluster<>(dummy);

        dummy = new HashSet<>();
        dummy.add(3.0);
        Cluster<Double> b = new Cluster<Double>(dummy);
        // Cluster<Double> ab = Cluster.merge(a,b);
        // System.out.println(Cluster.MaxDistance(a, b));
        dummy = new HashSet<>();
        dummy.add(6.0);
        Cluster<Double> c = new Cluster<>(dummy);
        // Cluster<Double> d = Cluster.merge(c, ab);
        // System.out.println(d);
        ArrayList<Cluster<Double>> arr = new ArrayList<>(); arr.add(a);arr.add(b); arr.add(c);
        Cluster<Double> d = HierarchicalClustering.DoubleCompleteLinkage(arr);
        System.out.println(d);
        // ArrayList<TaggedData<Float>> taggedData = CSVReader.getTaggedDataFromCSV(csvFile);
        // ArrayList<Cluster<TaggedData<Float>>> clusters = Clusterize.dataToClusters(taggedData);

    }
}
