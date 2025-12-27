package bubbleSort;

import SortHelper.SortHelper;
import SortHelper.SortMethod;

/* 冒泡版本1 */
public class bubbleSortV1 implements SortMethod
{
    @Override
    public void MySort(int[] arr)
    {
        for(int i = 0; i < arr.length-1; i++)
        {
            for(int j = 0; j < arr.length-1-i; j++)
            {
                if(arr[j]>arr[j+1])
                    SortHelper.swap(arr, j, j+1);
            }
        }
    }
}
