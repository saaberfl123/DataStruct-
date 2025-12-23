import java.util.Arrays;

/*
邻接表
 */
/* 边节点定义 */
class edgeNode
{
    int index;      //相应元素的下标
    int weight;     //权重
    edgeNode next;  //下一个节点的指针

    public edgeNode(int index, int weight, edgeNode next)
    {
        this.index = index;
        this.weight = weight;
        this.next = next;
    }
}
    /* 顶点定义 */
class head
 {
    String show;
    //指向第一个节点
    edgeNode firstEdge;
    head(String show, edgeNode firstEdge)
    {
        this.show = show;
        this.firstEdge = firstEdge;
    }
}
public class MyMap2
{
    int isDirection;
    head[] MapHead;
    int[] isVisited;
    int edgeNum;
    int HeadNum;
    public MyMap2(String[] show,int isDirection)
    {
        this.isDirection = isDirection;
        HeadNum = show.length;
        MapHead = new head[HeadNum];
        isVisited = new int[HeadNum];
        edgeNum = 0;
        for(int i = 0; i < HeadNum; i++)
        {
            MapHead[i] = new head(show[i],null);
            isVisited[i]=0;
        }
    }
    /* 连接 index1--->index2 */
    public void addMyMap2(int index1,int index2,int weight)
    {
        edgeNode newNode = new edgeNode(index2,weight,MapHead[index1].firstEdge);
        MapHead[index1].firstEdge=newNode;
        edgeNum++;
        //若无向
        if(isDirection==0)
        {
            edgeNode newNode1 = new edgeNode(index1,weight,MapHead[index2].firstEdge);
            MapHead[index2].firstEdge=newNode1;
            edgeNum++;
        }
    }

    /* 访问 */
    public void visitNode(int index)
    {
        System.out.print(MapHead[index].show+"   ");
    }

    /* DFS */
    public void DFS(int index)
    {
        visitNode(index);
        isVisited[index]=1;
        edgeNode temp = MapHead[index].firstEdge;
        while(temp!=null)
        {
            //如果未访问
            if(isVisited[temp.index]==0)
                DFS(temp.index);
            temp=temp.next;
        }
    }
    /* 清空已经访问的数组 */
    public void initArr()
    {
        this.isVisited=new int[HeadNum];
    }

    /* BFS */
    public void BFS(int index)
    {
        int front=0,rear=0;
        int[] queue=new int[HeadNum];
        /* 初始化队列 */
        rear=(rear+1)%HeadNum;
        queue[rear]=index;
        isVisited[index]=1;
        while(front!=rear)
        {
            //取任务
            front=(front+1)%HeadNum;
            edgeNode temp = MapHead[queue[front]].firstEdge;
            visitNode(queue[front]);
            //存任务
            while(temp!=null)
            {
                if(isVisited[temp.index]==0)
                {
                    isVisited[temp.index]=1;
                    rear=(rear+1)%HeadNum;
                    queue[rear]=temp.index;
                }
                temp=temp.next;
            }
        }
    }

    /* 拓扑排序 */
    //做事的先后问题
    public void TopologicalSort()
    {
        //1.统计所有元素的入度
        int[] inDegree=new int[HeadNum];
        for(int i=0;i<HeadNum;i++)
        {
            edgeNode temp = MapHead[i].firstEdge;
            while(temp!=null)
            {
                inDegree[temp.index]++;
                temp=temp.next;
            }
        }
        //2.一旦检测到入度为0的元素，放入缓存区
        int[] stack=new int[HeadNum];
        int top=-1;
        for(int i=0;i<HeadNum;i++)
        {
            if(inDegree[i]==0)
                stack[++top]=i;
        }
        //3.对缓存区的元素进行处理,处理一个元素,需要把他从缓存区内取出，进行打印输出处理，然后减去对应的入度,减的同时重复第二步，直到栈为空
        while(top!=-1)
        {
            visitNode(stack[top]);
            edgeNode temp = MapHead[stack[top--]].firstEdge;
            while(temp!=null)
            {
                inDegree[temp.index]--;
                if(inDegree[temp.index]==0)
                    stack[++top]=temp.index;
                temp=temp.next;
            }
        }
    }


