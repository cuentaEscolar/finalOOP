package HierarchicalClustering.Structures;
import java.util.ArrayList;
import java.util.HashSet;

public class Cluster<T> {
    String condition;
    ArrayList<Cluster<T>> subClusters;
    HashSet<T> elements;

    public String toString(){
        String s = String.format("{\"condition\":\"%s\",", condition);
        // if (subClusters==null) {
            s += String.format("\"elements\":[");
            for (T e: elements) s+= e +",";
            s += "\b ";
            s+="],";
        // }
        if (subClusters!=null) {
            s += String.format("\"subClusters\":[");
            for (Cluster<T> t : subClusters) s += String.format("%s,",t);
            s += "\b ";
            s += "],";
        }
        // eliminating the last comma
        s += "\b ";
        return s + "}";
    }
    public static <E> ArrayList<Cluster<E>> Clusterize(ArrayList<E> data){
        ArrayList<Cluster<E>> Clusters = new ArrayList<>();    
        for (E pieceOfData : data) {
            // ArrayList<T> element  = new ArrayList<>();
            HashSet<E> SetOfVec = new HashSet<>();
            SetOfVec.add(pieceOfData);
            Clusters.add(new Cluster<E> (SetOfVec) );
        }
        return Clusters;
    }
    // public Cluster<DoubleVector>(HashSet<DoubleVector> becky){
        
    // }
    public void setElements(HashSet<T> elements) {
        this.elements = elements;
    }
    // public Group(String id){
    //     Group(id, new ArrayList<T>());
    // }
    public Cluster(HashSet<T> elements){
        setElements(elements);
    }

    public static double DoubleMaxDistance(Cluster<Double> A, Cluster<Double> B){
        double curMax = -Double.MAX_VALUE;
        for (Double a : A.elements) {
            for (Double b : B.elements) {
                curMax = curMax < Math.abs(a - b) ? Math.abs(a - b) : curMax;
        }
        }
        return curMax;
    }
    public static double DoubleVectorMaxDistance(Cluster<DoubleVector> A, Cluster<DoubleVector> B){
        double curMax = -Double.MAX_VALUE;
        for (DoubleVector a : A.elements) {
            for (DoubleVector b : B.elements) {
                curMax = curMax < Math.abs(DoubleVector.distance(a, b)) ? Math.abs(DoubleVector.distance(a, b)) : curMax;
        }
        }
        return curMax;
    }
    // public static double MaxDistance(Cluster)
    public void setCondition(String condition) {
        this.condition = condition;
    }
    public static <E> Cluster<E> merge(Cluster<E> A, Cluster<E> B){
        // id = id + B.id;
        // String newId = A.id + B.id;
        HashSet<E> newElements = new HashSet<>();
        for (E e : A.elements) newElements.add(e);
        for (E e : B.elements) newElements.add(e);
        Cluster<E> C = new Cluster<E>(newElements);
        C.subClusters = new ArrayList<>();
        C.subClusters.add(A); C.subClusters.add(B);
        return C;
    }
}
