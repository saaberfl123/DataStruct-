package mergeSort;

import SortHelper.SortMethod;

//归并排序
public class mergeSort implements SortMethod
{
    public void merge(int []arr,int left,int right)
    {
        int mid=(left+right)/2;
        int[] temp=new int[right-left+2];//合并后总区间长度
        int i=left;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=right)
        {
            if(arr[i]<=arr[j])
            {
                temp[k++]=arr[i++];
            }
            else
            {
                temp[k++]=arr[j++];
            }
        }
        while(i<=mid)
        {
            temp[k++]=arr[i++];
        }
        while(j<=right)
        {
            temp[k++]=arr[j++];
        }
        for(i=0;i<k;i++)
        {
            arr[left+i]=temp[i];
        }
    }
    //[left......right]闭区间排序
    public void mSort(int[] arr,int left,int right)
    {
        if(left>=right)return;
        int mid=(left+right)/2;
        mSort(arr,left,mid);
        mSort(arr,mid+1,right);
        merge(arr,left,right);
    }
    @Override
    public void MySort(int[] arr)
    {
        mSort(arr,0,arr.length-1);
    }
}
