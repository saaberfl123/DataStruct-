package insertSort;

import SortHelper.SortHelper;
import SortHelper.SortMethod;

/* 希尔排序 */
/*
把数组分为若干个小组 每个小组先进行插入排序
不断缩小小组之间的间隔 重复上述过程 直到间隔为1时结束
这种方法可以很好的缩小交换/移动的次数,因为每次小组的元素个数都不多
极小值总能以很少的步数移到前方
*/
public class ShellSort implements SortMethod
{
    @Override
    public void MySort(int[] arr)
    {
        for(int gap = arr.length/2; gap > 0; gap /= 2)
        {
            for(int i = gap; i < arr.length; i++)
            {
                //需要插入排序
                if (arr[i] < arr[i-gap])
                {
                    for(int j=i; j>=gap;j-=gap)
                    {
                        if(arr[j] < arr[j-gap])
                            SortHelper.swap(arr, j, j-gap);
                        else
                            break;
                    }
                }
            }
        }
    }
}
