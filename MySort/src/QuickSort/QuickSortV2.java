package QuickSort;

import SortHelper.SortHelper;
import SortHelper.SortMethod;

/* 单边查找法 */
public class QuickSortV2 implements SortMethod
{
    public static void innerSortV2(int[] arr, int startIndex, int end)
    {
        if(startIndex >= end)return;
        int temp= arr[startIndex];
        int pivot = startIndex;
        int mark = startIndex;
        for(int i = startIndex+1; i < end; i++)
        {
            if(arr[i]<temp)
            {
                mark++;
                SortHelper.swap(arr, mark, i);
            }
        }
        SortHelper.swap(arr, mark, pivot);
        innerSortV2(arr, startIndex, mark);
        innerSortV2(arr, mark+1, end);
    }
    @Override
    public void MySort(int[] arr)
    {
        innerSortV2(arr, 0, arr.length);
    }
}
