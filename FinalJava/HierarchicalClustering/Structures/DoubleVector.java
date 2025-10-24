package HierarchicalClustering.Structures;

import java.util.ArrayList;
// import java.util.Vector;

public class DoubleVector {
    ArrayList<Double> elements;
    public DoubleVector(ArrayList<Double> elements){
        this.elements = elements;
    }
    public void add( Double e){
        elements.add(e);

    }
    public String toString(){
        String res = " [ ";
        for (Double d : elements) {
            res += d + ", ";
        }
        res += "\b\b ]";

        return res;
    }
    public double length(){
        if (size() == 0) return 0;
        double acc = 0;
        for (Double e : elements) {
            acc += e*e;
        }
        return Math.sqrt(acc);
    }
    public long size(){return elements.size();}
    public Double get(int i){return elements.get(i);}

    public static DoubleVector add(DoubleVector a, DoubleVector b){
          DoubleVector c = new DoubleVector(new ArrayList<>());
        for (int i = 0; i < a.size(); i++) c.add(a.get(i) + b.get(i));
        
        return c;
    }
     public static DoubleVector subtract(DoubleVector a, DoubleVector b){
          DoubleVector c = new DoubleVector(new ArrayList<>());
        for (int i = 0; i < a.size(); i++) {
            c.add(a.get(i) - b.get(i));
        }
        return c;
    }
    public static Double distance(DoubleVector a, DoubleVector b)  {
      if (a.size() != b.size()) return Double.MAX_VALUE;
      return subtract(a, b).length();
    }
}
