package LinkList;
/*
带头指针的链表
没啥难度 其实就是新增一个临时头结点 其它跟带头结点的链表没有任何区别
 */
public class LinkTable
{
    /* 节点数据设计 */
    public static class node
    {
        public int data;
        //指向下个节点的指针(引用)
        public node next;
    }
    /* 表头数据设计 */
    public static class header
    {
        /* 头指针 指向首元节点 不需要new */
        node head;
        int num;
    }
    header header = new header();
    /* 初始化表头 */
    public LinkTable()
    {
        this.header.head=null;
        this.header.num = 0;
    }
   /* 插入的核心逻辑 */
   public void insert(node pre, int val)
   {
       //新节点
       node newNode = new node();
       newNode.data = val;
       newNode.next = pre.next;
       pre.next = newNode;
       this.header.num++;
   }
   /* 头插法 */
   public void headInsert(int val)
   {
       //搞一个临时节点
       node dummyNode = new node();
       //人为添加头结点
       dummyNode.next =header.head;
       insert(dummyNode, val);
       //指向首元节点
       header.head=dummyNode.next;
       dummyNode.next=null;
   }
   /* 尾插法 */
   public void backInsert(int val)
   {
       node pre=new node();
       pre.next=header.head;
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
    /* 删除的核心逻辑 */
    public void delete(node pre)
    {
        if(pre.next!=null)
            pre.next=pre.next.next;
        --this.header.num;
        //Java 自动释放了没有指向的内存
    }
    /* 删除指定位置 */
    public void deletePos(int pos)
    {
        node pre = new node();
        pre.next=header.head;
        if(pos<0||pos>header.num-1)
            return;
        else
        {
            for(int i=0;i<pos;i++)
                pre=pre.next;
            delete(pre);
        }
    }
   /* 展示链表 */
   public void showTable()
   {
       System.out.print("Link List["+this.header.num+"] ");
       node temp=header.head;
       for(int i=0;i<this.header.num;i++)
       {
           if(temp!=null)
           {
               System.out.print(temp.data+" ");
               temp=temp.next;
           }
       }
   }
    public static void main(String[] args)
    {
        LinkTable lt=new LinkTable();
        lt.headInsert(1);
        lt.backInsert(2);
        lt.deletePos(1);
        lt.showTable();
    }


}
