package mergeSort;

import SortHelper.*;

public class mainTest4
{
    public static void main(String[] args)
    {
        SortHelper sortHelper = new SortHelper();
        int[] arr = sortHelper.generateRandomNumber(0,100000,100000);
        SortMethod mergeSort = new mergeSort();
        sortHelper.testSort(mergeSort,arr);

    }

}
