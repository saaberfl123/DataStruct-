package insertSort;
import SortHelper.SortMethod;

public class insertSortV1 implements SortMethod
{
    /* 插入排序版本1 */
    @Override
    public void MySort(int[] arr)
    {
        for(int i = 1; i < arr.length; i++)
        {
            int index=0;
            int temp = arr[i];
            if(arr[i]<arr[i-1])
            {
                for(int j = i-1; j >= 0; j--)
                {
                    if(arr[j]<temp)
                    {
                        index = j + 1;
                        break;
                    }
                    arr[j+1]=arr[j];
                }
                arr[index]=temp;
            }
        }
    }
}


