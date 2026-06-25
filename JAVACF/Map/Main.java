package JAVACF.Map;

// import java.util.ArrayList;
// import java.util.sort;
import java.util.Arrays;
// import java.util.Collections;
// import java.util.Comparator;
// import java.util.List;


public class Main {

    public static void main(String[] args) {

        Integer arr[] = {1,3,46,11,212,21};
        Arrays.sort(arr, new arrComparator());
        for(int i : arr){
            System.out.println(i);
        }

    // Comparable Interface

        // List<Student> students = new ArrayList<>();

        // students.add(new Student(23, "jumman", 75));
        // students.add(new Student(26, "megha", 55));
        // students.add(new Student(29, "shravani", 65));

        // System.out.println("before sorting : " + students);
        // Collections.sort(students);
        // System.out.println("after sorting : " + students);

        // List<Integer> newList = new ArrayList<>();
        // newList.add(10);
        // newList.add(40);
        // newList.add(0);
        // newList.add(20);
        // newList.add(50);
        // newList.add(30);
        // System.out.println(newList);
        // Collections.sort(newList);
        // System.out.println(newList);



    // Comparator Interface

        // List<Student> students = new ArrayList<>();

        // students.add(new Student(23, "jumman", 75));
        // students.add(new Student(26, "megha", 55));
        // students.add(new Student(29, "shravani", 65));

        // Collections.sort(students, new arrComparator());

        // System.out.println(students);







        // List<Student> students = new ArrayList<>();

        // students.add(new Student(23, "jumman", 75));

        // students.add(new Student(23, "ayush", 85));

        // students.add(new Student(25, "megha", 55));

        // students.add(new Student(55, "aruna", 65));

        // students.add(new Student(55, "papa", 65));

        // System.out.println("Before sorting" + students);

    // Collections.sort(students, new Comparator<Student>() {
    //         public int compare(Student s1, Student s2){
    //             if(s1.age == s2.age){
    //                 return s1.name.compareTo(s2.name);
    //             }
    //             return s1.age - s2.age;
    //         }
    //  });

    // Collections.sort(students, (s1, s2) -> {
    // if(s1.age == s2.age){
    //     return s1.name.compareTo(s2.name) ;
    // }
    // return Integer.compare(s1.age, s2.age);
    // });
    // System.out.println("-----------------------------");

    // System.out.println("After sorting" + students);


    }
    
}
