public class p1{
  public static void main(String[] args){
    int[] arr = {10,9,8,74,46,32,7};
    System.out.println("Array :");
    for(int i : arr){
     System.out.println(i);
    }
    int max = arr[0];
    int s_max =  0;
    //normal solution
    // for (int i = 1; i < arr.length; i++) {
    //     if(arr[i] >= max){
    //       max = arr[i];
    //     }
         
    // }
    // System.out.println("1st max : "+max);
    //  for (int i = 0; i < arr.length; i++) {
    //     if(arr[i] < max && arr[i] > s_max){
    //        s_max = arr[i];   
    // }OR
      // INT TEMP = MAX;
      //  IF(ARR[I] > S_MAX){
      //     IF(S_MAX != TEMP){
      //       S_MAX = ARR[I];
      //  }
         //  }

    // System.out.println("2nd max : "+s_max);
    //optimized solution
    for (int i = 0; i < arr.length; i++) {
        if(arr[i] >= max){
          s_max = max;
          max = arr[i]; 
        }
        else if(arr[i] > s_max && arr[i] <max){
          s_max = arr[i];
        }
    }
    System.out.println("1st max : "+max);
   System.out.println("2nd max : "+s_max);
  }
}
