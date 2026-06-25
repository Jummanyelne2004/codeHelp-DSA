package JAVACF.Map;

import java.util.Comparator;

public class arrComparator implements Comparator<Integer> {

   // public int compare(Student a, Student b) {
   //    return Integer.compare(b.weight,a.weight);
   // }

   public int compare(Integer a, Integer b){
      return Integer.compare(b,a);
   }
    
}
