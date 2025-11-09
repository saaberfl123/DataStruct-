package Queue;
/*
链式队列
 */
public class LinkQueue<T>
{
    /* 数据结构定义 */
    class node
    {
        T data;
        node next;
    }
    /* 表头定义 */
    class header
    {
        node front;
        node rear;
        int num;
    }
    header head = new header();
    /* 初始化一个链式队列 */
    LinkQueue()
    {
        head.front = null;
        head.rear = null;
        head.num = 0;
    }
    /* 插入 */
    public int addQueue(T val)
    {
        node newNode = new node();
        newNode.data = val;
        newNode.next=null;
        if(head.front == null)
        {
            head.front=newNode;
            head.rear=newNode;
        }
        else
        {
            head.rear.next=newNode;
            head.rear=newNode;
        }
        head.num++;
        return 1;
    }
    /* 出列 */
    public T OutQueue()
    {
        if(head.front == null)
        {
            head.rear=null;
            head.num--;
            return null;
        }
        node temp = head.front;
        head.front = head.front.next;
        head.num--;
        return temp.data;
    }
    /* 删除所有 */
    public void deleteAll()
    {
        head.front = null;
        head.num=0;
    }
}
