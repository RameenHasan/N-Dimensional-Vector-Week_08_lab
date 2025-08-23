public class Main {
    public static void main(String[] args){
        Vector v1 = new Vector(3);
        v1.set(0,2.0);
        v1.set(1,9.0);
        v1.set(2,3.0);
        Vector v2 = new Vector(3);
        v2.set(0,1.0);
        v2.set(1,2.0);
        v2.set(2,3.0);


        //printing
        System.out.println("Vector v1 = " +v1);
        System.out.println("Vector v2 = " +v2);

        //adding
        Vector v3 = v1.add(v2);
        System.out.println("Addition = " +v3);

        //equality
        System.out.println("is v1 equal to v2 : "+v1.equals(v2));

        //cloning
        Vector v4 = v1.clone();
        System.out.println("copy vector of v1 = " +v4);
        Vector v5 = v2.clone();
        System.out.println("copy vector of v2 = " +v5);

        //updating element
        v1.set(2,9.0);

        //looking for an element at index
        System.out.println("Value is : " +v1.get(0));
       // v2.set(4,0.0);       //error will occur



        //printing elements to check what values for inside the vector
        System.out.print("v1 elements: ");
        for (double d : v1) {
            System.out.print(d + "," );
        }

        System.out.print("\nv2 elements: ");
        for (double d : v2) {
            System.out.print(d + "," );
        }

    }
}