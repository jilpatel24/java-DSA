import java.util.ArrayList;
import java.util.List;

public class Main{
   public static void addNumber(List<? super Integer>list){
    list.add(10);
    list.add(20);
    list.add(30);
     System.out.println("List is "+list);
   } 
   public static void main(String[] args){
     List<Integer> list = new ArrayList<>();
     List<Number> list2 = new ArrayList<>();
     List<Object> list3 = new ArrayList<>();
     addNumber(list);
    //  addNumber(list2);
    //  addNumber(list3);
     
   }
}
