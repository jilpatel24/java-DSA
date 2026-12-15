//in wildcard & bounded generics : allows or permit to make arraylist of its subclasses too.

        public class CustomArrayList<T extends Number>{//<T extends Number> : bounded generics
          private Object[] data;
            private static int DEFAULT_SIZE = 10;
            private int size = 0;
            
            public CustomArrayList(){
              data = new Object[DEFAULT_SIZE];
            }
            public void add(T num){
              if(this.isFull()){
                resize();
              }
              data[size++]=num;
            }
            private boolean isFull(){
              return size == data.length;
            }
            
            private void resize(){
              Object[] temp = new Object[data.length*2];//double the size
                //copy the data[]'s element into new temp[] why ??? bcz we need large array which doubles to data's size and in java array have fixed size 
                for(int i = 0; i < data.length; i++) {
                  temp[i]=data[i]; 
                }
                data = temp;
            }
            public T remove(){
              T removed = (T)data[--size];
              return  removed;
            }
            @SuppressWarnings("Unchecked")
            public T get(int index){
              return (T)data[index];
            }
             @SuppressWarnings("Unchecked")
            public int size(){
              return size;
            }
             @SuppressWarnings("Unchecked")
            public void set(int index,T value){
              data[index]=value;
            }
              @Override
    public String toString() {

        StringBuilder result = new StringBuilder("[");

        for (int i = 0; i < size; i++) {

            result.append(data[i]);

            if (i < size - 1) {
                result.append(", ");
            }
        }

        result.append("]");

        return result.toString();
    }
            

     public static void main(String[] args) {
   
     CustomArrayList<Integer> list = new CustomArrayList<>();
      
      list.add(1);
      list.add(123);
      System.out.println(list);
          
        }}
