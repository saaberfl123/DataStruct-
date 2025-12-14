/* Kruskal最小生成树算法 */
public class KruskalMiniTree
{
    /* 生成树与最小生成树 */
    //在有n个顶点的连通图中，选择n-1条边，使得这些边和这些顶点组合又是一个连通图
    //这个连通图就叫做该图的生成树，而这些生成树中边权值和最小的就叫做最小生成树

    /* 算法介绍 */
    //使用边集数组表示图，对权值进行排序，按权值从小到大依次遍历排序后的边集数组，
    //判断：如果选择该边，会不会形成环，若会，则跳过该边，否则，直接激活
    //判断是否形成环的方法：并查集，如果这条边的两个元素的组ID相同，则必会形成环
    public static void main(String[] args)
    {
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
        myMap.getEdges();
        myMap.edgesSort();
        myMap.Kruskal();
    }


}
