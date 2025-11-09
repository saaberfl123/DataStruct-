package Stack;
/*
满递增顺序栈
 */
public class Stack<T>
{
    final int MAXSIZE=10;
    /* 数据结构的定义 */
    public int top;//栈顶指针,指向最后插入的元素
    public Object []data=new Object[MAXSIZE];
    /* 初始化栈 */
    Stack()
    {
        this.top=-1;
    }
    /* 压栈 */
    public void push(T val)
    {
        if(top>=MAXSIZE-1)
            System.out.println("Stack full");
        else
            data[++top]=val;
    }
    /* 弹栈 */
    public T pop()
    {
        if(top==-1)
        {
            System.out.println("Stack empty");
            return null;
        }
        else
            return (T)data[top--];
    }
    /* 查看栈顶元素 */
    public T getTopStack()
    {
        return (T)data[top];
    }
}

