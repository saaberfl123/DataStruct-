public class Djikstra
{
    public static void main(String[] args)
    {
        String[] show={"0","1","2","3","4","5","6"};
        MyMap map = new MyMap(show,1);
        map.addMyMap( 0, 1, 4);
        map.addMyMap( 0, 2, 6);
        map.addMyMap( 0, 3, 6);
        map.addMyMap( 1, 4, 7);
        map.addMyMap( 1, 2, 1);
        map.addMyMap( 2, 4, 6);
        map.addMyMap( 2, 5, 4);
        map.addMyMap( 3, 2, 2);
        map.addMyMap( 3, 5, 5);
        map.addMyMap( 4, 6, 6);
        map.addMyMap( 5, 4, 1);
        map.addMyMap( 5, 6, 8);
        map.Djikstra(0,6);
    }



}
