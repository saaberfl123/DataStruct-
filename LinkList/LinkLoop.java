package LinkList;
/*
单向循环链表
带头结点
 */
public class LinkLoop
{
    /* 节点定义 */
    class Node
    {
        int data;
        Node next;
    }
    /* 表头定义 */
    class header
    {
        // 头结点 这是节点！
        Node head=new Node();
        int num;
        // 指向尾节点 这是指针！
        Node rear;
    }
    header header = new header();
    /* 初始化表头 */
    LinkLoop()
    {
        header.num=0;
        header.head.next=header.head;
        header.rear=header.head;
    }
    /* 插入的核心逻辑 */
    public void insert(Node pre, int val)
    {
        //新节点
        Node newNode = new Node();
        newNode.data = val;
        newNode.next = pre.next;
        pre.next = newNode;
        this.header.num++;
        //如果是最后一个元素 更新尾指针
        if(newNode.next==header.head)
            header.rear=newNode;
    }
    /* 头插法 */
    public void insertHead(int val)
    {
        insert(header.head,val);
    }
    /* 尾插法 */
    public void insertBack(int val)
    {
        insert(header.rear,val);
    }
    /* 删除的核心逻辑 */
    public void delete(Node pre)
    {
        if(pre.next.next==header.head)
            header.rear=pre;
        pre.next = pre.next.next;
        header.num--;
    }
    /* 删除对应值法 */
    public void deleteVal(int val)
    {
        Node pre = header.head;
        while(pre.next!=header.head)
        {
            if(pre.next.data==val)
            {
                delete(pre);
                return;
            }
            pre = pre.next;
        }
    }
    /* 清空链表 */
    public void clearLinkLoop()
    {
        while(header.head.next!=header.head)
        {
            delete(header.head);
        }
    }
    /* 展示链表 */
    public void showLinkLoop()
    {
        System.out.print("Link Loop["+header.num+"] ");
        Node temp = header.head.next;
        while(temp!=header.head)
        {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }

    public static void main(String[] args)
    {
        LinkLoop linkLoop = new LinkLoop();
        linkLoop.insertBack(2);
        linkLoop.insertHead(1);
        linkLoop.deleteVal(2);
       // linkLoop.clearLinkLoop();
        linkLoop.showLinkLoop();
    }











}
