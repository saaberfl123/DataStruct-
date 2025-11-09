package Queue;

public class test
{
    public static void main(String[] args)
    {
        ArraysQueue<Integer> a = new ArraysQueue<>();
        a.addQueue(0);
        a.addQueue(1);
        a.addQueue(2);
        a.outQueue();
        a.outQueue();
        a.addQueue(3);
        a.addQueue(4);
        System.out.println(a.getElement());
    }



}
