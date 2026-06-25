package JAVACF.Map;

public class Student implements Comparable<Student> {

    public int age;
    public String name;
    public int weight;

    public Student(int age, String name, int weight){
        this.age = age;
        this.name = name;
        this.weight = weight;
    }

    public int getAge() {
        return age;
    }
    public String getName() {
        return name;
    }
     public int getWeight() {
        return weight;
    }

    public int compareTo(Student s) {
        if(this.weight == s.weight){
            return this.name.compareTo(s.name);
        }
        return this.weight - s.weight;
    }

    public String toString() {
        return "{ age : " + age + ", name : " + name + ", weight : " + weight + " }";
    }


    public static void main(String[] args) {
        System.out.println("testing student class");
    }

}
