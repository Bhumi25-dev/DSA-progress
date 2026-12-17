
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
        System.out.println("");
    }

    static Node deleteByVal(Node head,int key){
        if(head == null){
            System.out.println("List is empty");
            return null;
        }
        if(head.data == key) return head.next;
        Node temp = head;
        while(temp.next!=null){
            if(temp.next.data == key){
                temp.next = temp.next.next;
                return head;                
            }
        }
        System.out.println("Element not found in the List");
        return head;
    }

    static Node deleteByPos(Node head,int pos){
        if(head == null){
            System.out.println("List is empty");
            return null;
        }
        if(pos==1){
            return head.next;
        }
        Node temp = head;
        int ctr = 1;
        while(ctr<pos && temp!=null){
            temp = temp.next;
            ctr++;
        }
        if(temp != null){
            temp.next = temp.next.next;
            return head;
        }
        System.out.println("Position does not exist");
        return head;

    }

    static Node insertElement(Node head,int ele){
        Node temp = new Node(ele,null);
        if(head == null) return temp;
        Node temp1 = head;
        while(temp1.next != null) temp1 = temp1.next;
        temp1.next = temp;
        return head;
    }

    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        Node head = ConvertArrtoLL(arr);
        display(head);
        head = deleteByVal(head, 1);
        display(head);
        head = deleteByPos(head, 3);
        display(head);
        head = insertElement(head, 10);
        display(head);
    }
}