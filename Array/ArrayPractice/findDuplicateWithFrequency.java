public class Main{
  public static void main(String[] args) {
      int[] arr = {2,3,2,5,3,2,7};
     boolean[] visited = new boolean[arr.length];//we use this bcz it stores multiple values as peer index and keep record of old indexing or value
      
      System.out.println("Duplicate element : ");
      for (int i = 0; i < arr.length; i++) {
        if(visited[i]){
            continue;
        }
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
