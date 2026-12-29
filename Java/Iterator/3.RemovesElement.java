import java.util.*;

public class Main{
   static int checkElement(ArrayList<Integer> list){
        ListIterator<Integer> it = list.listIterator();
        System.out.println("Og list : "+list);
        while (it.hasNext()) {
            int elem =  it.next();
            if(elem % 3 == 0){
              it.remove();
            }
        }
        System.out.println("List is :"+list);
      return 0;
     }
  public static void main(String[] args){
    ArrayList<Integer> ls = new ArrayList<>();
    ls.add(12);
    ls.add(18);
    ls.add(4);
    ls.add(7);
    ls.add(20);

    checkElement(ls);
  }
}
