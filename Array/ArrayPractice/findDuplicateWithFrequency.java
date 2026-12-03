public class p1{
  public static void main(String[] args) {
      int[] arr = {10, 32, 43, 3, 21, 65, 87, 65, 10, 32};
    
      
      System.out.println("Duplicate element : ");
      for (int i = 0; i < arr.length; i++) {
        int dup = 1;
         for (int j = i+1; j < arr.length; j++) {
             if(arr[i] == arr[j]){
              dup++;
             }   
         }
         //for duplicates 
         if(dup > 1){
          System.out.println(arr[i]);
         }
        //for frequency
        System.out.println(arr[i]+ " occurs " +dup+" times");  
      }  
  }
}
