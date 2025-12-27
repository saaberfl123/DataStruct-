package QuickSort;
import SortHelper.*;
public class mainTest2
{

    public static void main(String[] args)
    {
        SortHelper helper = new SortHelper();
        int[] arr= helper.generateRandomNumber(0,1000,10000);
        SortMethod quickSortV2= new QuickSortV2();
        helper.testSort(quickSortV2,arr);
        for (int i = 0; i < arr.length; i++) System.out.print(arr[i] + " ");
    }

}
