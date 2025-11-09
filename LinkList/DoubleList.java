package LinkList;
/*
带头结点的双向链表
 */
public class DoubleList
{
    /* 节点定义 */
    public class node
    {
        node next;
        int data;
        //指向上一个节点的指针 头结点的prev是尾结点
        node prev;
    }
    /* 表头定义 */
     class header
    {
        node head = new node();
        int num;
    }
    header header=new header();
    /* 初始化表头 */
    DoubleList()
    {
        header.num=0;
        //方便统一插入删除的代码
        header.head.prev=header.head;
        header.head.next=header.head;
    }
    /* 插入的核心逻辑 */
    private void insert(node newnode,node prev,node next)
    {
        next.prev=newnode;
        newnode.next=next;
        newnode.prev=prev;
        prev.next=newnode;
    }
    /* 头插 */
    public void insertHead(int val)
    {
        node newnode=new node();
        newnode.data=val;
        insert(newnode,header.head,header.head.next);
        this.header.num++;
    }
    /* 尾插 */
    public void insertRear(int val)
    {
        node newnode=new node();
        newnode.data=val;
        insert(newnode,header.head.prev,header.head);
        this.header.num++;
    }
    /* 展示 */
    public void showDoubleLinkList()
    {
        System.out.print("Double Link List["+header.num+"]  ");
        node temp=header.head.next;
        while(temp!=header.head)
        {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    /* 删除的核心逻辑 */
    private void delete(node delnode)
    {
        delnode.prev.next=delnode.next;
        delnode.next.prev=delnode.prev;
    }
    /* 删除对应数值 */
    public void deleteVal(int val)
    {
        node temp=header.head.next;
        while(temp!=header.head)
        {
            if(temp.data==val)
            {
                delete(temp);
                header.num--;
            }
            temp=temp.next;
        }
    }
    /* 删除所有元素 */
    public void deleteAll()
    {
        node temp=header.head.next;
        while(temp!=header.head)
        {
           delete(temp);
           header.num--;
           temp=temp.next;
        }
        //最后再初始化表头
        header.head.prev=header.head;
        header.head.next=header.head;
    }
    public static void main(String[] args)
    {
        DoubleList list=new DoubleList();
        list.insertHead(1);
        list.insertHead(2);
        list.insertRear(3);
        list.deleteVal(1);
        list.deleteAll();
        list.showDoubleLinkList();
    }









}
