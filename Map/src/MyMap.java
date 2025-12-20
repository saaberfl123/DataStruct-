import java.util.Arrays;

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

    //边个数
    private int edgeNum;

    //边定义
    public class edge implements Comparable<edge>
    {
        int tailIndex;
        int headIndex;
        int weight;

        public edge(int tailIndex, int headIndex, int weight)
        {
            this.tailIndex = tailIndex;
            this.headIndex = headIndex;
            this.weight = weight;
        }

        @Override
        public int compareTo(edge o)
        {
            return weight-o.weight;
        }
    }

    //边集数组
    public edge[] edges;



    //初始化
    public MyMap(String[] show,int isDirection)
    {
        this.elementNum=0;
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
                edge[i][j]=Integer.MAX_VALUE;
            }
        }
    }

    //连接两个元素 有向 index1--->index2
    public void addMyMap(int index1, int index2,int weight)
    {
        if(weight<=0||index1==index2||index1<0||index2<0||index1>=elementNum||index2>=elementNum)
            return;
        edge[index1][index2]=weight;
        edgeNum++;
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

    //获取边集数组
    public void getEdges()
    {
        edges=new edge[edgeNum];
        int count=0;
        for(int i=0;i<elementNum;i++)
        {
            for(int j=i+1;j<elementNum;j++)     //上三角
            {
                if (edge[i][j] > 0&&edge[i][j]<Integer.MAX_VALUE)
                {
                    edges[count++]=new edge(i,j,edge[i][j]);
                }
            }
        }
    }

    //对边集数组进行排序
    public void edgesSort()
    {
        Arrays.sort(edges);
    }

    //初始化并查集
    private int[] group=new int[elementNum];

    //查找组ID
    private int FindRoot(int index)
    {
        while(index !=group[index])
        {
            index=group[index];
        }
        return index;
    }

    //Kruskal算法
    public void Kruskal()
    {
        int minSum=0;
        group=new int[elementNum];
        //结果数组
        edge[] result=new edge[elementNum-1];
        for(int i=0;i<elementNum;i++)
        {
              group[i]=i;
        }
        int count=0;
        //开始选边
        for(int i=0;i<edgeNum;i++)
        {
            int aRoot=FindRoot(edges[i].tailIndex);
            int bRoot=FindRoot(edges[i].headIndex);
            if(aRoot!=bRoot)
            {
                minSum+=edges[i].weight;
                result[count++]=edges[i];
                group[bRoot]=group[aRoot];
            }
            if(count==elementNum-1)break;
        }
        for(int i=0;i<elementNum-1;i++)
        {
            System.out.println(show[result[i].tailIndex]+"---("+result[i].weight+")---"+show[result[i].headIndex]);
        }
        System.out.println(minSum);
    }

    //Prim算法
    public void Prim(int startV)
    {
        int total=0;
        edge[] PrimEdge=new edge[elementNum-1];
        int[] cost=new int[elementNum];//权值数组
        int[] from=new int[elementNum];//从哪个元素来
        int[] mark=new int[elementNum];//是否激活
        //初始化各个信息
        for(int i=0;i<elementNum;i++)
        {
            cost[i]=Integer.MAX_VALUE;
            from[i]=-1;
            mark[i]=0;
        }
        mark[startV]=1;//初始点被激活
        //初始化该点的各个信息
        for(int i=0;i<elementNum;i++)
        {
            if(edge[startV][i]<Integer.MAX_VALUE&&edge[startV][i]!=0)
            {
                cost[i]=edge[startV][i];
                from[i]=startV;
            }
        }
        //在所有未激活点中,找最小权值边激活
        int count=0;
        for(int i=0;i<elementNum-1;i++)
        {
            int point=-1;
            int mini=Integer.MAX_VALUE;
            for(int j=0;j<elementNum;j++)
            {
                if(cost[j]<mini&&mark[j]==0)
                {
                    point=j;
                    mini=cost[j];
                }
            }
            //激活节点与边
            mark[point]=1;
            cost[point]=mini;
            from[point]=startV;
            startV=point;
            PrimEdge[count++]=new edge(from[point],point,cost[point]);
            for(int j=0;j<elementNum;j++)
            {
                if(edge[point][j]<Integer.MAX_VALUE&&edge[point][j]!=0)
                {
                    cost[j]=edge[point][j];
                    from[j]=point;
                }
            }
        }
        for(int i=0;i<elementNum-1;i++)
        {
            total+=PrimEdge[i].weight;
            System.out.printf("[%s]----<%d>----[%s]\n",show[PrimEdge[i].tailIndex],PrimEdge[i].weight,show[PrimEdge[i].headIndex]);
        }
        System.out.println(total);

    }

    public void Djikstra(int startV,int endV)
    {
        int[] dist=new int[elementNum];//当前能找到的最短路径
        int[] mark=new int[elementNum];//是否找到最短路径
        int[] path=new int[elementNum];//从哪个元素来的
        for(int i=0;i<elementNum;i++)
        {
            dist[i]=Integer.MAX_VALUE;
            mark[i]=0;
            path[i]=-1;//一开始都没路径
        }
        //算法思想
        //1.将激活节点的边权值与dist数组中对应点的权值进行比较,如果小,则更新
        //2.找到dist数组中的最短路径,激活路径的对应节点,此时对应的最短路径就是该节点的最短路径
        //3.重复第一步
        //初始化更新
        mark[startV]=1;
        for(int i=0;i<elementNum;i++)
        {

            if(edge[startV][i]<Integer.MAX_VALUE&&edge[startV][i]!=0)
            {
                path[i]=startV;
                dist[i]=edge[startV][i];
            }
        }
        dist[startV]=0;
        for(int i=0;i<elementNum-1;i++)
        {
            //找到dist中的最短路径就是到该节点的最短路径，不可能存在比他更短的路径并且还没访问的了
            //就是在目前激活节点的情况下，是最优解了,而未激活的节点到原点的距离肯定比已激活的节点大
            //不证明了......数学归纳法这一块
            int mini=Integer.MAX_VALUE;
            int point=-1;
            for(int j=0;j<elementNum;j++)
            {
                if(dist[j]<mini&&mark[j]==0)
                {
                    mini=dist[j];
                    point =j;
                }
            }
            mark[point]=1;
            //激活新的节点,并更新dist的值
            for(int j=0;j<elementNum;j++)
            {
                //如果dist中到j节点的距离大于dist[point](最短距离)+point到j的距离,就说明找到了一条更短的路径
                //这时候就需要更新dist数组了
                if(edge[point][j]<Integer.MAX_VALUE&&dist[j]>edge[point][j]+dist[point]&&mark[j]==0)
                {
                    dist[j]=edge[point][j]+dist[point];
                    path[j]=point;
                }
            }
        }
        int top=-1;
        int[] stack=new int[elementNum];
        System.out.println(dist[endV]);
        for(int i=0;i<elementNum;i++)
        {
            if(endV==-1)break;

            stack[++top]=endV;
            endV=path[endV];
        }
       while(top!=-1)
       {
            System.out.printf("[%d]   ",stack[top--]);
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
