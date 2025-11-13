package BinaryTree;
/*
线索二叉树
 */
class ThreadedBTree
{
    TreeNode root;//根节点
    int count;
    //节点定义
    class TreeNode
    {
        char data;
        TreeNode left, right;
        int  l_tag;//左标识符,0表示指向子树,1表示指向前驱元素
        int  r_tag;//右标识符,0表示指向子树,1表示指向后继元素
        TreeNode()
        {
            this.l_tag = 0;
            this.r_tag = 0;
        }
        /* 插入逻辑 */
        public void insert(TreeNode left,TreeNode right, char data)
        {
            this.data = data;
            this.left = left;
            this.right = right;
            count++;
        }
    }
    /* 对节点的访问 */
    public void visitNode(TreeNode node)
    {
        System.out.print(node.data+" ");
    }
    /* 初始化一个测试用的树 */
    public void initTestTree()
    {
        TreeNode NA = new TreeNode();
        TreeNode NB = new TreeNode();
        TreeNode NC = new TreeNode();
        TreeNode ND = new TreeNode();
        TreeNode NE = new TreeNode();
        TreeNode NF = new TreeNode();
        TreeNode NG = new TreeNode();
        TreeNode NH = new TreeNode();
        TreeNode NK = new TreeNode();
        this.root = NA;
        NA.insert(NB,NE,'A');
        NB.insert(null,NC,'B');
        NC.insert(ND,null,'C');
        ND.insert(null,null,'D');
        NE.insert(null,NF,'E');
        NF.insert(NG,null,'F');
        NG.insert(NH,NK,'G');
        NH.insert(null,null,'H');
        NK.insert(null,null,'K');
    }
    /* 线索化 */
    TreeNode prev;//前一节点
    public void inOrdering(TreeNode node)
    {
            if(node == null)
                return;
            inOrdering(node.left);
            if(node.left==null)//有空位
            {
                node.left = prev;
                node.l_tag = 1;//变成线索
            }
            if(prev!=null&&prev.right==null)//有空位
            {
                prev.right = node;
                prev.r_tag=1;//变成线索
            }
            prev=node;
            inOrdering(node.right);
    }
    /* 中序线索化后继遍历 */
    public void inOrdered()
    {
        TreeNode node = root;
        //找出中序遍历的第一个元素,第一个线索化的节点就是第一个遍历的节点
        //因为如果线索化了,那么必然没有线索化之前的该节点的左孩子为空，那么必然就是第一个访问的节点
        while(node!=null&&node.l_tag!=1)
        {
            node=node.left;
        }
        //找后继
        while(node!=null)
        {
            visitNode(node);
            //如果右侧就是线索化
            if(node.r_tag==1)
            {
                node=node.right;
            }
            //如果右侧指向子树 找右侧子树中中序遍历的第一个节点,也就是左侧第一个线索化的节点,也就是当前节点访问后的下一个节点
            else
            {
                node=node.right;
                while(node!=null&&node.l_tag!=1)
                {
                    node=node.left;
                }
            }
        }
    }
    /* 中序线索化前驱遍历 */
    public void inOrdered2()
    {
        TreeNode node = root;
        //找出中序遍历的最后一个元素,一直往右找,直到找到没有右孩子为止
        //中序遍历总是优先访问左子树，然后访问当前节点，最后访问右子树。因此，要找到最后一个被访问的节点，需要找到一个节点，
        //在访问它之后没有其他节点需要访问。如果一个节点有右孩子，那么访问该节点后还会访问其右子树，
        //因此最后一个节点必须没有右孩子。
        //而现在要尽可能拖延访问,也就是说一直往右下走(越右越后),除非遇到第一个没有右孩子的节点,那么就必须要访问了(这是在左子树已经被访问的前提下)
        while(node!=null&&node.right!=null)
        {
            node=node.right;
        }
        if(node!=null)
            node.r_tag=1;
        while(node!=null)
        {
            visitNode(node);
            if (node.l_tag == 1)//左侧是线索
            {
                node = node.left;
            }
            //左 根 右
            else//左侧不是线索,找左侧子树的中序遍历的最后一个节点 因为左边遍历完成之后才到当前节点,也就是当前节点访问前的上一个节点
            {
                node = node.left;
                while (node != null && node.r_tag != 1)
                {
                    node = node.right;
                }
            }
        }
    }

    public static void main(String[] args)
    {
        ThreadedBTree tree = new ThreadedBTree();
        tree.initTestTree();
        tree.inOrdering(tree.root);
        tree.inOrdered2();
    }



}