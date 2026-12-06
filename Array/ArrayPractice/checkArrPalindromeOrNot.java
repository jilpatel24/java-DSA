public class p2{
  public static void main(String[] args) {
      int[] arr = {1,2,3,4,2,1};
      checkPalindrome(arr);
  }
  static void checkPalindrome(int[] arr){
    int s = 0;
    int e = arr.length-1;
    boolean flag = true;
    while(s < e){
      if(arr[s] == arr[e]){
         s++;
         e--;
      }else{
        flag = false;
        break;
      }
    }
    if(flag){
      System.out.println("Array is palindrome");
    }else{
      System.out.println("not palindrome");
    }
  }
}
