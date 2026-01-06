package binarySearch;


//二分开区间查找法 (染色法)
public class binarySearchV1
{
    public int search(int val,int[] arr)
    {
        int left=-1;
        int right=arr.length;
        while(right!=left+1)
        {
            int mid=(left+right)/2;
            if(arr[mid]==val)return arr[mid];
            else if(arr[mid]<val)left=mid;
            else right=mid;
        }
        return left;
    }
}

