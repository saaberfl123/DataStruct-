/* 拓扑排序 */
public class TopologicalSort
{
    public static void main(String[] args)
    {
        String[] show={"0", "1", "2", "3",
                "4", "5", "6",};
        MyMap2 myMap2=new MyMap2(show,1);
        myMap2.addMyMap2(0, 1, 1);
        myMap2.addMyMap2(0, 2, 1);
        myMap2.addMyMap2(0, 3, 1);
        myMap2.addMyMap2(1, 2, 1);
        myMap2.addMyMap2(1, 4, 1);
        myMap2.addMyMap2(2, 4, 1);
        myMap2.addMyMap2(2, 5, 1);
        myMap2.addMyMap2(3, 5, 1);
        myMap2.addMyMap2(4, 6, 1);
        myMap2.addMyMap2(5, 4, 1);
        myMap2.addMyMap2(5, 6, 1);
        myMap2.TopologicalSort();
    }
}
