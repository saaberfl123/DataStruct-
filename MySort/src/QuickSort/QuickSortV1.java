package QuickSort;
import SortHelper.*;
import java.util.Random;

/* 快排双边查找法(分治) */
public class QuickSortV1 implements SortMethod
{
    public static void innerQuickSort(int[] arr,int startIndex, int endIndex)
    {
        if(startIndex >= endIndex) return;
        
        int pivot = startIndex;
        int left = startIndex;
        int right = endIndex;

        while(left < right)
        {
            while(left <= right && arr[left] <= arr[pivot]) left++;
            while(left <= right && arr[right] > arr[pivot]) right--;
            if(left < right)
                SortHelper.swap(arr, left, right);
        }
        SortHelper.swap(arr, right, pivot);
        
        innerQuickSort(arr, startIndex, right-1);
        innerQuickSort(arr, right+1, endIndex);
    }
    
    @Override
    public void MySort(int[] arr)
    {
        innerQuickSort(arr, 0, arr.length-1);
    }
}
