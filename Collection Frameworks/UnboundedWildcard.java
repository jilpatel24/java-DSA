import java.util.ArrayList;
import java.util.List;

public class Main{
   public static void displayList(List<?>list){
  
     System.out.println("List is "+list);
   } 
   public static void main(String[] args){
     List<Integer> list = new ArrayList<>();
     list.add(10);
     list.add(20);
     list.add(30);
     displayList((List<Integer>) list);
     List<String> list2 = new ArrayList<>();
     list2.add("a");
     list2.add("b");
     list2.add("c");
     displayList((List<String>) list2);
     
   }
}
