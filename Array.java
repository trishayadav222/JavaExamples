// public class Array {
//     public static void main(String[] args){
//         int[] arr = {1,4,7,10,15,20,26,30};
//         int n = arr.length;
//         System.out.println(arr.length);

//         for(int i=0; i<n; i++){
//             System.out.print(arr[i]+" ");
//         }

//     }
// }

// import java.util.Scanner;
// public class Array{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the size of the array");
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         System.out.println("Enter the elements of the array");
         
//         // input
//         for(int i=0; i<n; i++){
//             arr[i] = sc.nextInt();
//         }
//         // output
//         for(int i=0; i<n; i++){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }

// IF THE MARKS OF THE STUDENTS IS LESS THAN 35 PRINT ITS ROLLNO[INDEX]
// import java.util.Scanner;
// public class Array{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int[] marks = {35,45,21,50,24,36,30};
//         int n = marks.length;
//         for(int i=0; i<n; i++){
//             if(marks[i]<35){
//                 System.out.println(i);
//             }
//         }
//     }
// }

// CALCULATE THE SUM OF THE ARRAY
// import java.util.Scanner;
// public class Array{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int[] arr = {1,3,5,7,10};
//         int n = arr.length;
//         int sum = 0;
//         for(int i=0; i<n; i++){
//             sum = sum + arr[i];
//         }
//         System.out.println(sum);
        
//     }
// }

// #2
// import java.util.Scanner;
// public class Array{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         System.out.println("Enter the elements of the array"+ " ");
//INPUT       
//         for(int i=0; i<n; i++){
//             arr[i] = sc.nextInt();
//         }
//SUM
//         int sum = 0;
//         for(int i=0; i<n; i++){
//             sum = sum + arr[i];
//         }
//         System.out.print(sum);

//     }
// }

// FIND THE ELEMENT X IN THE ARRAY & TAKE X AS INPUT
// import java.util.Scanner;
// public class Array{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int x = sc.nextInt();
//         int arr[] = new int[n];
//         System.out.println("Enter the element of array");
//         boolean found = false;
//         for(int i=0; i<n; i++){
//             arr[i] = sc.nextInt();
//         }
//         for(int i=0; i<n; i++){
//             if(arr[i]==x){
//                 found = true;
//                 break;
//             }
//         }
//         if(found==false){
//             System.out.println("element not found");
//         }
//         else{
//             System.out.println("element found");
//         }
//     }
// }

// FIND THE MAXIMUM ELEMENT
// import java.util.Scanner;
// public class Array{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         System.out.println("Enter the element");
//         for(int i=0; i<n; i++){
//             arr[i] = sc.nextInt();
//         }
//         int max = arr[0];
//         for(int i=0; i<n; i++){
//             if(arr[i]>max){
//                 max = arr[i];
//             }
//         }
//         System.out.println("maximum value element is : " + max);
//         int smax = arr[0];
//         for(int i=0; i<n; i++){
//          // if(arr[i]>smax && arr[i]!=mmax){
//             if(arr[i]>smax && arr[i]<max){
//                 smax = arr[i];
//             }
//         }
//         System.out.println("second max value element is : " + smax);
//     }
// }

// COUNT THE NO. OF ELM IN THE ARRAY GREATER THAN GIVEN NO. X
// import java.util.Scanner;
// public class Array{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int x = sc.nextInt();
//         int arr[] = new int[n];
//         System.out.println("Enter the element");
//         for(int i=0; i<n; i++){
//             arr[i] = sc.nextInt();
//         }
//         int count =0;
//         for(int i=0; i<n; i++){
//             if(arr[i]>x){
//                 count++;
//             }
//         }
//         System.out.println("Number of elements greater than " + x + " is: " + count);
//     }
// }

// #1  REVERSE THE ARRAY  ( USING EXTRA ARRAY )
// import java.util.Scanner;
// public class Array{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         System.out.print("Enter the element : ");
//         for(int i=0; i<n; i++){
//             arr[i] = sc.nextInt();
//         }
//         System.out.print("Reversed array : ");
//         int ans[] = new int[n];
//         for(int i=0; i<n; i++){
//             ans[i] = arr[n-1-i];
//             System.out.print(ans[i] + " ");
//         }
//     }
// }

// #2 REVERSE THE ARRAY ( WITHOUT USING EXTRA ARRAY )two pointer aproach
// import java.util.Scanner;
// public class Array{
//     public static void swap(int[] arr){
//         int n = arr.length;
//         int i=0; 
//         int j=n-1;
//         while(i<j){
//             int temp = arr[i];
//             arr[i] = arr[j];
//             arr[j] = temp;
//             i++;
//             j--;
//         }

//     }    
//     public static void print(int[] arr){
//         int n = arr.length;
//         System.out.println("Reversed array : ");

//         for(int i=0; i<n; i++){
//             System.out.print(arr[i] + " ");
//         }
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         System.out.println("Element of array : ");
//         for(int i=0; i<n; i++){
//             arr[i] = sc.nextInt();
//         }
//         swap(arr);
//         print(arr);

//     }
// }

// ROTATE THE ARRAY BY "K" STEPS to the right( WITHOUT USING EXTRA ARRAY ), K = NON-NEGATIVE 
// ex : arr = {1,2,3,4,5} , k=2 (rotate by 2 )
// output : 3 4 5 1 2
// import java.util.Scanner;
// public class Array{
//     public static void swap(int[] arr, int i, int j){
//         while(i<j){
//             int temp = arr[i];
//             arr[i] = arr[j];
//             arr[j] = temp;
//             i++;
//             j--;
//         }
//     }
//     public static void rotate(int[] arr, int k){
//         int n = arr.length;
//         k = k % n;

//         swap(arr, 0, n-1); //rotate to right
//         swap(arr, 0, k-1); //rotate to right
//         swap(arr, k, n-1); //rotate to right

//         swap(arr, 0 , k-1);  // rotate to left
//         swap(arr, k , n-1);    // rotate to left
//         swap(arr, 0 , n-1); // rotate to left
        
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         int k =sc.nextInt();

//         int arr[] = new int[n];

//         System.out.print("Element of array : ");

//         for(int i=0; i<n; i++){
//             arr[i] = sc.nextInt();
//         }

//         rotate(arr, k);

//         for(int i=0;i<n;i++){
//             System.out.print(arr[i] + " ");
//         }
//     }
// }