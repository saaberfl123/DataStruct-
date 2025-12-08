/*
图的邻接矩阵存储和DFS BFS 遍历
 */
public class MyMap
{
    private String[] show;

    //表示边的数组
    private int[][] edge;

    //存储元素是否被访问
    private int[] isVisited;

    //是否有向 0无向 1有向
    private int isDirection;

    //元素个数
    private int elementNum;

    //初始化
    public MyMap(String[] show,int isDirection)
    {
        this.isDirection=isDirection;
        this.show =show;
        elementNum=show.length;
        edge=new int[elementNum][elementNum];
        isVisited=new int[elementNum];
        for (int i = 0; i < elementNum; i++)
        {
            isVisited[i]=0;
            for (int j = 0; j < elementNum; j++)
            {
                edge[i][j]=0;
            }
        }
    }

    //连接两个元素 有向 index1--->index2
    public void addMyMap(int index1, int index2,int weight)
    {
        if(weight<=0||index1==index2||index1<0||index2<0||index1>=elementNum||index2>=elementNum)
            return;
        edge[index1][index2]=weight;
        if(isDirection==0)
            edge[index2][index1]=weight;
    }

    //访问元素
    private void visiting(int index)
    {
        System.out.print(show[index]+"   ");
    }

    //DFS
    public void DFS(int NowIndex)
    {
        visiting(NowIndex);//访问当前节点
        isVisited[NowIndex]=1;//当前节点标记为已访问
        for(int i=0;i<elementNum;i++)
        {
            if(edge[NowIndex][i]!=0&&isVisited[i]==0)
                DFS(i);
        }
    }
    //清空临时数组
    public void init()
    {
        isVisited=new int[elementNum];
    }

    //BFS
    public void BFS(int index)
    {
        init();
        int front=0;
        int rear=0;
        int[] data= new int[elementNum];
        //初始化第一个任务
        rear=(rear+1)%elementNum;
        data[rear]=index;
        while(front!=rear)
        {
            //取任务
            front=(front+1)%elementNum;
            visiting(data[front]);
            isVisited[data[front]]=1;
            for(int i=0;i<elementNum;i++)
            {
                if(edge[data[front]][i]!=0&&isVisited[i]==0)
                {
                    isVisited[i]=1;
                    rear=(rear+1)%elementNum;
                    data[rear]=i;
                }
            }
        }





    }




    public static void main(String[] args)
    {
        String[] nodeNames= {"V1", "V2", "V3", "V4", "V5", "V6", "V7", "V8"};
        MyMap map = new MyMap(nodeNames,0);
        map.addMyMap(0,1,1);
        map.addMyMap(0,2,1);
        map.addMyMap(1,3,1);
        map.addMyMap(1,4,1);
        map.addMyMap(2,5,1);
        map.addMyMap(2,6,1);
        map.addMyMap(3,7,1);
        map.addMyMap(4,7,1);
        map.addMyMap(5,6,1);
        map.DFS(0);
        System.out.println();
        map.BFS(0);
    }


}
