package UnionFindSet;

public class QuickUnion
{
    //按数量合并
    private int[] data;
    private int[] parent;
    private int[] count;
    QuickUnion(int[]data)
    {
        if(data!=null)
        {
            this.data = data;
            count=new int[data.length];
            parent=new int[data.length];
            for(int i=0; i<data.length; i++)
            {
                parent[i] = i;
                count[i] = 1;
            }
        }
    }

    /* 查找元素 */
    public int Find(int element)
    {
        for(int i=0; i<data.length; i++)
        {
            if(data[i]==element)
                return i;
        }
        return -1;
    }

    /* 查找根节点 + 路径压缩 */
    public int FindRoot(int element)
    {
        int[] stack =new int[data.length];
        int point=-1;
        int index=Find(element);
        if(index!=-1)
        {
            while(parent[index]!=index)
            {
                point++;
                stack[point]=index;
                index=parent[index];
            }
            for(int i=point;i>=0;i--)
            {
                parent[stack[i]]=index;
            }

            return index;
        }
        return -1;
    }

    /* 合并元素 */
    public void Union(int a, int b)
    {
        int indexA=FindRoot(a);
        int indexB=FindRoot(b);
        if(indexA==indexB)
            return;
        /* 按大小合并 */
        if(count[indexA]>count[indexB])
        {
            parent[indexB]=indexA;
            count[indexA]+=count[indexB];
        }
        else
        {
            parent[indexA]=indexB;
            count[indexB]+=count[indexA];
        }
    }

    /* 判断元素是否相同 */
    public boolean isSame(int a, int b)
    {
        return FindRoot(a)==FindRoot(b);
    }

    public static void main(String[] args)
    {
        int[] data = {0,1,2,3,4,5,6,7,8,9};
        QuickUnion quickUnion = new QuickUnion(data);
        quickUnion.Union(3,4);
        quickUnion.Union(8,0);
        quickUnion.Union(2,3);
        quickUnion.Union(5,6);
        System.out.println(quickUnion.isSame(0,2));
        System.out.println(quickUnion.isSame(2,4));
        quickUnion.Union(5,1);
        quickUnion.Union(7,3);
        quickUnion.Union(1,6);
        quickUnion.Union(4,8);
        System.out.println(quickUnion.isSame(0,2));
        System.out.println(quickUnion.isSame(2,4));
    }



}
