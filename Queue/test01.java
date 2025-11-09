package Queue;

public class test01
{
    public static void main(String[] args)
    {
        LinkQueue<Integer> queue=new LinkQueue<>();
        queue.addQueue(1);
        queue.addQueue(2);
        queue.addQueue(3);
        queue.addQueue(4);
        queue.deleteAll();
        while(queue.head.num!=0)
        {
            System.out.println(queue.OutQueue());
        }

    }




}
