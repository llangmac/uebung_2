package h3;

import java.util.random.RandomGenerator;

public class H3_main {

    static int i, j, k;

    public static void main(String[] args) {

        //Generate random numbers for i, j
        i = RandomGenerator.getDefault().nextInt(400);
        j = RandomGenerator.getDefault().nextInt(400);

        //Starting values of both variables printed
        System.out.println("\n" + "Starting value for i: " + i + " and for j: " + j);

        //k is set to -10
        k = -10;

        //Expressions from the exercise

        //Exp. 1 == true
        if(i>j) {
            //Exp. 2 && Exp. 3 == true
            if(i > 200 && j > 100) {
                k = 3;
            }
            //Exp. 2 == true && Exp. 3 == false (statement before)
            else if(i > 200) {
                k = 2;
            }
            //Exp. 2 && Exp. 3 == false
            else {
                k = 1;
            }
        }
        //All expressions wrong
        else if(!(i > 200) && !(j > 100)) {
            k = 4;
        }

        //Print value of k
        System.out.println("Value of k: " + k);
    }
}
