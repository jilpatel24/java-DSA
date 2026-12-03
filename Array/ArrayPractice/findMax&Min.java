public class p1{
  public static void main(String[] args) {
      int[] arr = {10,32,43,3,21,65,87,65};
      int max = arr[0];
      int min = arr[0];

      for (int i = 0; i < arr.length; i++) {
         //for max  
         if(arr[i] > max){
          max = arr[i]; 
         }
         //for  min
         if(arr[i] < min){
          min = arr[i];
         }
      }
      System.out.println("Max Num : "+max);
       System.out.println("Max Num : "+min);
  }
}
