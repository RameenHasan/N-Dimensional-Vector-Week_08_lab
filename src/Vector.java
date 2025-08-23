import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
public class Vector implements Cloneable, Iterable<Double> {
    private ArrayList<Double> vectors;   //stores vectors(numbers)

    //constructor
    public Vector(int length) {
        this.vectors = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            vectors.add(0.0);
        }

    }

    //get method
    public double get(int index) {
        return vectors.get(index);
    }

    //set method
    public void set(int index, double value) {
        vectors.set(index, value);
    }

    //dimension of vector
    public int length() {
        return vectors.size();
    }

    //add another vector of same dimension
    public Vector add(Vector other) {
        if (this.length() != other.length()) {
            System.out.println("Vectors must have the same dimension");
        }
        Vector result = new Vector(this.length());
        for (int i = 0; i < this.length(); i++) {
            result.set(i, this.get(i) + other.get(i));
        }
        return result;
    }



        //equal() method
        @Override
        public boolean equals (Object o){
            if (this == o) {
                return true;
            }
            if (!(o instanceof Vector)) return false;
            Vector other = (Vector) o;
            return Objects.equals(this.vectors, other.vectors);
        }

        //clone() method
        @Override
        public Vector clone () {
            Vector copy = new Vector(this.length());
            // Use index-based loop to copy elements
            for (int i = 0; i < this.length(); i++) {
                copy.set(i,this.get(i));
            }
            return copy;
        }

        //toString method
        @Override
        public String toString () {
            return "Vector " + vectors.toString();
        }

        // Iterator for for-each loop
        @Override
        public Iterator<Double> iterator () {
            return vectors.iterator(); // ArrayList already provides an iterator
    }

}
