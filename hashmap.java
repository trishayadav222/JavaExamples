import java.util.*;
public class hashmap {
  public static void main(String[] args){
    int[] arr = {1,2,5,1,4,4,6,1,4,4,4};
    Map<Integer, Integer> freq = new HashMap<>();
    for(int el: arr){
      if(!freq.containsKey(el)){
        freq.put(el, 1);   
      } else {
        freq.put(el, freq.get(el) + 1);
      }
    }
    System.out.println("Frequency Map");
    System.out.println(freq.entrySet());
    int mxFreq =0, ansKey =-1;
    // for(var e:freq.entrySet()){
    //   if(e.getValue() > mxFreq){
    //     mxFreq = e.getValue();
    //     ansKey = e.getKey();
    //   } 
    //}

    for(int key: freq.keySet()){
      if(freq.get(key) > mxFreq){
        mxFreq = freq.get(key);
        ansKey = key;
      }
    }
    System.out.println("Element with maximum frequency: " + ansKey);
    System.out.println("Maximum frequency: " + mxFreq);
  }
}
