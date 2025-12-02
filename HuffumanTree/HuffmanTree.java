package HuffumanTree;
/**
哈夫曼树 用于解决编码问题
 */
public class HuffmanTree
{
    //节点
    public static class Node
    {
        int weight;//权值
        int parent;//父节点
        int LChild;//左孩子
        int RChild;//右孩子
        Node()
        {
            weight = 0;
            parent = 0;
            LChild = 0;
            RChild = 0;
        }

    }
    Node [] nodes;
    int n;
    String []codes;
    StringBuilder[] rawCodes;
    HuffmanTree(int n,int[] weight)
    {
        this.n = n;
        codes = new String[n+1];
        rawCodes = new StringBuilder[n+1];
        nodes = new Node[2*n];
        for(int i=0;i<2*n;i++)
        {
            this.nodes[i] = new Node();
        }
        for(int i=1;i<=n;i++)
        {
            rawCodes[i] = new StringBuilder();
            codes[i] = "";
            //初始化权值
            nodes[i].weight=weight[i-1];
        }
    }

    public void creatHuffmanTree()
    {
        for(int i=n+1;i<2*n;i++)
        {
            int s1=-1;//最小元素的下标
            int s2=-1;//次小元素的下标
            for(int k=1;k<i;k++)
            {
                if(nodes[k].parent==0)
                {
                    if(s1==-1)
                        s1=k;
                    else if(s2==-1)
                        s2=k;
                }
            }
            if(nodes[s1].weight>nodes[s2].weight)
            {
                int temp=s1;
                s1=s2;
                s2=temp;
            }

            /* 1.找出数组中没有父节点为0的最小的两个元素 */
            for(int j=1;j<i;j++)
            {
                if(nodes[j].parent==0&&j!=s1&&j!=s2)
                {
                    if(nodes[j].weight<nodes[s1].weight)
                    {
                        s2=s1;
                        s1=j;
                    }
                    else if(nodes[j].weight>nodes[s1].weight&&nodes[j].weight<nodes[s2].weight)
                    {
                        s2=j;
                    }
                }
            }
            /* 2.将这两个节点合并为新节点 */
            nodes[i].weight=nodes[s1].weight+nodes[s2].weight;
            nodes[i].LChild=s1; nodes[i].RChild=s2;
            nodes[s1].parent=i; nodes[s2].parent=i;
            /* 3.重复以上过程 直到填满整个2n-1的数组空间为止 */
        }
    }

    /* 反向遍历 直到走到根节点进行编码 */
    public void codingMethod()
    {
        for(int i=1;i<=n;i++)
        {
            int pos=i;
            int temp=nodes[i].parent;
            while(temp!=0)
            {
                if(pos==nodes[temp].LChild)
                    rawCodes[i].append("0");
                else if(pos==nodes[temp].RChild)
                    rawCodes[i].append("1");
                pos=temp;
                temp=nodes[temp].parent;
            }
            codes[i]=rawCodes[i].reverse().toString();
        }
    }

    public static void main(String[] args)
    {
        int[] w = {5, 29, 7, 8, 14, 23, 3, 11};
        int n = w.length;
        HuffmanTree huffmanTree = new HuffmanTree(n,w);
        huffmanTree.creatHuffmanTree();
        huffmanTree.codingMethod();
        for(int i=1;i<n;i++)
        {
            System.out.println(huffmanTree.codes[i]);
        }
    }

}
