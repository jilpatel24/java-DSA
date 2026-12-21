public class Main{
    private Node head;
    private Node tail;
    private int size;

    public Main(){
       this.size = 0;  
    }
    public void insertAtFst(int val){
        Node node = new Node(val);
        if(head == null){
            head = node;
            tail = node;
            node.next = head;
        }
        node.next = head;
        head = node;
        tail.next = node;
        size++;
     }
    public void InsertAtLast(int val){
        Node node = new Node(val);
        if(head == null){
            head = node;
            tail = node;
            node.next = head;
        }
        tail.next=node;
        tail = node;
        tail.next = head;
        size++;
    }
    public void insert(int val,int index){
         Node node = new Node(val);
        if(index < 0 || index > size-1){
            System.out.println("Invalid");
            return;
        }//when index is zero
        if(index == 0){
           insertAtFst(val);
           return;
        }
        if(index == size){
            InsertAtLast(val);
        }
        Node temp = head;
        for (int i = 0; i < index-1; i++) {
            temp = temp.next;
        }
       node.next = temp.next;
       temp.next = node;
       size++;
    }
    public int deleteAtFst(){
        if(head == null){
            return -1;
        }
        int val = head.value;
        if(head == tail){
            head = null;
            tail = null;
        }else{
            head = head.next;
            tail.next = head;
        }
        size--;
        return val;
    }
    public int deleteAtLast(){
        if(head == null){
          return -1; 
       }
       int val = tail.value;
      
        if(head == tail){
          head = null;
          tail = null;
          return -1;
        }else{
         Node temp =head;
         while(temp.next != tail){
            temp=temp.next;
         } 
         tail = temp;
         tail.next = head; 
        }
       size--;
       return val;
    }
  
    public int delete(int index){
        if(head == null || index < 0 || index >= size){
            return -1;
        }
        if(index == 0){
           return deleteAtFst();
        }
        if(index == size-1){
            return deleteAtLast();
        }
        Node temp = head;
       
         for (int i = 0; i < index-1; i++) {
            temp = temp.next; 
         }
          int val = temp.next.value;
         temp.next = temp.next.next;
        size--;
        return val;
    }
    public void display(){
        if(head == null){
            System.out.println("Empty");
            return;
        }
        Node temp = head;
       do{
       System.out.print(temp.value +" -> ");
        temp = temp.next;
        }while(temp != head);
        System.out.println("Head");
    }
    private class Node{
      private int value;
      private Node next; 
      
    public Node(int value){
        this.value = value;
    }   
    public Node(int value,Node next){
        this.value = value ;
        this.next = next;  
    }
}
    public static void main(String[] args) {
        Main obj = new Main();

        obj.insertAtFst(30);
        obj.insertAtFst(20);
        obj.insertAtFst(10);
        obj.InsertAtLast(40);
        obj.InsertAtLast(50);
        obj.insert(25, 2);
        obj.display();
        System.out.println(obj.deleteAtFst()+" is removed ");
        System.out.println(obj.deleteAtLast()+" is removed");
        System.out.println(obj.delete(1)+" is removed ");
        obj.display();
        
    }
}

