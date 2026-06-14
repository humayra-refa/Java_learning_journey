package cse;
import java.util.Scanner;

import java.sql.SQLOutput;

public class CWH_05_inputTaking {
    public static void main(String[] args) {
        System.out.println("Taking input from users : ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number 1 :");
        int a = sc.nextInt();
        System.out.println("Enter number 2 :");
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println("The sum of these numbers is :");
        System.out.println(sum);

    }
}
