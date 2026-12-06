import java.util.*;

public class CalculateSum {
    public static int calculate(int a, int b){
        int sum = a + b;
        System.out.println("sum of 2 num is :"+sum);
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        calculate(a,b);

        
    }
    
}