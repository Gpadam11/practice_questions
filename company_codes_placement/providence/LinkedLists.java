public class LinkedLists {
    Node head; 
    int size;
    LinkedLists(){
        this.size=0;
    }

    class Node{
        String data;
        Node next;

        Node(String data){
            this.data=data;
            this.next=null;
            size++;
        }
    }
    public void AddElement(String data){
        Node newnode=new Node(data);
        if (head==null){
            head=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
    
    }

    public void AddElementlast(String data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            return;
        }
        Node currentnode=head;
        while(currentnode.next!=null){
            currentnode=currentnode.next;
        }
        currentnode.next=newnode;
        newnode.next=null;
    }

    public void printlist(){
        if(head==null){
            System.out.println("empty list");
        return;
        }
        Node currentnode=head;
        while(currentnode!=null){
            System.out.print(currentnode.data+" ");
            currentnode=currentnode.next;
        }
        
    }

    public void deletefirst(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        head=head.next;
        size--;
    }

    public void deletelast(){
        if (head==null){
            System.out.println("empty list");
            return;
        }
        size--;
        Node currNode=head.next;
        while(currNode.next==null){
            currNode=currNode.next; 
        }
        currNode.next=null;
    }
    public void listsize(){
        System.out.println(size);
    }

    public void reverseList(){
        if (head== null ||  head.next==null){
            return;
        }
        Node currNode=head.next;
        Node prevNode=head;
        while(currNode!=null){
            Node nextNode= currNode.next;
            currNode.next=prevNode;
            prevNode=currNode;
            currNode=nextNode;
            
        }
        head.next=null;
        head=prevNode;
    }

    public static void main(String[] args) {
        LinkedLists ll=new LinkedLists();
        ll.AddElement("1");
        ll.AddElement("this");
        ll.AddElementlast("linked");
        ll.AddElementlast("list");
        ll.printlist();
        // ll.listsize();
        // ll.deletelast();
        // ll.printlist();
        // ll.listsize();
        ll.reverseList();
        System.out.println();
        ll.printlist();
    }
    
}

