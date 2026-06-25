package JAVACF.ListQueueSet;

import java.util.Objects;

public class Student {
    
    public int rollNo;

    public String name;

    public Student(int rollNo, String name){
        this.rollNo = rollNo;
        this.name = name;
    }

    public String toString() {
        return "Student{" + "rollNo :" + rollNo + ", name :" + name + "}";
    }

    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return rollNo == student.rollNo;
    }

    public int hashCode() {
        return Objects.hash(rollNo);
    }

}
