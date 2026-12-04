package tree.bst;

public class 折纸问题 {
    private static class Node {
    String direction;   // "下" 或 "上"
    Node left;
    Node right;

    Node(String direction) {
        this.direction = direction;
    }
}
// node：当前节点；n：从 node 的"孩子"算起，还要再长几层
private void build(Node node, int n) {
    if (n == 0) {
        return;                    // ① 层数用完，不再长了
    }
    node.left  = new Node("下"); // ② 左孩子存什么方向？
    node.right = new Node("上"); // ③ 右孩子存什么方向？
    build(node.left,n-1);         // ④ 叫"自己"去把左孩子的子树长出来
    build(node.right,n-1);         // ⑤ 叫"自己"去把右孩子的子树长出来
}
public Node build(int n) {
    if (n == 0) {
        return null;               // 0 次对折 = 没有折痕 = 空树
    }
    Node root = new Node("下");    // 根：第一次对折的唯一折痕
    build(root, n - 1);            // 根已经占了第 1 层，还要往下长 n-1 层
    return root;
}
public void printFolds(Node x) {
    if (x == null) {
        return;
    }
    printFolds(x.left);
    System.out.print(x.direction+" ");
    printFolds(x.right);
}
public static void main(String[] args) {
        折纸问题 a=new 折纸问题();
      Node tree=a.build(4);
      a.printFolds(tree);
}
}
