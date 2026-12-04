package tree.bst;

import queue.队列;

public class BinaryTree<Key extends Comparable<Key>,Value> {
    private Node root;
    private int N;
    private class Node{
        //存储键
        public Key key;
        //存储值
        private Value value;
        //记录左子节点
        public Node left;
        //记录右子节点
        public Node right;

        public Node(Key key, Node left, Node right, Value value) {
            this.key = key;
            this.left = left;
            this.right = right;
            this.value = value;
        }
    }
    //获取树中元素的个数
    public int size(){
        return N;
    }
    //向树中添加元素key-value
    public void put(Key key,Value value){
        root=put(root,key,value);
    }
    //向指定的树中添加key-value，并返回添加元素后新的树
    private Node put(Node x,Key key,Value value){
        //如果指定的树为空
        if(x==null){
            N++;
            return new Node(key,null,null,value);
        }
        int camp=key.compareTo(x.key);
        //如果指定的树不为空

            if(camp>0){
                x.right=put(x.right,key,value);
            }else if(camp<0){
                x.left=put(x.left,key,value);
            }else{
                x.value=value;
            }
            return x;
        }
    //查找树中指定key的value
    public Value get(Key key){
        return get(root,key);
    }
    private Value get(Node x,Key key){
        if(x==null){
            return null;
        }
        int camp=key.compareTo(x.key);
        //如果指定的树不为空

        if(camp>0){
           return get(x.right,key);
        }else if(camp<0){
          return get(x.left,key);
        }else{
           return x.value;
        }
    }
    //删除树中指定key对应的节点
    public void delet (Key key){
        root=delet(root,key);
    }
    private Node delet(Node x,Key key){
        if(x==null){
            return null;
        }
        int camp=key.compareTo(x.key);
        if(camp>0){
            x.right=delet(x.right,key);
        }else if(camp<0){
            x.left=delet(x.left,key);
        }else{
            N--;
            if(x.left==null){
                return x.right;
            }
            if(x.right==null){
                return x.left;
            }
            Node t=x;
            x=min(t.right);
            x.right=deletmin(t.right);
            x.left=t.left;
        }
        return x;
    }
    //查找树中最小的键
    public Key min(){
        if(root==null){
            return null;
        }
        Node x=min(root);
        return x.key;
    }
    //查找指定树中最小的节点
    private Node min(Node x){
        if(x.left==null){
            return x;
        }
        return min(x.left);
    }
    //查找树中最大的键
    public Key max(){
        if(root==null){
            return null;
        }
        Node x =max(root);
        return x.key;
    }
    //找到指定树中最大的节点，并返回该节点
    private Node max(Node x){
         if(x.right==null){
             return x;
         }
         return max(x.right);
    }
    //删除指定树中最小的节点，并返回删除后新的子树根
    private Node deletmin(Node x){
        if(x.left==null){
            return x.right;
        }
        x.left=deletmin(x.left);
        return x;
    }
    //前序遍历
    public 队列<Key> preErgodic(){
        队列<Key> keys=new 队列<>();
        preErgodic(root,keys);
        return keys;
    }
    private void preErgodic(Node x ,队列<Key> keys){
        if(x==null){
            return;
        }
        keys.insert(x.key);
        preErgodic(x.left,keys);
        preErgodic(x.right,keys);
    }
    //中序遍历
    public 队列<Key> midErgodic(){
        队列<Key> keys=new 队列<>();
        midErgodic(root,keys);
        return keys;
    }
    private void midErgodic(Node x ,队列<Key> keys){
        if(x==null){
            return;
        }
        midErgodic(x.left,keys);
        keys.insert(x.key);
        midErgodic(x.right,keys);
    }
    //后序遍历
    public 队列<Key> afterErgodic(){
        队列<Key> keys=new 队列<>();
        afterErgodic(root,keys);
        return keys;
    }
    private void afterErgodic(Node x ,队列<Key> keys){
        if(x==null){
            return;
        }
        afterErgodic(x.left,keys);
        afterErgodic(x.right,keys);
        keys.insert(x.key);
    }
    //层序遍历
    public 队列<Key> levelErgodic(){
        队列<Key> keys=new 队列<>();
        if(root==null){
            return keys;
        }
        队列<Node> nodes=new 队列<>();
        nodes.insert(root);
        while (!nodes.isEmpty()){
        Node x=nodes.desert();
        keys.insert(x.key);
        if(x.left!=null){
            nodes.insert(x.left);
        }
        if(x.right!=null){
            nodes.insert(x.right);
        }
        }
        return keys;
    }
    //求树的最大深度问题
    public int maxDepth(){
        int n=maxDepth(root);
        return n;
    }
    private int maxDepth(Node x){
    //中止条件：当X为null时返回
        if(x==null){
            return 0;
        }
        int leftDepth=maxDepth(x.left)+1;
        int rightDepth=maxDepth(x.right)+1;
        return Math.max(leftDepth,rightDepth);
    }
    //求指定key的深度问题
    public int depth(Key key){
        return depth(root,key);
    }
    private int depth(Node x,Key key){
        if(x==null){
            return 0;
        }
        int camp= key.compareTo(x.key);
        if(camp==0){
            return 1;
        }else if(camp>0){
            int d=depth(x.right,key);
            if(d==0){
                return 0;
            }
            return d+1;
        }else{
            int d=depth(x.left,key);
            if(d==0){
                return 0;
            }
            return d+1;
        }
    }
}

