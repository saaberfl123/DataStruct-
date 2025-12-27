package SortHelper;

import java.util.Random;

public class SortHelper
{


    public  static void swap(int[] arr,int i,int j)
    {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /* 产生low到high的随机数组 */
    public int[] generateRandomNumber(int low,int high,int count)
    {
        Random rand = new Random();
        int[] arr = new int[count];
        for(int i=0;i<count;i++)
        {
            arr[i] = rand.nextInt(low,high+1);
        }
        return arr;
    }

    /* 产生近似于线性的数组 */
    public int[] generateLinearNumber(int n,int swapTimes)
    {
        int[] arr = new int[n];
        for(int i=1;i<=n;i++)
        {
            arr[i-1] = i;
        }
        Random rand = new Random();
        for(int i=0;i<swapTimes;i++)
        {
            int index1=rand.nextInt(n);
            int index2=rand.nextInt(n);
            swap(arr,index1,index2);
        }
        return arr;
    }

    /* 测试准确性 */
    private boolean check(int a,int b)
    {
        return a<=b;
    }



    /* 测试sort函数所花费的时间 */
    public void testSort(SortMethod sortMethod,int[] arr)
    {
        long startTime = System.currentTimeMillis();
        sortMethod.MySort(arr);
        long endTime = System.currentTimeMillis();
        long runTime = endTime - startTime;
        float mills= (float) runTime /1000;
        for(int i=1;i<arr.length;i++)
        {
            if(!check(arr[i-1],arr[i]))
            {
                System.out.println("Sort Filed");
                return;
            }
        }
        System.out.printf("sort success CostTime: %.10f s\n",mills);
    }
}
