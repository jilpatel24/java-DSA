public class CustomArrayList{
   private int[] data;
     private static int DEFAULT_SIZE = 10;
     private int size = 0;
     
     public CustomArrayList(){
      this.data = new int[DEFAULT_SIZE];
     }
     public void add(int num){
      if(this.isFull()){
        resize();
      }
      data[size++]=num;
     }
     private boolean isFull(){
       return size == data.length;
     }
     private void resize(){
       int[] temp = new int[data.length*2];//double the size
        //copy the data[]'s element into new temp[] why ??? bcz we need large array which doubles to data's size and in java array have fixed size 
        for(int i = 0; i < data.length; i++) {
           temp[i]=data[i]; 
        }
        data = temp;
     }
     public int remove(){
      int removed = data[--size];
      return  removed;
     }
     public int get(int index){
      return data[index];
     }
     public int size(){
       return size;
     }
     public void set(int index,int value){
       data[index]=value;
     }
  public static void main(String[] args) {
     CustomArrayList list = new CustomArrayList();
    //  list.add(1);
    //  list.add(2);
    //  list.add(3);
    for(int i=0;i<10;i++){
      list.add(2*1);
    }
     System.out.println(list);
     
  }
}
//PROBLEM : we can only enter int elements ,or what kind of array we create in this code we can only enter int data 
