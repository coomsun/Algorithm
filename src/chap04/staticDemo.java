package chap04;

public class staticDemo {
    public static void main(String[] args) {
        Student s1 = new Student( "Tom", "Male");
        Student s2 = new Student( "Jerry", "Female");
        System.out.println(Student.getCount()  );
        System.out.println(s2.displayInfo());
    }
}
