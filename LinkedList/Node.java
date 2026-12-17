
public class Node {
    int data;
    Node next;

    Node(int data,Node next){
        this.data = data;
        this.next = next;
    }

    Node(int data){
        this.data = data;
        this.next = null;
    }

    static Node ConvertArrtoLL(int[] arr){
        Node head = new Node(arr[0]);
        Node mover = head;
        for(int i=1;i<arr.length;i++){
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    }

    static void display(Node head){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data);
            if(temp.next!=null) System.out.print("->");
            temp = temp.next;
        }
    }

    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        Node head = ConvertArrtoLL(arr);
        display(head);
    }
}