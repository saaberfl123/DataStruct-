package Stack;

public class test
{
    public static void main(String[] args)
    {
        LinkStack<Integer> stack = new LinkStack<Integer>();
        stack.push(1);
        stack.push(2);
        System.out.println(stack.pop());
        System.out.println(stack.pop());
    }
}
