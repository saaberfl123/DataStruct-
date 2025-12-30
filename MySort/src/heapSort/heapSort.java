package heapSort;

import SortHelper.SortMethod;

public class heapSort implements SortMethod
{
    @Override
    public void MySort(int[] arr)
    {
        miniHeap miniHeap = new miniHeap(arr.length*2);
        for(int i=0; i<arr.length; i++)
            miniHeap.insertMiniHeap(arr[i]);
        for (int i=0;i<arr.length;i++)
            arr[i] = miniHeap.extractMiniHeap();
    }
}
