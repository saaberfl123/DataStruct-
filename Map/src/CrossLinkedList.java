/* 十字链表 */
public class CrossLinkedList
{
    //为了方便统计有向图的出度和入度

    /* 边的定义 */
    //tail--->head
    public class edgeNode
    {
        int tailIndex;
        edgeNode tailNext;
        int headIndex;
        edgeNode headNext;
        int weight;     //权重

        public edgeNode(int tailIndex, edgeNode tailNext, int headIndex, edgeNode headNext,int weight)
        {
            this.tailIndex = tailIndex;
            this.tailNext = tailNext;
            this.headIndex = headIndex;
            this.headNext = headNext;
        }
    }

    /* 节点定义 */
    public class graphNode
    {
        int no;
        String show;
        edgeNode firstOut;      //出度指针
        edgeNode firstIn;       //入度指针

        public graphNode(int no, String show, edgeNode firstOut, edgeNode firstIn)
        {
            this.no = no;
            this.show = show;
            this.firstOut = firstOut;
            this.firstIn = firstIn;
        }
    }

    graphNode[] graphNodes;
    public int edgeNum;
    public int nodeNum;

    /* 初始化 */
    public CrossLinkedList(String[] show)
    {
        graphNodes = new graphNode[show.length];
        for(int i = 0; i < show.length; i++)
        {
            graphNodes[i] = new graphNode(i,show[i],null,null);
            nodeNum++;
        }
    }

    /* 连接边 */
    //tail-->head
    public void addEdge(int tailIndex, int headIndex, int weight)
    {
        //创建新边
        edgeNode newNode = new edgeNode(tailIndex,null,headIndex,null,weight);
        //处理出度 头插法
        newNode.tailNext=graphNodes[tailIndex].firstOut;
        graphNodes[tailIndex].firstOut=newNode;
        //处理入度 头插法
        newNode.headNext=graphNodes[headIndex].firstIn;
        graphNodes[headIndex].firstIn=newNode;
        edgeNum++;
    }

    /* 计算出度 */
    public int OutDegree(int no)
    {
        int sum=0;
        edgeNode temp = graphNodes[no].firstOut;
        while(temp!=null)
        {
            sum++;
            temp=temp.tailNext;
        }
        return sum;
    }
    /* 计算入度 */
    public int InDegree(int no)
    {
        int sum=0;
        edgeNode temp = graphNodes[no].firstIn;
        while(temp!=null)
        {
            sum++;
            temp=temp.headNext;
        }
        return sum;
    }

    public static void main(String[] args)
    {
        String[] show={"V0","V1","V2","V3"};
        CrossLinkedList list = new CrossLinkedList(show);
        list.addEdge( 0, 3, 1);
        list.addEdge( 1, 0, 1);
        list.addEdge(1, 2, 1);
        list.addEdge( 2, 0, 1);
        list.addEdge(2, 1, 1);
        System.out.println(list.OutDegree(2));
        System.out.println(list.InDegree(2));
    }




}
