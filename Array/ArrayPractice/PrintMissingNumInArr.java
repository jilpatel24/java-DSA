public class p1 {
  public static void main(String[] args) {
       int[] arr = {7, 3, 1, 9, 4, 10, 2};
       missingNumber(arr);
    }
    public static void missingNumber(int[] arr) {
       cyclic_sort(arr);
        System.out.println("Missing numbers are:");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != i + 1) {
                System.out.println(i + 1);
            }
        }
        // Check remaining numbers from N+1 to the given range.
        // Here, the range ends at 10.
        for (int i = arr.length + 1; i <= 10; i++) {
           boolean found = false;
            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println(i);
            }
        }
    }
    public static void cyclic_sort(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            int index = arr[i] - 1;
            if (arr[i] >= 1 && arr[i] <= arr.length && arr[i] != arr[index]) {
                swap(arr, i, index);
            } else {
                i++;
            }
        }
    }
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
