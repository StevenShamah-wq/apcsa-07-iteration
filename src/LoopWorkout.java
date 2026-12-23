public class LoopWorkout {
    public static void main(String[] args) {
        // 1. In src/LoopWorkout.java print 1 to 20 on one line, then 20 down to 1, with for loops.
        // This will run 20 times
        for (int a = 20; a <= 20 && a > 0; a--) {
            System.out.println(a + " ");
        }
        System.out.println();
        //This will also run 20 times
        for (int a = 20; a <= 20 && a > 0; a--) {
            System.out.print(a + " ");
        }
        System.out.println();
        // 2. Print the multiples of 5 from 5 to 100, then the odd numbers from 1 to 19.
        // This will run 2o times
        for (int a = 5; a <= 100; a+=5 ) {
            System.out.print(a + " ");
        }
        System.out.println();
        System.out.println("Celcius" + "\tFarenheit");
        // 3. Print a Celsius to Fahrenheit table for 0 to 100 by 10, using F = C * 9 / 5 + 32.
        // This will run 101 times.
        for (int c = 0; c >= 0 && c <= 100; c++) {
            int f = c * (9/5) + 32;
            System.out.println(c + "\t" + f);
        }
        // 4. Rewrite the Celsius loop as a while loop with the same output. Comment on which reads
        //    better.
        // for loop is better, because not only is it cleaner but because we knwo the number of outputs
        // This will run 101 times
        int c = 0;
        while (c >= 0 && c <= 100) {
        int f = c * (9/5) + 32;
            System.out.println(c + "\t" + f);
            c++;   
        }
        // 5. Before you run each loop, write in a comment how many times its body will run.
    }
}
