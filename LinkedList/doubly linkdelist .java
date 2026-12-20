public class Main{
    private Node head;
    private Node tail;
    private int size;

    public Main(){
       this.size = 0;  
    }
    public void insertAtFst(int val){
        Node node = new Node(val);
        node.prev = null; 
        node.next = head;
        if(head != null){
        head.prev = node;
        }
       head = node;
        size++;
    }
    public void InsertAtLast(int val){
        Node node = new Node(val);
        Node temp = head;
      
       while(temp.next!=null){
        temp = temp.next;
       }
        if(head == null){
            head = node;
            return;
        }
        node.prev = temp;
        temp.next = node;
        node.next = null;
        size++;
    }
    public void insert(int val,int index){
         Node node = new Node(val);
        if(index < 0){
            System.out.println("Invalid");
            return;
        }//when index is zero
        if(index == 0){
             Node temp = node;
             node.next = head;
           if(head != null){
             head.prev = node;
           }else{
            tail = node;
           }
           head = node;
           return;
        }//index is greater than 0 
         Node temp = head;
        for (int i = 0; i < index-1; i++) {
            if(temp == null){
                System.out.println("Invalid");
                return;
            }
           temp = temp.next; 
        }
        node.next = temp.next;
        node.prev = temp;
        if(temp.next != null){
            temp.next.prev = node;//go to next node and update its prev
        }else{
            tail = node;
        }
       temp.next = node;
       
    }
    public int deleteAtFst(){
        int val = head.value;
        Node temp = head;
        head = head.next;
        if(head != null){
            head.prev = null;
        }else{
            tail = null;
        }
        temp.prev = null;
        temp.next = null;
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
       }else{
        tail = tail.prev;
        tail.next = null;
       }
       size--;
       return val; 
    }
  
    public int delete(int index){
        if(head == null || index < 0 || index >= size){
            return -1;
        }
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp=temp.next;
        }
        int val = temp.value;
        if(temp == head){
            head = head.next;
         }else{
            temp.prev.next = temp.next;
         }
        if(temp == tail){
        tail=tail.prev;
        }else{
            temp.next.prev = temp.prev;
        }
        size--;
        return val;
    }
    public void display(){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.value +" -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
    private class Node{
      private int value;
      private Node next; 
      private Node prev;

    public Node(int value){
        this.value = value;
    }   
    public Node(int value,Node next,Node prev){
        this.value = value ;
        this.next = next;
        this.prev = prev;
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
        System.out.println(obj.deleteAtFst()+" is removed ");
        //  System.out.println(obj.deleteAtLast()+" is removed ");
          System.out.println(obj.delete(1)+" is removed ");
        obj.display();
        
    }
}
