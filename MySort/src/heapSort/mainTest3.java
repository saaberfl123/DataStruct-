package heapSort;
import SortHelper.*;
public class mainTest3
{
    public static void main(String[] args)
    {
        SortHelper helper = new SortHelper();
        int[] arr=helper.generateRandomNumber(0,10,100000000);
        SortMethod heapSort = new heapSort();
        helper.testSort(heapSort,arr);
    }

}
