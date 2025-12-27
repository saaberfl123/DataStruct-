package insertSort;
import SortHelper.SortHelper;
import SortHelper.SortMethod;
/* 插入排序版本2(交换) */
public class insertSortV2 implements SortMethod
{
    @Override
    public void MySort(int[] arr)
    {
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]<arr[i-1])
            {
                for(int j=i-1;j>=0;j--)
                {
                    if(arr[j]>arr[j+1])
                        SortHelper.swap(arr,j,j+1);
                    else
                        break;
                }
            }
        }
    }
}