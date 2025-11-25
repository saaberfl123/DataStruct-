package BinaryTree;
/*
二叉平衡树
 */
public class AVLTree {
    /* 节点定义 */
    public static class node {
        int data;
        node left, right;
        int height;

        public node(int data) {
            this.data = data;
            left = null;
            right = null;
            height = 1;
        }
    }
    public node root = null;

    /* 计算高度函数 */
    public static int h(node node)
    {
        if(node == null)
            return 0;
        return node.height;
    }


    /* 左旋操作
     *     px
     *     |
     *     x
     *   /  \
     * lx    y
     *      / \
     *     ly ry
     * */
    /* 左旋 */
    private node leftRound(node x) {
        node y = x.right;
        /* 冲突的左孩子给右孩子 */
        x.right = y.left;
        y.left=x;
        /* 更新高度 先更新x再更新y 因为x的高度有变 */
        x.height=Math.max(h(x.left),h(x.right))+1;
        y.height=Math.max(h(y.left),h(y.right))+1;
        return y;
    }

    /* 右旋操作
     *       py
     *       |
     *       y
     *     /  \
     *    x   ry
     *   / \
     * lx  rx
     * */
    /* 右旋 */
    private node rightRound(node y) {
        node x = y.left;
        y.left = x.right;
        /* 冲突的右孩子给左孩子 */
        x.right=y;
        /* 先更新y再更新x y节点有变化*/
        y.height=Math.max(h(y.left),h(y.right))+1;
        x.height=Math.max(h(x.left),h(x.right))+1;
        return x;
    }
    /* 删除 对内接口 */
    private node deleteNode(node NowNode,int val)
    {
        if(NowNode==null)
            return null;
        if(NowNode.data>val)
        {
            NowNode.left=deleteNode(NowNode.left,val);
        }
        else if(NowNode.data<val)
        {
            NowNode.right=deleteNode(NowNode.right,val);
        }
        else //找到了val
        {
            //度为0或1
            if(NowNode.left==null||NowNode.right==null)
            {
                if(NowNode.left==null)
                    return NowNode.right;
                return NowNode.left;
            }
            //度为2
            else
            {
                node temp = NowNode.right;
                //找后继节点 右子树的极小值
                while(temp.left!=null)
                {
                    temp=temp.left;
                }
                NowNode.data=temp.data;
                //再次删除
                deleteNode(NowNode.right,temp.data);
            }
        }
        //更新高度 如果发现失衡
        NowNode.height=Math.max(h(NowNode.left),h(NowNode.right))+1;
        int balance1=h(NowNode.left)-h(NowNode.right);
        /* 第一个R */
        if(balance1<=-2){
            int balance2=h(NowNode.right.left)-h(NowNode.right.right);
            /* 第二个R */
            if(balance2<=-1){
                return leftRound(NowNode);
            }
            /* 第二个L */
            else if(balance2>=1){
                NowNode.right=rightRound(NowNode.right);//先将右子树左转变成RR
                return leftRound(NowNode);
            }
        }
        /* 第一个L */
        if(balance1>=2){
            int balance2=h(NowNode.left.left)-h(NowNode.left.right);
            /* 第二个L */
            if(balance2>=1){
                return rightRound(NowNode);
            }
            /* 第二个R */
            else if(balance2<=-1){
                NowNode.left=leftRound(NowNode.left);//先将左子树右转变成LL
                return rightRound(NowNode);
            }
        }
        //正常情况就直接返回当前节点
        return NowNode;
    }
    /* 删除 对外接口 */
    public void deleteNode(int val)
    {
        this.root = deleteNode(root,val);
    }
    public void inorder(node node)
    {
        if(node==null)
            return;
        inorder(node.left);
        System.out.print(node.data+" ");
        inorder(node.right);
    }
    /* 插入 对内接口 */
    public node insert(node NowNode,int data) {
        if(NowNode==null) {
            return new node(data);
        }
        if(NowNode.data>data) {
            NowNode.left = insert(NowNode.left,data);
        }
        if(NowNode.data<data) {
            NowNode.right = insert(NowNode.right,data);
        }
        /* 归的过程中更新每个节点的高度 */
        NowNode.height=Math.max(h(NowNode.left),h(NowNode.right))+1;
        int balance1=h(NowNode.left)-h(NowNode.right);
        /* 第一个R */
        if(balance1<=-2){
            int balance2=h(NowNode.right.left)-h(NowNode.right.right);
            /* 第二个R */
            if(balance2<=-1){
               return leftRound(NowNode);
            }
            /* 第二个L */
            else if(balance2>=1){
                NowNode.right=rightRound(NowNode.right);//先将右子树左转变成RR
                return leftRound(NowNode);
            }
        }
        /* 第一个L */
        if(balance1>=2){
            int balance2=h(NowNode.left.left)-h(NowNode.left.right);
            /* 第二个L */
            if(balance2>=1){
                return rightRound(NowNode);
            }
            /* 第二个R */
            else if(balance2<=-1){
                NowNode.left=leftRound(NowNode.left);//先将左子树右转变成LL
                return rightRound(NowNode);
            }
        }
        return NowNode;
    }

    /* 插入 对外接口 */
    public void insert(int data) {
        this.root = insert(root,data);
    }

    public static void main(String[] args)
    {
        AVLTree tree = new AVLTree();
        tree.insert(30);
        tree.insert(20);
        tree.insert(42);
        tree.insert(40);
        tree.insert(45);
        tree.insert(41);
        tree.deleteNode(20);
        tree.deleteNode(30);
        tree.inorder(tree.root);
    }



















}
