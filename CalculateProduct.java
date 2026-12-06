import java.util.Scanner;

public class CalculateProduct {
    public static int Calculate(int a, int b){
        int product = a*b;
        System.out.println("Product of 2 number :"+ product);
        return product;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number :");
        int a = sc.nextInt();

        System.out.println("Enter second number :");
        int b = sc.nextInt();

        Calculate(a,b);
    }
}
