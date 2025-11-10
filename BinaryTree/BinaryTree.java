package BinaryTree;

import com.sun.source.tree.Tree;

/*
二叉树的定义以及遍历
*/
public class BinaryTree
{
    /* 节点的定义 */
    class TreeNode
    {
        char data;
        TreeNode left;
        TreeNode right;
        /* 插入任意节点 */
        public void insert(TreeNode left,TreeNode right,char data)
        {
            this.data = data;
            this.left = left;
            this.right = right;
            count++;
        }
    }
    TreeNode root;
    int count;
    BinaryTree()
    {
     root = new TreeNode();
     root.left = null;
     root.right = null;
     count = 0;
    }

    /* 初始化一个测试用的树 */
    public void initTestTree()
    {
        TreeNode NA = new TreeNode();;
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
    /* 对节点的访问 */
    public void visitNode(TreeNode node)
    {
        System.out.print(node.data+" ");
    }
    /* 广度优先搜索 */
    //核心思想 缓存思想 拿队列进行缓存
    public void BFS()
    {
        int MaxSize = 10;
        TreeNode[] nodes = new TreeNode[MaxSize];
        int rear=0;int front=0;
        //初始化任务
        nodes[rear]=root;
        rear=(rear+1)%MaxSize;
        while (rear != front)//空队列
        {
            visitNode(nodes[front]);
            if (nodes[front].left != null) {
                nodes[rear] = nodes[front].left;
                rear = (rear + 1) % MaxSize;
            }
            if (nodes[front].right != null) {
                nodes[rear] = nodes[front].right;
                rear = (rear + 1) % MaxSize;
            }
            front = (front + 1) % MaxSize;
        }
    }
    /* 深度优先搜索 */
    //前序遍历，具体操作看我的图
    public void DFSPre(TreeNode root)
    {
        if(root==null)
            return;
        visitNode(root);
        DFSPre(root.left);
        DFSPre(root.right);
    }

    public static void main(String[] args)
    {
        BinaryTree tree = new BinaryTree();
        tree.initTestTree();
        tree.BFS();
        System.out.println();
        tree.DFSPre(tree.root);
    }


}
