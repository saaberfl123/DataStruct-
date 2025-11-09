package Stack;
/*
链式栈1
 */
public class LinkStack<T>
{
    /* 数据结构定义 */
    class node
    {
        T data;
        node next;
    }
    /* 表头 */
    class header
    {
        node top;
        int count;
    }
    header head = new header();
    /* 初始化 */
    LinkStack()
    {
        head.top=null;
        head.count=0;
    }
    /* 压栈 */
    public void push(T val)
    {
        node newnode = new node();
        newnode.data=val;
        newnode.next= head.top;
        head.top=newnode;
        ++head.count;
    }
    /* 弹栈 */
    public T pop()
    {
        if(head.top==null)
        {
            System.out.println("Stack empty!");
            return null;
        }
        else
        {
            node temp=head.top;
            head.top=head.top.next;
            --head.count;
            return temp.data;
        }
    }
    /* 查看栈顶元素 */
    public T getTopLinkStack()
    {
        if(head.top==null)
            return null;
        return head.top.data;
    }
}
