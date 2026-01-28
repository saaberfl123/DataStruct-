/** 动态规划 **/
public class Dp01
{
    //01背包问题 有n个有价值的物品 放入容量为c的背包 物品不可分割 求最大价值
    //贪心会出问题 因为可能后面有更好的选项
    public int[] weight ={1,2,3,4};
    public int[] value ={30,120,12,100};
    public int[][] result;
    public int[][] data;
    Dp01(int n)
    {
        result = new int[value.length][n+1];
        data = new int[value.length][n+1];
        for(int i=0;i<value.length;i++)
        {
            for (int j=1;j<=n;j++)
            {
                result[i][j]=-1;
                data[i][j]=0;
            }
        }



    }
    /** 1. 暴力递归 **/
    //本质 dp1(i,c)=max(dp1(i-1,c),dp(i-1,c-w[i])+w[i])
    public int dp1(int index,int capacity)
    {
        //没有这个数据的索引 或者容量不够了 直接不放
        if(index<0||capacity<=0) {
            return 0;
        }

        return Math.max(dp1(index-1,capacity),value[index]+dp1(index-1,capacity-weight[index]));

    }

    /** 2.记忆化搜索 **/
    public int dp2(int index, int capacity)
    {
        if(index<0||capacity<=0) {
            return 0;
        }
        if(result[index][capacity]!=-1) {
            return result[index][capacity];
        }
        int res=dp2(index-1,capacity);
        res= Math.max(res,dp2(index-1,capacity-weight[index])+value[index]);
        result[index][capacity]=res;
        return res;
    }
    public int getValue(int index,int capacity)
    {
        if(index<0||capacity<=0) {
            return 0;
        }
        else return data[index][capacity];
    }



    /** Dp Table **/
    public void DpTable(int n)
    {
        for(int i=0;i<value.length;i++)
        {
            for(int j=1;j<=n;j++)
            {
                int res1=0;
                int res2=0;
                //能放的进背包
                if(weight[i]<=j)
                {
                    //寻找放了这个之后剩下的情况下的最大值(减去重量)
                    res1=getValue(i-1,j-weight[i])+value[i];
                }
                //不加当前的 的最优解(不减去重量)
                res2=getValue(i-1,j);
                data[i][j]=Math.max(res1,res2);
            }
        }
    }









    public static void main(String[] args) {
        Dp01 dp01 = new Dp01(5);
        dp01.DpTable(5);
        System.out.println(dp01.data[3][5]);

    }







}
