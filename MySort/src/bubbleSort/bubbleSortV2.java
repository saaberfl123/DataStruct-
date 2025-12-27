package bubbleSort;

import SortHelper.SortHelper;
import SortHelper.SortMethod;

/* 冒泡升级版本2 */
/* 利用isSwap记录是否交换 若没交换说明有序就退出 */
public class bubbleSortV2 implements SortMethod
{
    @Override
    public void MySort(int[] arr)
    {

        for(int i = 0; i < arr.length-1; i++)
        {
            boolean isSwap = false;
            for(int j = 0; j < arr.length-1-i; j++)
            {
                if(arr[j]>arr[j+1])
                {
                    SortHelper.swap(arr, j, j+1);
                    isSwap = true;
                }
            }
            if(!isSwap)break;
        }
    }
}
