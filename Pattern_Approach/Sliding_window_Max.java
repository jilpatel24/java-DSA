
import java.util.ArrayDeque;
import java.util.Deque;

public class Main{
    public static void main(String[] args) {
        int[] arr ={1,3,-1,-3,5,3,6,7};
        int k = 3;//window size
        sliding_Window_Max(arr, k);

    }

static void sliding_Window_Max(int[] arr,int k){
   Deque<Integer> dq = new ArrayDeque<>();
   Deque<Integer> result = new ArrayDeque<>();

   for(int i=0;i<k;i++){
     while(!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]){
        dq.removeLast();
     }
     dq.addLast(i);
   }
 
 for(int i=k;i<arr.length;i++){
   result.addLast(arr[dq.peekFirst()]);
   while (!dq.isEmpty() && dq.peekFirst() < i-k) { 
       dq.pollFirst();
   }
   while(!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]){
    dq.pollLast();
   }
   dq.addLast(i);
 }
 result.addLast(arr[dq.peekFirst()]);
 System.out.println(result);
}
}
