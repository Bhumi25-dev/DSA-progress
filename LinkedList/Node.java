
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
            temp = temp.next;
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

    static Node deleteHead(Node head){
        return deleteByPos(head,1);
    }

    static Node deleteTail(Node head){
        if(head == null){
            System.out.println("List is Empty");
            return null;
        }
        if(head.next == null) return null;
        Node temp = head;
        while(temp.next.next!=null) temp = temp.next;
        temp.next = null;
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

    static Node insertByPos(Node head, int ele, int pos){
        Node temp = new Node(ele);
        if(pos == 1){
            temp.next = head;
            return temp;
        }
        int ctr = 2;
        Node temp1 = head;
        while(ctr<pos && temp1!=null){
            ctr++;
            temp1=temp1.next;
        }
        if(temp1!=null){
            temp.next = temp1.next;
            temp1.next = temp;
            return head;
        }
        System.out.println("Position does not exist");
        return head;
    }

    static Node insertAtHead(Node head, int ele){
        return insertByPos(head, ele, 1);
    }

    static Node insertBeforeX(Node head,int ele, int x){
        Node temp = new Node(ele,null);
        if (head == null) {
            System.out.println(x + " does not exist in Linked List");
            return head;
        }
        if(head.data == x){
            temp.next = head;
            return temp;
        }
        Node temp1 = head;
        while(temp1.next != null){
            if(temp1.next.data == x){
                temp.next = temp1.next;
                temp1.next = temp;
                return head;
            }
            temp1 = temp1.next;
        }
        System.out.println(x+" does not exist in Linked List");
        return head;
    }

    static boolean searchX(Node head,int x){
        if(head==null){
            System.err.println("List is Empty");
            return false;
        }
        Node temp = head;
        while(temp!=null){
            if(temp.data == x) return true;
            temp = temp.next;
        }
        return false;
    }

    static int lengthOfLL(Node head){
        Node temp = head;
        int ctr = 0;
        while(temp != null){
            ctr++;
            temp = temp.next;
        }
        return ctr;
    }

    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        Node head = ConvertArrtoLL(arr);
        display(head);
        head = insertElement(head, 20);
        System.err.println("Length of LL: "+lengthOfLL(head));
    }
}