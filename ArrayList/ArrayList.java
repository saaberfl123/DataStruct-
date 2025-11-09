package ArrayList;
//顺序表1
public class ArrayList
{
    /*表头数据结构*/
    //最大容量
    //创建引用而非开辟空间 有new才开辟空间
    int []data;//数据空间
    int capacity;
    //当前长度 最后指向位置
    int len;
    //初始化一个表头里面的数据
    public void initArrayList(int num)
    {
        this.data=new int[num];
        this.capacity=num;
        this.len=0;
    }
    //扩容方法
    public void enlarge()
    {
        int[] newData=new int[capacity*2];
        this.capacity*=2;
          for(int i=0;i<len;i++)
        {
            newData[i]=data[i];
        }
        this.data=newData;
    }
    //1.尾插法
    public void push_back(int val)
    {
        if(this.capacity==len)
            enlarge();
        this.data[this.len]=val;
        len++;
    }
    //2.展示ArrayList
    public void showArrayList()
    {
        for(int i=0;i<len;i++)
        {
            System.out.print(this.data[i]+" ");
        }
    }
    //3.任意位置插入
    public void insert(int pos,int val)
    {
        if(len>=capacity||pos>=capacity)
            enlarge();
//        for(int i=len;i>pos;i--)
//        {
//            data[i]=data[i-1];
//        }
        //arraycopy
        System.arraycopy(data,0,data,0,pos);
        System.arraycopy(this.data,pos,this.data,pos+1,len-pos);
        data[pos]=val;
        len++;
    }
    //4.查找某个元素
    public int findArrayList(int val)
    {
        for(int i=0;i<len;i++)
        {
            if (data[i]==val)
                return i;
        }
        return -1;
    }
    //5.删除某个位置的元素
    public void deleteData(int pos)
    {
//        for(int i=pos;i<len-1;i++)
//            data[i]=data[i+1];
        System.arraycopy(data,pos+1,data,pos,len-pos-1);
        // 0 1 2 3
        // pos= 1 len =4 copy 2 len-pos=3
        len--;
    }
    public static void main(String[] args)
    {
        ArrayList arrayList=new ArrayList();
       arrayList.initArrayList(5);
//        arrayList.push_back(1);
//        arrayList.push_back(1);
//        arrayList.deleteData(1);
        arrayList.insert(0,1);
        arrayList.insert(0,2);
        arrayList.insert(0,2);
        arrayList.insert(0,2);
        arrayList.insert(0,2);
        arrayList.insert(0,2);
        arrayList.insert(0,2);
        arrayList.deleteData(0);
        arrayList.showArrayList();
    }
}

