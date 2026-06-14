package cse;
import java.util.Scanner;
public class CWH_exercise_1 {
    public static void main(String[] args) {
        System.out.println("Enter your marks :");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of subject 1 :");
        int a = sc.nextInt();
        System.out.println("Enter number of subject 2 :");
        int b = sc.nextInt();
        System.out.println("Enter number of subject 3 :");
        int  c = sc.nextInt();
        System.out.println("Enter number of subject 4 :");
        int d = sc.nextInt();
        System.out.println("Enter number of subject 5 :");
        int e = sc.nextInt();
        int sum = a+b+c+d+e;
        float percentage = sum/5.0f;
        System.out.println("The percentage of the marks is :");
        System.out.println(percentage +"%");
    }
}
