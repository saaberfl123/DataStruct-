package LinkList;
/*
带头结点的链表
 */
/* !tips!
这会修改head指向的对象
head = head.next;
这会修改prev指向的对象的next字段
prev.next = prev.next.next;
所以 只有"."之后才会修改指向对象里面的内容 否则都是修改指向的对象
 */
public class LinkList
{
    /* 节点数据设计 */
    public static class node
    {
        public int data;
        //指向下个节点的指针(引用)
        public node next;
    }
    /* 表头数据设计 */
    public  class headTable
    {
        //头节点
        /*
        头结点(相当于表头)由 一个节点对象和节点数组成
         */
        //这里需要new的原因
        //public node head; 相当于创建了一个指针 并没有开辟内存空间 这和头结点的定义是违背的
        //头结点要求的是一个对象 而不是要指向某个对象的指针
        public node head=new node();
        public int num;
    }
    headTable header=new headTable();
    LinkList()
    {
        this.header.num=0;
        this.header.head.next=null;
    }
    /* 插入的核心逻辑 */
    public void insert(node pre,int val)
    {
        //新节点
        node newNode = new node();
        newNode.data = val;
        newNode.next = pre.next;
        pre.next = newNode;
        this.header.num++;
    }
    /* 删除的核心逻辑 */
    public void delete(node pre)
    {
        if(pre.next!=null)
            pre.next=pre.next.next;
        --this.header.num;
        //Java 自动释放了没有指向的内存
    }
    /* 尾插法 */
    public void backInsert(int val)
    {
        node pre=header.head;
        while(true)
        {
            if(pre.next==null)
            {
                insert(pre,val);
                break;
            }
            else
                pre =pre.next;
        }
    }
    /* 头插法 */
    public void headInsert(int val)
    {
        insert(header.head,val);
    }
    /* 删除对应值法 */
    public void deleteValue(int val)
    {
        node pre = header.head;
        for(int i=0;i<header.num;i++)
        {
            if(pre.next.data==val)
                break;
            pre=pre.next;
        }
        //到最后一位还没找到 删除失败
        if(pre.next==null)
            return;
        delete(pre);
    }
    /* 删除对应位置法 */
    public void deletePos(int pos)
    {
        node pre = header.head;
        if(pos<0||pos>header.num-1)
            return;
        else
        {
            for(int i=0;i<pos;i++)
                pre=pre.next;
            delete(pre);
        }
    }
    /* 删除所有元素 */
    public void deleteAllNode()
    {
        //固定头结点 删除后面所有元素
        while(header.head.next!=null)
        {
            delete(header.head);
        }
    }
    /* 展示链表 */
    public void showLinkList()
    {
        System.out.print("Link List["+this.header.num+"] ");
        node temp=header.head;
        for(int i=0;i<this.header.num;i++)
        {
            if(temp.next!=null)
                System.out.print(temp.next.data+" ");
            temp=temp.next;
        }
    }

    public static void main(String[] args)
    {
        LinkList list=new LinkList();
        list.backInsert(0);
        list.backInsert(1);
        list.backInsert(2);
        list.backInsert(3);
        list.backInsert(4);
        //list.deleteValue(2);
        //list.deletePos(0);
        list.deleteAllNode();
        list.showLinkList();
    }









}
