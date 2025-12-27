package bubbleSort;

import SortHelper.SortHelper;
import SortHelper.SortMethod;

/* 冒泡改进3 */
/* 使用lastSwapIndex存储最后一次交换的位置，其后的元素均有序 注意下标情况 */
public class bubbleSortV3 implements SortMethod
{
    @Override
    public void MySort(int[] arr)
    {
        int n = arr.length;
        do
        {
            int lastSwapIndex = 0;
            for(int i = 0; i < n-1; i++)
            {
                if(arr[i]>arr[i+1])
                {
                    SortHelper.swap(arr, i, i+1);
                    lastSwapIndex = i+1;
                }
            }
            n=lastSwapIndex;
        }while(n!=0);
    }
}
