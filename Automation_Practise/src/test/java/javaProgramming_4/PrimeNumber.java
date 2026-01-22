package javaProgramming_4;

public class PrimeNumber {

    public static void main(String[] args) {

        int num = 3;

        if (num > 1) {
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    System.out.println("Its not prime number");
                    return;
                }
            }

            System.out.println("Its prime number");

        } 
        else {
            System.out.println("Its not prime number");
        }
    }
}
