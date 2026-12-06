public class p2{
  public static void main(String[] args) {
      int[] arr = {1,2,3,4};
      int[] arr2 = {5,4,7,1,3,10};
      checkPalindrome(arr,arr2);
  }
  static void checkPalindrome(int[] arr,int[] arr2){
     int[] M_arr = new int[arr.length + arr2.length];
     int k = 0;
      
     System.out.println("Common Numbers : "); 
     for (int i = 0; i < arr.length; i++) {
       for (int j = 0; j < arr2.length; j++) {
           if(arr[i] == arr2[j]){
            System.out.println(arr[i]);
           }
       }
     }

  }
}
