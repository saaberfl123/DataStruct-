public class Prim
{
    public static void main(String[] args)
    {
        /* 算法介绍 */
        //1.从某点开始,将该点所有边的权值信息与原权值数组比较后，放入未激活点且新权值信息小于原有权值信息的值
        //2.在所有未激活节点中，寻找最小边激活
        //3.重复第一步

        String[] show ={"A", "B", "C", "D", "E", "F", "G",};
        MyMap myMap = new MyMap(show,0);
        myMap.addMyMap(0, 1, 12);
        myMap.addMyMap(0, 5, 16);
        myMap.addMyMap(0, 6, 14);
        myMap.addMyMap(1, 2, 10);
        myMap.addMyMap(1, 5, 7);
        myMap.addMyMap(2, 3, 3);
        myMap.addMyMap(2, 4, 5);
        myMap.addMyMap(2, 5, 6);
        myMap.addMyMap(3, 4, 4);
        myMap.addMyMap(4, 5, 2);
        myMap.addMyMap(4, 6, 8);
        myMap.addMyMap(5, 6, 9);
        myMap.Prim(0);
    }
}
