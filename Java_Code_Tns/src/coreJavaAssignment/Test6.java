package coreJavaAssignment;

class Person {
}

class Student extends Person {
	public String toString() {
        return "I am a Student";
    }
}

public class Test6 {

    public static void main(String[] args) {

        Student p = new Student();
        System.out.println(p);
    }
}
