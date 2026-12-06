import java.util.Scanner;
public class MultiDimensionalArray
{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the array size");
    int n = sc.nextInt();
    int[] arr = new int[n];
    System.out.println("Enter the array elm");
    for(int i = 0; i<n; i++){
      arr[i] = sc.nextInt();
    }

    System.out.println("Target : ");
    int target = sc.nextInt();

    int ans = 0;
    for(int i=0; i<n; i++){
      { 
        for(int j=i+1; j<n; j++){
          for(int k=j+1; k<n; k++){
            if(arr[i]+arr[j]+arr[k]==target){
            ans++;
          }
          }
        }
      }
      System.out.println(ans);
    }
}
}