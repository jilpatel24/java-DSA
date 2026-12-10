import java.util.ArrayList;
public class Main{
  public static void main(String[] args) {
     ArrayList<String> stu_name = new ArrayList<>();
     stu_name.add("Rahul");
     stu_name.add("Priya");
     stu_name.add("Amit");
     System.out.println(stu_name);
     stu_name.remove(1);
     stu_name.add(1, "Neha");
     stu_name.add(0, "Rohan");
     System.out.println(stu_name.contains("Amit"));
     System.out.println("Total Element : "+stu_name.size());
     System.out.println("Final list : "+stu_name);
  }
}
