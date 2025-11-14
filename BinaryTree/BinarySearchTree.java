package BinaryTree;
/*
二叉搜索树
大的放右边,小的放左边
 */
public class BinarySearchTree
{
    /* 节点定义 */
    class Node
    {
        int data;
        Node left, right;
        Node(int val)
        {
            data = val;
        }
    }
    Node root;
    int count;
    /* 初始化 */
    BinarySearchTree()
    {
        this.root =null;
        this.count = 0;
    }
    /* 插入 对内接口 */
    private Node insert(Node NowNode,int val)
    {
        //空节点，直接返回新节点的值
        if(NowNode == null)
        {
            return new Node(val);
        }
        //如果插入值大于当前节点的值,找右子树
        else if(val>NowNode.data )
        {
            NowNode.right=insert(NowNode.right, val);
        }
        //如果插入值小于当前节点的值,找左子树
        else if(val<NowNode.data )
        {
            NowNode.left=insert(NowNode.left, val);
        }
        return NowNode;
    }
    /* 插入 对外接口 */
    public void insertBSTree(int val)
    {
        this.root=insert(root,val);
    }
    /* 查找某个数是否存在 */
    public boolean contains(int val)
    {
        Node cur = root;
        while(cur != null)
        {
            /* 大的放右边 小的放左边 */
            if(cur.data == val)
                return true;
            else if(cur.data < val)
                cur = cur.right;
            else
                cur = cur.left;
        }
        return false;
    }
    /* 中序遍历就是顺序这一块 */
    public void inOrder(Node NowNode)
    {
        if(NowNode==null)
            return;
        inOrder(NowNode.left);
        System.out.print(NowNode.data+" ");
        inOrder(NowNode.right);
    }
    /* 查找树的深度 */
    public int height(Node NowNode)
    {
        if(NowNode==null)
            return 0;
        //分别比较左右子树的高度(从最后一个开始加) 并且返回最大的那个
        //左树高度
        int left = height(NowNode.left);
        //右树高度
        int right= height(NowNode.right);
        return (left>right)? (left+1):(right+1);
    }
    public static void main(String[] args)
    {
        BinarySearchTree bst = new BinarySearchTree();
        //55, 33, 45, 100, 22, 80, 8, 130, 120, 121
        bst.insertBSTree(55);
        bst.insertBSTree(33);
        bst.insertBSTree(45);
        bst.insertBSTree(100);
        bst.insertBSTree(22);
        bst.insertBSTree(80);
        bst.insertBSTree(8);
        bst.insertBSTree(130);
        bst.insertBSTree(120);
        bst.insertBSTree(121);
        bst.inOrder(bst.root);
        System.out.println();
        System.out.println(bst.height(bst.root));
    }












}
