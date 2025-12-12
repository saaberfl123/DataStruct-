/* 临接多重表 */
public class AdjacentMultipleTable
{
    //用于解决无向图的问题 节省空间 方便删除
    /* 边的定义 */
    public class edgeNode
    {
        int iIndex;
        edgeNode iNext;
        int jIndex;
        edgeNode jNext;
        int weight;
        boolean isVisited=false;

        public edgeNode(int iIndex, edgeNode iNext, int jIndex, edgeNode jNext, int weight)
        {
            this.iIndex = iIndex;
            this.iNext = iNext;
            this.jIndex = jIndex;
            this.jNext = jNext;
            this.weight = weight;
        }
    }

    /* 顶点的定义 */
    public class graphNode
    {
        int no;
        String show;
        edgeNode firstEdge;

        public graphNode(int no, String show, edgeNode firstEdge)
        {
            this.no = no;
            this.show = show;
            this.firstEdge = firstEdge;
        }
    }

    graphNode[] graphNodes;
    int nodesNum;
    int edgesNum;

    /* 初始化 */

    public AdjacentMultipleTable(String[] show)
    {
        edgesNum=0;
        nodesNum=show.length;
        graphNodes = new graphNode[nodesNum];
        for(int i=0;i<nodesNum;i++)
        {
            graphNodes[i]=new graphNode(i,show[i],null);
        }
    }

    /* 添加边 */
    public void addEdge(int iIndex, int jIndex,int weight)
    {
        edgeNode newEdgeNode = new edgeNode(iIndex,null,jIndex,null,weight);
        //处理与i的关系(头插法)
        newEdgeNode.iNext=graphNodes[iIndex].firstEdge;
        graphNodes[iIndex].firstEdge=newEdgeNode;
        //处理与j的关系(头插法)
        newEdgeNode.jNext=graphNodes[jIndex].firstEdge;
        graphNodes[jIndex].firstEdge=newEdgeNode;
        edgesNum++;
    }
    /* 清空访问状态 */
    public void init()
    {
        for(int i=0;i<nodesNum;i++)
        {
            edgeNode temp = graphNodes[i].firstEdge;
            while(temp!=null)
            {
                temp.isVisited=false;
                if(temp.jIndex==i)
                    temp=temp.jNext;
                else if(temp.iIndex==i)
                    temp=temp.iNext;
            }
        }
    }

    /* 展示所有边 */
    public void show()
    {
        for(int i=0;i<nodesNum;i++)
        {
            edgeNode temp = graphNodes[i].firstEdge;
            while(temp!=null)
            {
                if(!temp.isVisited)
                {
                    System.out.println(graphNodes[temp.iIndex].show+"----"+graphNodes[temp.jIndex].show);
                    temp.isVisited=true;
                }
                if(temp.jIndex==i)
                    temp=temp.jNext;
                else if(temp.iIndex==i)
                    temp=temp.iNext;
            }
        }
    }

    /* 删除某条边 */
    public void deleteEdge(int aIndex,int bIndex)
    {
        //处理A节点
        edgeNode preA =null;
        edgeNode curA =graphNodes[aIndex].firstEdge;
        if(curA==null)return;
        while(curA!=null)
        {
            if(curA.iIndex==aIndex&&curA.jIndex==bIndex||curA.iIndex==bIndex&&curA.jIndex==aIndex)break;
            preA=curA;
            if(curA.iIndex==aIndex)curA=curA.iNext;
            else if(curA.jIndex==aIndex)curA=curA.jNext;
        }
        if(curA==null)return;
        //pre分类讨论
        //1.删的是第一个节点
        if(preA==null)
        {
            if(curA.iIndex==aIndex)graphNodes[aIndex].firstEdge=curA.iNext;
            else graphNodes[aIndex].firstEdge=curA.jNext;
        }
        //删的是普通节点
        else
        {
            if(preA.iNext==curA)
            {
                if(curA.iIndex==aIndex)
                {
                    preA.iNext=curA.iNext;
                }
                else
                {
                    preA.iNext=curA.jNext;
                }
            }
            if(preA.jNext==curA)
            {
                if(curA.iIndex==aIndex)
                {
                    preA.jNext=curA.iNext;
                }
                else
                {
                    preA.jNext=curA.jNext;
                }
            }
        }

        //处理B节点
        edgeNode preB =null;
        edgeNode curB =graphNodes[bIndex].firstEdge;
        if(curB==null)return;
        while(curB!=null)
        {
            if(curB.iIndex==bIndex&&curB.jIndex==aIndex||curB.iIndex==aIndex&&curB.jIndex==bIndex)break;
            preB=curB;
            if(curB.iIndex==bIndex)curB=curB.iNext;
            else if(curB.jIndex==bIndex)curB=curB.jNext;
        }
        if(curB==null)return;
        //pre分类讨论
        //1.删的是第一个节点
        if(preB==null)
        {
            if(curB.iIndex==bIndex)graphNodes[bIndex].firstEdge=curB.iNext;
            else graphNodes[bIndex].firstEdge=curB.jNext;
        }
        //删的是普通节点
        else
        {
            if(preB.iNext==curB)
            {
                if(curB.iIndex==bIndex)
                {
                    preB.iNext=curB.iNext;
                }
                else
                {
                    preB.iNext=curB.jNext;
                }
            }
            if(preB.jNext==curB)
            {
                if(curB.iIndex==bIndex)
                {
                    preB.jNext=curB.iNext;
                }
                else
                {
                    preB.jNext=curB.jNext;
                }
            }
        }

        edgesNum--;
    }
    public static void main(String[] args)
    {
        String[] shows={"V1", "V2", "V3", "V4", "V5"};
        AdjacentMultipleTable a = new AdjacentMultipleTable(shows);
        a.addEdge(0, 1, 1);
        a.addEdge(0, 3, 1);
        a.addEdge(1, 2, 1);
        a.addEdge(1, 4, 1);
        a.addEdge(2, 3, 1);
        a.addEdge(2, 4, 1);
        a.init();
        a.deleteEdge(0, 1);
        a.deleteEdge(1, 4);
        a.show();
    }







}
