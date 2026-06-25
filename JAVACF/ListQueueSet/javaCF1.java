package JAVACF.ListQueueSet;

import java.util.ArrayDeque;
import java.util.ArrayList;
// import java.util.List;
import java.util.Stack;
// import java.util.Vector;
import java.util.Collections;
import java.util.Deque;
// import java.util.Iterator;
// import java.util.LinkedList;

public class javaCF1 {

    public static void main(String[] args) {

        // List or Collections ---> Interface

    // ArrayList --> concrete Class
       
        // List <Integer> arr1 = new ArrayList<>();
        // Collection<Integer> arr1 = new ArrayList<>();

        ArrayList <Integer> arr1 = new ArrayList<>();
        // LinkedList <Integer> arr1 = new LinkedList<>();
        // add 
        arr1.add(11);
        arr1.add(12);
        arr1.add(13);
        arr1.addFirst(01);
        System.out.println(arr1);
        // remove
        System.out.println(arr1.remove(1));
        System.out.println(arr1.size());
        arr1.add(211);
        arr1.add(311);
        System.out.println(arr1.size());

        // addAll
        // ArrayList<Integer> arr2 = new ArrayList<>();
        // arr2.add(11);
        // arr2.add(12);
        // arr2.add(13);
        // arr1.addAll(arr2);
        // System.out.println(arr1);
        // // removeAll
        // arr1.removeAll(arr2);
        // System.out.println(arr1);
        // System.out.println(arr1.size());

        // clear / size
        // System.out.println("printing arr2 :"+ arr2);
        // arr2.clear();
        // System.out.println(arr2.size());

        // Iterator
        // System.out.println(arr1);
        // Iterator<Integer> i = arr1.iterator();
        // while(i.hasNext()){
        //     System.out.println("Element : " + i.next());
        // }

        // List Interface
        // List<Integer> List1 = new ArrayList<>();
        // List1.add(11);
        // List1.add(12);
        // List1.add(13);
        // System.out.println(List1.get(2));
        // System.out.println("before set :"+List1);
        // List1.set(2, 14);
        // System.out.println("after set :"+List1);

        // // toArray
        // Object[] arr = List1.toArray();
        // for (Object obj : arr) {
        //     System.out.println(obj);
        // }

        // Contains
        // System.out.println(List1.contains(13));


        // ArrayList<Integer> List2 = new ArrayList<>();
        // List2.add(112);
        // List2.add(12);
        // List2.add(132);
        // List2.add(1);
        // System.out.println(List2);

        // // Sort
        // Collections.sort(List2);
        // System.out.println(List2);

        // Clone
        // ArrayList<Integer> newList = (ArrayList<Integer>)List2.clone();
        // System.out.println(newList);

        // ensureCapacity
        // LinkedList<Integer> list = new LinkedList<>();
        // // list.ensureCapacity(3);
        // list.add(10);
        // list.add(10);
        // list.add(10);
        // list.add(20);
        // list.add(20);
        // list.add(20);
        // System.out.println(list);
        // System.out.println(arr2.isEmpty());

        // indexOf
        // System.out.println("index : " + list.indexOf(20));
        // System.out.println("last index of : " + list.lastIndexOf(10));

        // list.remove(5);
        // // list.remove(4);
        // // list.remove(1);
        // list.remove(2);

        // // addFirst()
        // list .addFirst(121);
        // list .addLast(141);
        // list .removeFirst();
        // list .removeLast();
        // list .removeLastOccurrence(10);

        // System.out.println(list);
        // System.out.println(list.getFirst());
        // System.out.println(list.getLast());

        // System.out.println(list.peek());
        // // System.out.println(list.peekFirst());
        // // System.out.println(list.peekLast());

        // System.out.println(list.poll());  //returns and remove first element
        
        // System.out.println(list.offer(100));
        // System.out.println(list.offerFirst(01));
        // System.out.println(list);

        // LinkedList<Integer> list = new LinkedList<>();
        // Vector<Integer> list = new Vector<>();
        Stack<Integer> list = new Stack<>();

    // add
        list.add(103);
        list.add(104);
        list.add(105);
        list.add(100);
        list.push(101);

        System.out.println("UNsorted list "+list);
        
        Collections.sort(list);
        System.out.println("sorted list "+list);
        
        System.out.println(list.size());
        System.out.println(list.contains(100));

        System.out.println(list.peek());
        list.search(100);

       String str =  list.toString();
       System.out.println(str.toString());

    //    list.clear();
       System.out.println(list);

    //ArrayDeque
        Deque<Integer> stack = new ArrayDeque<>();
        stack.add(101);
        stack.push(102);
        System.out.println(stack.size());
        System.out.println(stack.peek());

    // sort
    // System.out.println(list.lastIndexOf(100));
    //     System.out.println("before sort :" + list);
    //     Collections.sort(list);
    //     System.out.println("after sort :" + list);    
    // // traverse element
        
    //     Iterator<Integer> i = list.iterator();
    //     while(i.hasNext()){
    //         System.out.println("elements :"+i.next());
    //     }

    // // toArray
    //     Object[] obj = list.toArray();
    //     for(Object ele : obj){
    //         System.out.println(ele);
    //     }

    // Stack

    }
    
}
