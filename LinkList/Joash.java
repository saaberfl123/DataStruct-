package LinkList;
/*
约瑟夫环
 */
public class Joash
{
    class node
    {
        int pos;
        node next;
    }
   class header
   {
       node head;
       node tail;
   }
   header header=new header();
    public int n;
    Joash(int n)
    {
        header.head=null;
        header.tail=null;
        this.n = n;
        for(int i=1;i<=n;i++)
        {
            node newNode = new node();
            newNode.next=header.head;
            newNode.pos = i;
            if(i==1)
                header.head=header.tail=newNode;
            else
            {
                header.tail.next=newNode;
                header.tail=newNode;
            }
        }
    }
    public void show()
    {
        node point = header.head;
        do
        {
            System.out.print(point.pos+" ");
            point = point.next;
        }while(point!=header.head);
    }
    public void delete(node pre)
    {
        if(pre.next.next==header.head)
            header.tail=pre;
        pre.next = pre.next.next;
        --this.n;
    }
    public void start(int k)
    {
        node point = header.head;
        while(true)
        {
            if(n==1)
            {
                System.out.println(point.pos);
                break;
            }
           for(int i=1;i<k-1;i++)
           {
               point=point.next;
           }
           delete(point);
           point=point.next;
        }
    }
    public static void main(String[] args)
    {
        Joash joash=new Joash(10);
        joash.start(3);
    }
}