    /* 重要路径问题 */
    public void KeyPath()
    {
        int[] ETV=new int[HeadNum];
        int[] LTV=new int[HeadNum];
        Arrays.fill(ETV,0);
        //1.找到所有节点的ETV(事件最早发生时间) 等价于所有人到达该节点所需的时间
        //(需要使用拓扑排序，这样才能直到这个节点的所有入度都被处理完毕了)
        //对每一个入度为0的点进行处理的时候,都会寻找这个点的出度,并且删除对应的入度，
        //同时,如果这个点到下个点的时间是所有点到下个点时间最长的话，那么他就是ETV
        int[] inDegree=new int[HeadNum];
        for(int i=0;i<HeadNum;i++)
        {
            edgeNode temp = MapHead[i].firstEdge;
            while(temp!=null)
            {
                inDegree[temp.index]++;
                temp=temp.next;
            }
        }
        int[] stack=new int[HeadNum];
        int top=-1;
        for(int i=0;i<HeadNum;i++)
        {
            if(inDegree[i]==0)
                stack[++top]=i;
            //存的是元素的下标
        }
        //反转拓扑排序栈,为了计算LTV
        int[] reverseStack=new int[HeadNum];
        int reverseTop=-1;
        while(top!=-1)
        {
            int nowNode=stack[top--];//暂存当前节点
            reverseStack[++reverseTop]=nowNode;
            edgeNode temp = MapHead[nowNode].firstEdge;
            while(temp!=null)
            {
                inDegree[temp.index]--;
                //如果当前路径的长度大于ETV中存的长度,更新ETV
                if(ETV[nowNode]+temp.weight>ETV[temp.index])
                    ETV[temp.index]=ETV[nowNode]+temp.weight;
                if(inDegree[temp.index]==0)
                    stack[++top]=temp.index;
                temp=temp.next;
            }
        }
        //如果有环直接return
        if(reverseTop!=HeadNum-1)return;
        //2.更新LTV,从最后一个节点起,如果该节点之后的某个节点的LTV减去对应边的权值是该节点之后所有点减去对应边权值最小的话，那么该边就是LTV
        //(也就是这个家伙最多能拖多久而不会影响工期的意思)
        int lastIndex=reverseStack[reverseTop--];
        LTV[lastIndex]=ETV[lastIndex];
        Arrays.fill(LTV,LTV[lastIndex]);
        while(reverseTop!=-1)
        {
            int nowNode=reverseStack[reverseTop--];
            edgeNode temp = MapHead[nowNode].firstEdge;
            while(temp!=null)
            {
                if(LTV[temp.index]-temp.weight<LTV[nowNode])
                    LTV[nowNode]=LTV[temp.index]-temp.weight;
                temp=temp.next;
            }
        }
        //3.更新ETE和LTE
        //ETE是边最早发生时间,LTE是边最晚发生时间 ETE就是ETV LTE就是下个顶点的LTV-权值
        //直接计算是否是关键路径 ETE LTE 是否相等
        for(int i=0;i<HeadNum;i++)
        {
            edgeNode temp = MapHead[i].firstEdge;
            while(temp!=null)
            {
                if(ETV[i]==LTV[temp.index]-temp.weight)
                    System.out.printf("<%d>---%d---<%d>\n",i,temp.weight,temp.index);
                temp=temp.next;
            }
        }
    }






    public static void main(String[] args)
    {
        String[] nodeNames= {"A","B","C","D","E"};
        MyMap2 map = new MyMap2(nodeNames,1);
        map.addMyMap2(0,4,1);
        map.addMyMap2(0,3,1);
        map.addMyMap2(0,1,1);
        map.addMyMap2(1,4,1);
        map.addMyMap2(1,2,1);
        map.addMyMap2(2,0,1);
        map.addMyMap2(3,2,1);
        //map.DFS(0);
        map.initArr();
        map.BFS(0);
        System.out.println();
    }









    }






