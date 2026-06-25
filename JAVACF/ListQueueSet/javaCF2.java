package JAVACF.ListQueueSet;

import java.util.HashSet;
import java.util.Set;

// import java.util.ArrayDeque;
// import java.util.Deque;
// import java.util.HashSet;
// import java.util.Set;
// import java.util.TreeSet;
// import java.util.Iterator;
// import java.util.LinkedHashSet;
// import java.util.LinkedList;
// import java.util.PriorityQueue;
// import java.util.Queue;

public class javaCF2 {
 
    public static void main(String[] args) {

    // Student obj

        // HashSet<Student> set = new HashSet<>();

        // Student s1 = new Student(1, "jumman yelne");
        // Student s2 = new Student(1, "megha yelne");
        // Student s3 = new Student(3, "Aruna yelne");

        // set.add(s1);
        // set.add(s2);
        // set.add(s3);
        // System.out.println(set);

    // QUEUE
        
        // Deque<Integer> q = new LinkedList<>();
        // Deque<Integer> q = new ArrayDeque<>();
        // Queue<Integer> pq = new PriorityQueue<>((a,b)->b-a);

        // pq.offer(40);
        // pq.offer(20);
        // pq.offer(60);
        // pq.offer(10);

        // System.out.println(pq.poll());
        // System.out.println(pq.peek());
        // System.out.println(pq.poll());
        // System.out.println(pq);

    // SET

        // Set<Integer> set1 = new TreeSet<>();
        // Set<Integer> set = new TreeSet<>();
        // Set<Integer> set = new LinkedHashSet<>();
        // Set<Integer> set = new TreeSet<>();

        // set.add(10);
        // set.add(20);
        // set.add(30);
        // set.add(40);

        // set1.add(40);
        // set1.add(40);
        // set1.add(30);

        // System.out.println(set);
        // System.out.println(set1);        

        // UNION
        // set.addAll(set1);

        // DIFRENCE
        // set.retainAll(set1);

        // // INTERSECTION
        // set.retainAll(set1);

        // System.out.println(set);
        // System.out.println(set1);
        
        // System.out.println(set.retainAll(set1));
        // System.out.println(set.containsAll(set1));

        // Iterator<Integer> s1 = set.iterator();
        // while(s1.hasNext()){
        //     System.out.println(s1.next());
        // }

        // Object obj[] = set.toArray();
        // for(Object o : obj){
        //     System.out.println(o);
        // }

        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);
        
        set2.add(3);
        set2.add(4);
        // set2.add(5);
        // set2.add(6 );

        // set1.addAll(set2);
        // System.out.println(set1);
        // set1.retainAll(set2);
        // System.out.println(set1); 
        // set1.removeAll(set2);
        // System.out.println(set1);
        set1.containsAll(set2);
        // System.out.println(set1);

        System.out.println(set1.containsAll(set2));
    }
}
