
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

    // Add First
    public void addFirst(int data) {
        Node newNode = new Node(data);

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
        System.out.print(temp.data + " ");
        temp = temp.next;
    }

    System.out.println();
}



public void add(int idx , int data ){
    if(idx ==0){
        addFirst(data);
        return;
    }
    Node newNode = new Node (data);
    Node temp = head;
    int  i =  0;

    while( i < idx-1){
        temp = temp.next;
        i++;
    }
    newNode.next = temp.next;
    temp.next = newNode;
}


    public static void main(String args[]) {

        Linkde_list ll = new Linkde_list();

        // ll.print();
        ll.printLinkdelist();

        ll.addFirst(2);
        // ll.print();
        ll.printLinkdelist();


        ll.addFirst(1);
        //  ll.print();
        ll.printLinkdelist();


        ll.addLast(3);
        // ll.print();
        ll.printLinkdelist();


        ll.addLast(4);
        // ll.print();
        ll.printLinkdelist();

        ll.add(2, 10);

    }
}
