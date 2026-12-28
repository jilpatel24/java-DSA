class Student implements Cloneable {
    int marks = 90;
    String name = "Jil";

    public Object clone() throws CloneNotSupportedException {
        return super.clone();//generally see this line if we directly return the cloning
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Student s1 = new Student();
        Student s2 = (Student) s1.clone();

        s2.marks = 100;
        s2.name = "Rahul";

        System.out.println(s1.marks);//90
        System.out.println(s1.name);//jil
    }
}
