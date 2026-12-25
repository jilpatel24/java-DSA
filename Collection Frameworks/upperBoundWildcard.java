import java.util.ArrayList;
import java.util.List;

public class Main{
   public static void displayList(List<? extends Number>list){

     System.out.println("List is "+list);
   } 
   public static void main(String[] args){
     List<Integer> list = new ArrayList<>();
     list.add(10);
     list.add(20);
     list.add(30);
     displayList(list);
     
   }
}
