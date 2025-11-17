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
    /* 递归删除 对内接口 */
    private Node delete(Node NowNode,int val)
    {
        if(NowNode != null)
        {
            if (val > NowNode.data)
            {
                NowNode.right=delete(NowNode.right, val);
            }
            else if (val < NowNode.data)
            {
                NowNode.left=delete(NowNode.left, val);
            }
            else
            {
                //处理度为0/1的节点
                //度为0 直接返回null 覆盖上一个节点
                //度为1 返回非空的的那侧子树的根节点覆盖上一个节点

                //如果左侧为空,返回右侧
                if(NowNode.left==null)
                {
                    return NowNode.right;
                }
                //右侧为空,那么就返回左侧
                else if(NowNode.right==null)
                {
                    return NowNode.left;
                }
                //处理度为2的节点 找后继节点 右子树中最小的节点(极左) 必定是度为0/1
                //后继节点覆盖需要删除的节点,并且删除后继节点 注意 度为二是删除的是后继节点而非是当前节点,把矛盾转化了
                else
                {
                    Node temp = NowNode.right;
                    while(temp.left!=null)
                    {
                        temp = temp.left;
                    }
                    NowNode.data=temp.data;
                    delete(temp,NowNode.data);
                }
            }
            //如果不是删除的节点,归时就要返回当前节点
            return NowNode;
        }
        return null;
    }
    /* 递归删除 对外接口 */
    public void deleteVal(int val)
    {
        this.root=delete(root,val);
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
        bst.deleteVal(121);
        bst.inOrder(bst.root);
        System.out.println();
        System.out.println(bst.height(bst.root));
    }
}
