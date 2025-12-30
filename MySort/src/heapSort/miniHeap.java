package heapSort;

import SortHelper.SortHelper;

/* 小顶堆 -> 父节点永远小于他的孩子节点 */
/* 完全二叉树存储规则: 从上到下 从左到右 */
/* 顺序表中存储规则 从1开始存 对于任意下标为i的节点 都有[i/2(父节点) i(本节点) 2*i(左孩子) 2*i+1(右孩子) */
public class miniHeap
{
    public int[] arr;
    public int len;
    public int capacity;
    miniHeap(int capacity)
    {
        len = 0;
        this.capacity = capacity;
        arr = new int[capacity];
        for(int i = 0; i < capacity; i++)
            arr[i] = 0;
    }

    public void insertMiniHeap(int val)
    {
        if(len+1>=capacity)return;
        arr[++len]=val;
        //执行上浮操作
        int k=len;
        while(k/2>0 && arr[k]<arr[k/2])
        {
            SortHelper.swap(arr, k, k/2);
            k/=2;
        }
    }

    /* 从堆顶取出元素 */
    public int extractMiniHeap()
    {
        if(len<=0)return 0;
        int result=arr[1];
        SortHelper.swap(arr, 1, len);
        --len;
        //执行下沉操作
        int k=1;
        while(k<=len)
        {
            int index=2*k;
            //如果有右孩子并且右孩子的值比左孩子要小 将当前值沉下去较小的那边(较小的上浮上来)
            if(2*k+1<=len&&arr[index]>arr[index+1])
            {
                index++;
            }
            //其他情况 没有右孩子 有右孩子但是右孩子的值比左孩子要大
            if(index<=len&&arr[k]>=arr[index])
            {
                SortHelper.swap(arr, index, k);
            }
            k=index;
        }
        return result;
    }
}
