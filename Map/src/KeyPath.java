public class KeyPath
{
    public static void main(String[] args)
    {
        String[] show={
                "V0", "V1", "V2", "V3",
                "V4", "V5", "V6", "V7", "V8"
        };
        MyMap2 myMap2=new MyMap2(show,1);
        myMap2.addMyMap2(0, 1, 6);
        myMap2.addMyMap2(0, 2, 4);
        myMap2.addMyMap2(0, 3, 5);
        myMap2.addMyMap2(1, 4, 1);
        myMap2.addMyMap2(2, 4, 1);
        myMap2.addMyMap2(3, 5, 2);
        myMap2.addMyMap2(4, 6, 9);
        myMap2.addMyMap2(4, 7, 7);
        myMap2.addMyMap2(5, 7, 4);
        myMap2.addMyMap2(6, 8, 2);
        myMap2.addMyMap2(7, 8, 4);
        myMap2.KeyPath();
    }
}
