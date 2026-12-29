import java.util.*;

public class Main{
   static int checkElement(ArrayList<Integer> list){
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int elem =  it.next();
            if(elem % 2 == 0){
              System.out.println(elem);
            }
        }
      return 0;
     }
  public static void main(String[] args){
    ArrayList<Integer> ls = new ArrayList<>();
    ls.add(12);
    ls.add(1);
    ls.add(4);
    ls.add(7);
    ls.add(10);

    checkElement(ls);
  }
}
