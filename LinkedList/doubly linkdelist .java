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
    // public void insert(int val,int index){
    //     if(index == 0){
    //         insertAtFst(val);
    //         return;
    //     }
    //     if(index == size){
    //         InsertAtLast(val);
    //         return;
    //     }
    //     Node temp = head;
    //     for (int i = 1; i < index; i++) {
    //         temp = temp.next;
    //     }
    //     Node node = new Node(val,temp.next);
    //     temp.next = node;

    // }
    // public int deleteAtFst(){
    //     int val = head.value;
    //     head = head.next;
    //     if(head == null){
    //         tail = null;
    //     }
    //     size--;
    //     return val;
    // }
    // public int deleteAtLast(){
    //     if(size <= 1){
    //         return deleteAtFst();
    //     }
    //     Node SndLast = get(size-2);
    //    int val = tail.value;
    //    tail = SndLast;
    //    tail.next = null;
    //    return val; 
    // }
    // public Node get(int ind){
    //     Node node = head;
    //     for (int i = 0; i < ind; i++) {
    //         node = node.next;
    //     }
    //     return node;
    // }
    // public int delete(int index){
    //     if(index == 0){
    //         return deleteAtFst();
    //     }
    //     if(index == size - 1){
    //         return deleteAtLast();
    //     }
    //     Node prev = get(index - 1);
    //     int val = prev.next.value;

    //     prev.next = prev.next.next;
    //     return val;
    // }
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
        // obj.insert(40, 3);
        // System.out.println(obj.deleteAtFst()+" is removed ");
        //  System.out.println(obj.deleteAtLast()+" is removed ");
        //   System.out.println(obj.delete(1)+" is removed ");
        obj.display();
        
    }
}
