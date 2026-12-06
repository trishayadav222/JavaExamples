// public class MultiDimensionalArray {
//     public static void main(String[] args){
//         //int[][] arr = new int[3][3];
//         int[][] arr = {{1,2,3}, {4,5,6}, {7,8,9}};
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }

// input ,output ,sum of 2d array
// import java.util.Scanner;
// public class MultiDimensionalArray{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int m = sc.nextInt();
//         int n = sc.nextInt();
//         int[][] arr = new int[m][n];
//         //input
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 arr[i][j]=sc.nextInt();
//             }
//         }
//         //output
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 System.out.print(arr[i][j]+ " ");
//             }
//             System.out.println();
//         }
//         int sum = 0;
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 sum += arr[i][j];
//             }
//         }
//         System.out.println("Sum: " + sum);
//     }
// }

// MAXIMUM Of 2D ARRAY
// import java.util.Scanner;
// public class MultiDimensionalArray{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int m = sc.nextInt();
//         int n = sc.nextInt();
//         int[][] arr = new int[m][n];

//         for(int i=0; i<m; i++){
//             for(int j=0; j<n; j++){
//                 arr[i][j] = sc.nextInt();
//             }
//         }
//         for(int i=0; i<m; i++){
//             for(int j=0; j<n; j++){
//                 System.out.print(arr[i][j]+ " ");
//             }
//             System.out.println("  ");
//         }
//         int max = arr[0][0];
//         for(int i =0; i<m; i++){
//             for(int j=0; j<n; j++){
//                 if(arr[i][j]>max){
//                     max =arr[i][j];
//                 }
//              }
//         }
//         System.out.println("Maximum: " + max);

//     } 
// }

// FIND THE ROW WITH MAXIMUM SUM
// import java.util.Scanner;
// public class MultiDimensionalArray{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int m = sc.nextInt();
//         int n = sc.nextInt();
//         int[][] arr = new int[m][n];
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 arr[i][j] = sc.nextInt();
//             }
//         }
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 System.out.print(arr[i][j]+" ");
//             }
//             System.out.println();
//         }
//         int maxSum = Integer.MIN_VALUE;
//         int row = -1;
//         for(int i =0; i<arr.length; i++){
//             int sum = 0;
//             for(int j=0; j<arr[0].length; j++){
//                 sum += arr[i][j];
//             }
//             if(sum > maxSum){
//                 maxSum = sum;
//                 row = i;
//             }
//         }
//         System.out.println(row+" "+maxSum);


//     }
// }
//sum of all elements of array
// public class MultiDimensionalArray
// {
// 	public static void main(String[] args) {
// 	    int[] arr = {1,2,5,6,3};
// 	    int sum =0;
// 	    for(int i = 0 ; i < arr.length; i++){
// 	        sum = sum + arr[i];
// 	    }
// 		System.out.println(sum);
		
// 	}
// }

//max value out of all the elements in the array
// public class MultiDimensionalArray
// {
//   public static void main(String[] args) {
//     int[] arr = {2,4,6,8,10};
//     int sum = 0;
//     for(int i=0; i<arr.length; i++){
//       if(arr[i]>sum){
//         sum = arr[i];
//       }
//     }
//     System.out.println(sum);
//   }
// }

// search the given elm X in the array . If present then return the index else return -1.

// import java.util.Scanner;

// public class MultiDimensionalArray
// {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);

//     System.out.println("Enter the Array size");
//     int n = sc.nextInt();
    
//     int[] arr = new int[n];

//     System.out.println("target");
//     int x = sc.nextInt();

//     //input array
//     System.out.println("Enter the array elements");
//     for(int i =0; i<n; i++){
//       arr[i] = sc.nextInt();
//     }
//     int ans = -1;
//     for(int i=0; i<arr.length; i++){
//       if(arr[i] == x){
//         ans = i;
//         break;
//       }   
//      }
//     System.out.println("Found " + x + " at index " + ans);
//   }
// }

// Count the number of occurrences of elm X in the array

// import java.util.Scanner;
// public class MultiDimensionalArray
// {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);

//     System.out.println("Enter the Array size");
//     int n = sc.nextInt();
    
//     int[] arr = new int[n];
    
//     System.out.println("target");
//     int x = sc.nextInt();
  
//     //input array
//     System.out.print("Enter the array elements");
//     for(int i =0; i<n; i++){
//       arr[i] = sc.nextInt();
//     }
//     int count = 0;
//     for(int i=0; i<arr.length; i++){
//       if(arr[i] == x){
//         count++;
//       }   
//      }
//     System.out.println("Count of " + x + " is " + count);
//   }
// }

// Check if the array is sorted or not
// import java.util.Scanner;
// public class MultiDimensionalArray
// {
//   public static void main(String[] args){
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter the array size");
//     int n = sc.nextInt();
//     int[] arr = new int[n];
//     System.out.println("Enter the array elm");
//     for(int i=0; i<n; i++){
//       arr[i]=sc.nextInt();
//     }
//     boolean isSorted = true;
//     for(int i=1; i<arr.length; i++){
//       if(arr[i]<arr[i-1]){
//         isSorted = false;
//         break;
//       }
//     }
//     System.out.println(isSorted);
//   }
// }

// #2
import java.util.Scanner;
public class MultiDimensionalArray{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the Array size");
    int n = sc.nextInt();
    
    int[] arr = new int[n];

    //input array
    System.out.print("Enter the array elements");
    for(int i =0; i<n; i++){
      arr[i] = sc.nextInt();
    }
     int n = arr.length;
     int left = 0, right=n-1;
     while(left<right){
      if(arr[left]==1 && arr[right] ==0){
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        left++;
        right--;
      }
      if(arr[left] == 0){
        left++;
      }
      if(arr[right] == 1){
        right--;
      }
     }
     print
  }
}


// 2SUM
// import java.util.Scanner;
// public class MultiDimensionalArray
// {
//   public static void main(String[] args){
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter the array size");
//     int n = sc.nextInt();
//     int[] arr = new int[n];
//     System.out.println("Enter the array elm");
//     for(int i = 0; i<n; i++){
//       arr[i] = sc.nextInt();
//     }

//     System.out.println("Target : ");
//     int target = sc.nextInt();

//     int ans = 0;
//     for(int i=0; i<n; i++){
//       { 
//         for(int j=i+1; j<n; j++){
//           if(arr[i]+arr[j]==target){
//             ans++;
//           }
//         }
//       }
//       System.out.println(ans);
//     }
// }
// }


