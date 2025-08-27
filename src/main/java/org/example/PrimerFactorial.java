package org.example;

public class PrimerFactorial {

    public static int Factorial(int num) {
        int factorial = 1;

        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }
        return factorial;
    }
    public static void main(String[] args) {
        System.out.println(Factorial(4));
        System.out.println(Factorial(8));
    }
}

