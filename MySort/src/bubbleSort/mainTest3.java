package bubbleSort;

import SortHelper.*;

public class mainTest3
{
    public static void main(String[] args)
    {
        SortHelper helper = new SortHelper();
        int[] arr = helper.generateRandomNumber(0,100,10000);
        SortMethod bubbleSortV3=new bubbleSortV3();
        helper.testSort(bubbleSortV3,arr);
    }

}
