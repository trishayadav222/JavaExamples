//wrapper class
// import java.util.Scanner;
// public class arraylist{
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     Integer i = Integer.valueOf(4);
//     System.out.println(i);
//   }
// }

//Collection [ indexOf() is not defined in the collection interface.]
// import java.util.Collection;
// import java.util.ArrayList;
// class arraylist{
//   public static void main(String[] args){
//     Collection<Integer> nums = new ArrayList<Integer>(); //here integer is a class, collection works with object not primitive data types
//     nums.add(1);
//     nums.add(2);
//     nums.add(6);
//     nums.add(5);
  
//      System.out.println(nums.indexOf(5));
//     for(int n:nums){
//       System.out.println(n);
//     }
//   }
// }

//List [ indexOf() is defined in the List interface, not in Collection.]
// import java.util.ArrayList;
// import java.util.List;
// class arraylist{
//   public static void main(String[] args){
//     List<Integer> nums = new ArrayList<Integer>();
//     nums.add(1);
//     nums.add(2);
//     nums.add(6);
//     nums.add(5);
//     System.out.println(nums.indexOf(5));
//     System.out.println(nums.get(2));
//   }
// }

//set
import java.util.ArrayList;
import java.util.HashSet;
public class arraylist{
  public static void main(String[] args){
    HashSet<Integer> nums = new HashSet<>();
     nums.add(1);
    nums.add(2);
    nums.add(6);
    nums.add(5);
    System.out.println(nums.indexOf(5));
    System.out.println(nums.get(2));
  }
}