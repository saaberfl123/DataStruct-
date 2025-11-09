package Queue;
/*
顺序队列 浪费一个空间的做法
先加再出
front永远指向待出列元素的前一个位置
rear永远指向队尾元素
先出再加
front永远指向待出列元素
rear永远指向队尾元素的下一个位置(待插入位置)
环形队列如果不留空白 头尾重合就会出现空和满这两种情况
而留空白之后  空白始终夹在头尾之间，只有一开始是重合，这样就能区分了
 */
public class ArraysQueue<T>
{
    /* 数据结构的定义 */
    //最大容量
    final int MAXSIZE = 4;
    //数据数组
    Object [] data=new Object[MAXSIZE];
    //指向第一个元素的索引
    int front;
    //指向最后一个元素的索引
    int rear;
    /* 初始化顺序队列 */
    ArraysQueue()
    {
        front=rear=0;
    }
    /* 判断队列是否为空 */
    public boolean isEmpty()
    {
        return front==rear;
    }
    /* 判断队列是否为满 */
    public boolean isFull()
    {
        return (rear+1)%MAXSIZE==front;
    }
    /* 插入元素 */
    public int addQueue(T val)
    {
        //插入失败
        if(isFull())
            return 0;
        else
        {
            //先赋值再加 指向的是插入位置
            data[rear]=val;
            rear=(rear+1)%MAXSIZE;
            return 1;
        }
    }
    /* 删除元素 */
    public int outQueue()
    {
        if(isEmpty())
            return 0;
        else
        {
            //出队列也是先出再加
            data[front]=null;
            front=(front+1)%MAXSIZE;
            return 1;
        }
    }
    /* 获取队列首元素(但不删除) */
    public T getElement()
    {
        return (T)data[front];
    }
}
