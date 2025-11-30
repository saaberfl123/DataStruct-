package UnionFindSet;
/*
并查集的快速查找
 */
public class QuickFind
{
    int[] data;
    //组ID
    int[] groupID;
    int count;
    int capacity;
    /* 初始化 */
    QuickFind(int[]data)
    {
        count = 0;
        this.capacity = data.length*2;
        this.data = data;
        groupID = new int[capacity];

        for(int i = 0; i < data.length; i++)
        {
            //初始化组ID
            groupID[i] = i;
        }
    }

    /* 查找 */
    public int Find(int a)
    {
        for(int i = 0; i < data.length; i++)
        {
            if(data[i] == a)
                return i;
        }
        return -1;
    }

    /* 判断是否属于一个集团 */
    public boolean isSame(int a, int b)
    {
        return groupID[Find(a)] == groupID[groupID[Find(b)]];
    }

    /* 合并两个集团 这里演示A合并到B */
    public void Union(int a, int b)
    {
        //A的ID
        int indexA = Find(a);
        int indexB = Find(b);
        if(indexA!=-1 && indexB!=-1)
        {
            int groupA=groupID[indexA];
            int groupB=groupID[indexB];
            for(int i=0;i<data.length;i++)
            {
                if(groupID[i]==groupA)
                    groupID[i]=groupB;
            }
        }
    }

    public static void main(String[] args)
    {
        int[] data = {0,1,2,3,4,5,6,7,8,9};
        QuickFind quickFind = new QuickFind(data);
        quickFind.Union(3,4);
        quickFind.Union(8,0);
        quickFind.Union(2,3);
        quickFind.Union(5,6);
        System.out.println(quickFind.isSame(0,2));
        System.out.println(quickFind.isSame(2,4));
        quickFind.Union(5,1);
        quickFind.Union(7,3);
        quickFind.Union(1,6);
        quickFind.Union(4,8);
        System.out.println(quickFind.isSame(0,2));
        System.out.println(quickFind.isSame(2,4));

    }











}
