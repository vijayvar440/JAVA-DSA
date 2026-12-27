
public class Linkde_list{

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    // Add First
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    // Add Last
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }




     

    // // Print Linked List
    // public void print() {
    //     if (head == null) {
    //         System.out.println("LL is empty");
    //         return;
    //     }

    //     Node temp = head;

    //     while (temp != null) {
    //         System.out.print(temp.data + " ");
    //         temp = temp.next; // Important step
    //     }

    //     System.out.println();
    // }

    














    public void printLinkdelist() {

    if (head == null) {
        System.out.println("LL is empty");
        return;
    }

    Node temp = head;

    while (temp != null) {
        System.out.print(temp.data + "=>");
        temp = temp.next;
    }

    System.out.println();
}



public void add(int idx , int data ){
    if(idx == 0){
        addFirst(data);
        return;
    }
    Node newNode = new Node (data);
    size++;
    Node temp = head;
    int  i =  0;

    while( i < idx-1){
        temp = temp.next;
        i++;
    }
    newNode.next = temp.next;
    temp.next = newNode;
}

public int removeFirst() {

    if (size == 0) {
        System.out.println("LL Is Empty");
        return Integer.MIN_VALUE;
    }

    if (size == 1) {
        int val = head.data;
        head = tail = null;
        size = 0;
        return val;
    }

    int val = head.data;
    head = head.next;
    size--;

    return val;
}
 


public int Removelast(){
    if(size == 0){
        System.out.println("LL is Empty");
        return Integer.MIN_VALUE;
    }
    else if( size == 1){
        int val = head.data;
        head = tail = null;
        size=0 ;
        return val;
    }
    Node prev  =  head;
    for( int i =0; i<size-2;i++){
        prev  =  prev.next;


    }

    int val =  prev.next.data;
    prev.next  =  null;
    tail =  prev;
     size--;
     return val;
    
}


// public int recursiveSerch(int key){
//     Node temp  = head;
//     int i = 0;
    
//     while(temp !=  null){

//         if(temp.data ==  key){
//             return i;
//         }
//         temp =  temp.next;
//         i++;
//     }
//     return -1;
// }

public int helper(Node head, int key){
    if(head ==  null){
        return -1;
    }

    if(head.data == key){
        return 0;
    }

    int idx = helper(head.next , key);

        if(idx ==  -1){
            return -1;
        }
        return idx+1;
    

}

public int recursiveSerch(int key ){
    return helper(head,key);

}


public void revrses (){
    Node prev = null;
    Node curr =  tail =  head;
    Node next;

    while(curr != null){
        next  = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }
    head  = prev;

}

public  void deletNthforEnd(int n){
    int sz = 0;
    Node temp = head;
    while (temp != null){
        temp = temp.next;
        sz++;
    }

    if(n == sz){
        head = head.next;
        return;
    }

    int i =1;
    int iToFind = sz-n;
    Node prev = head;
    while(i <  iToFind ){
        prev = prev.next;
        i++;

    }
    prev.next = prev.next.next;
    return;

     

}

    public static void main(String args[]) {

        Linkde_list ll = new Linkde_list();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);
        ll.add(2,3);

        ll.printLinkdelist();
        ll.deletNthforEnd(3);

        // ll.removeFirst();
        // ll.Removelast();
 

        // ll.printLinkdelist();
        // System.out.println("Linked list size = "+ll.size);

    //    System.out.println(ll.recursiveSerch(3));
    //    System.out.println(ll.recursiveSerch(10));
        
        // ll.revrses();
        ll.printLinkdelist();
        

       
    }
}
