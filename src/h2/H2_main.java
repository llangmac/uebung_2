package h2;

import java.util.ArrayList;
import java.util.random.RandomGenerator;

public class H2_main {

    //Init
    static int i, j, k, min, max = 0;

    //main-Method
    public static void main(String[] args) {

        //Declare random integer inputs für i, j, k
        i = RandomGenerator.getDefault().nextInt(10);
        j = RandomGenerator.getDefault().nextInt(10);
        k = RandomGenerator.getDefault().nextInt(10);

        //Create Arraylist to loop through in for-Loop
        ArrayList<Integer> intList = new ArrayList<>();
        intList.add(i);
        intList.add(j);
        intList.add(k);

        //Print Original Integers
        System.out.println("\n" + "Integers to sort: " + intList);

        //Sort the Array
        intList.sort(null);
        max = intList.getLast();
        min = intList.getFirst();

        //Format and print the min, max output
        System.out.println("Min value: " + min);
        System.out.println("Max value: " + max + "\n");
        System.out.println("Sorted Input: " + intList);
    }
}
