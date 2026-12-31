import java.util.*;

class Student {
    int marks;
    String name;
    int En_no;

    Student(String name, int marks,int En_no) {
        this.name = name;
        this.marks = marks;
        this.En_no = En_no;
    }
}
public class Main {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student("Rahul", 95,102));
        list.add(new Student("Priya", 86,100));
        list.add(new Student("Aman", 69,101));

         
        Comparator<Student> byName = (s1,s2) -> 
          s1.name.compareTo(s2.name);
        Comparator<Student> byMarks = (s1,s2) -> 
          Integer.compare(s1.marks, s2.marks);
        Comparator<Student> byEN_no = (s1,s2) -> 
          Integer.compare(s1.En_no, s2.En_no);

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Marks");
        System.out.println("2. Name");
        System.out.println("3. Enrollment");
         System.out.println("Enter your choice : ");
        int ch = sc.nextInt();

        if(ch == 1){
          Collections.sort(list,byMarks);  
        }
        else if (ch == 2){
            Collections.sort(list,byName);
        }else if(ch == 3){
            Collections.sort(list,byEN_no);
        }else{
            System.out.println("Wrong Input ");
        }  

        for (Student s : list) {
            System.out.println(s.En_no+" "+s.name + " " + s.marks);
        }

    }
}
