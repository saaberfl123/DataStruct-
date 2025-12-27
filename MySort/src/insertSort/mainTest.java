package insertSort;
import SortHelper.*;
public class mainTest
{
    public static void main(String[] args)
    {
        SortHelper sortHelper = new SortHelper();
        SortMethod sortMethod1 = new insertSortV1();
        SortMethod sortMethod2 = new insertSortV2();
        SortMethod sortMethod3 = new ShellSort();
        int[] arr=sortHelper.generateRandomNumber(0,100,10000000);
        //sortHelper.testSort(sortMethod1,arr);
        //sortHelper.testSort(sortMethod2,arr);
        sortHelper.testSort(sortMethod3,arr);

    }
}
