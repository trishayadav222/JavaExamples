// Create a class named "PERSON" 
// class Person {
//     int age = 20;

//     public static void main(String[] args){

//         create an object named "Rohan"

//         Person Rohan = new Person();
//         System.out.println(Rohan.age);
//     }
// }

// JAVA PROGRAM TO ADD TWO NUMBERS USING METHODS
// import java.util.Scanner;
// class Algebra{
//        int add(int a, int b){
//               int ans = a+b;
//               return ans;
//        }
// }     

// public class Main{
//        public static void main(String[] args){
//               Algebra obj = new Algebra();
//               Scanner sc = new Scanner(System.in);
//               int x = sc.nextInt();
//               int y = sc.nextInt();
//               System.out.println("the sum input numbers is");
//               int ans = obj.add(x,y);
//               System.out.println(ans);
//        }
// }

// STANDARD LIBRARY IN JAVA
// public class Main{
//        public static void main(String[] args){
//               System.out.println(Math.sqrt(24));
//               System.out.println(Math.sqrt(16));

//               System.out.println(Math.floor(5.6)); //5
//               System.out.println(Math.floor(5.8));

//               System.out.println(Math.ceil(5.2)); //6
//               System.out.println(Math.ceil(5.9));

//               System.out.println(Math.pow(3.14, 3.14));

//               System.out.println(Math.cbrt(8));

//               System.out.println(Math.abs(-6)); // convert negative into positive
//               System.out.println(Math.abs(6)); // return the same number if it is positive

//               System.out.println(Math.min(4,8));
//               System.out.println(Math.min(4.5,8.7));
//               System.out.println(Math.max(6.4,10));

//               // TO FIND MAX OF 3 NUMBERS
//               System.out.println(Math.max(4, Math.max(8, 5)));

//        }
// }

// PASSING ARGUMENTS 
// public class Main{
       // public static void greet(String name){
       //        System.out.println("Good Morning " + name);
       // }
       // public static void main(String[] args) {
       //        greet("MODI JI");
       //        greet("TRISHA");
       // }

       // public static void main(String[] args){
       //        sum(18,-2);
       // }
       // public static void sum(int a ,int b){
       //        System.out.println(a+b);
       // }

       // public static void main(String[] args){
       //        intro("TRISHA", 21);
       // }
       // public static void intro(String name, int age){
       //        System.out.println("My name is "+name+" and my age is " +age);
       // }
// }      

// RETURN TYPE
// public class Main
// {
//        public static int sum(int a , int b){
//               return a+b;
//        }
//        public static void main(String[] args){
//               System.out.println(sum(4,8));

//               int x = sum(2,5);
//               System.out.println(x);
//        }
// } 


// public class Main{
//        public static void greet(int time){
//               if(time>12){
//                      System.out.println("Good Morning");
//               }
//               else if( time<12){
//                      System.out.println("Good Afternoon");
//               }
//        }
//        public static void main(String[] args){
//               greet(9);
//        }
// }

// public class Main{
//        public static void greet(int x){
//               if(x<0) return;
//               System.out.println("Good Morning");
//        }
//        public static void main(String[] args){
//               greet(-6);

// PERMUTATION AND COMBINATION 
// import java.util.Scanner;
// public class Main{
//        public static void main(String[] args){
//               Scanner sc = new Scanner(System.in);
//               int n = sc.nextInt();
//               int r = sc.nextInt();
//               int nfact = 1;
//               for(int i=1; i<=n; i++){
//                      nfact *= i;
//               }
               
//               int rfact = 1;
//               for(int i=1; i<=r; i++){
//                      rfact *= i;
//               }
              
//               int n_rfact = 1;  // n minus r factorial
//               for(int i=1; i<=n-r; i++ ){
//                      n_rfact *= i;
//               }
//               int ncr = nfact/(rfact*n_rfact);
//               System.out.println(ncr);
//        }
// }

// BY FUNCTION (FACTORIAL)
// import java.util.Scanner;
// public class Main{
//        public static void main(String[] args){
//               Scanner sc = new Scanner(System.in);
//               int n = sc.nextInt();
//               int r = sc.nextInt();
//               int nfact = fact(n);
//               int rfact = fact(r);
//               int n_rfact = fact(n-r);
              
//               int ncr = nfact/(rfact*n_rfact);
//               System.out.println(ncr);
//        }

//        public static int fact(int x){
//               int xfact = 1;
//               for(int i =1; i<=x; i++){
//                      xfact *= i;
//               }
//               return xfact;
//        }

// }

// PASCAL TRIANGLE
// import java.util.Scanner;
// public class Main{
//        public static int fact(int x){
//               int xfact = 1;
//               for(int i=1; i<=x; i++){
//                      xfact *= i;
//               }
//               return xfact;
//        }
//        public static void main(String[] args){
//               Scanner sc = new Scanner(System.in);
//               int n = sc.nextInt();
              
//               for(int i=0; i<=n; i++){
//                      for(int j=0; j<=n-i; j++){
//                             System.out.print(" "+" ");
//                      }
                     
//                      for(int j=0; j<=i; j++){
//                             int icj = fact(i)/(fact(j)*fact(i-j));
//                             System.out.print(icj+ "   ");
//                      }
//                      System.out.println();

//               }
// }

// }

// SWAPPING OF 2 NUMBERS
// import java.util.Scanner;
// public class Main{
//        public static void main(String[] args){
//               Scanner sc = new Scanner(System.in);
//               int a = sc.nextInt();
//               int b = sc.nextInt();
//               System.out.println(a+" "+b);
//               int temp = a;
//               a=b;
//               b=temp;
//               System.out.println(a + " " + b);

//        }
// }
