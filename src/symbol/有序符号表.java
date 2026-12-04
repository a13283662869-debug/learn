package symbol;

public class 有序符号表<Key extends Comparable<Key>,Value>{
    private Node head;
    private int N;
    private class Node{
        public Key key;
        public Value value;
        public Node next;

        public Node(Key key, Value value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
    public 有序符号表(){
        this.head= new Node(null,null,null);
        this.N=0;
    }
    public void put(Key key,Value value){
        Node pre=head;
        Node curr=head.next;
        while(curr!=null&&key.compareTo(curr.key)>0){
            pre=curr;
            curr=curr.next;
        }
        //如果当前节点curr的键和要插入的key一样，则替换
        if(curr!=null&&key.compareTo(curr.key)==0){
            curr.value=value;
            return;
        }else{
            Node newNode=new Node(key,value,null);
            pre.next=newNode;
            newNode.next=curr;
            N++;
        }
        //如果当前节点curr的键要要插入的key不一样，则把新节点插入到curr之前
    }
    public void delete(Key key){
        Node pre=head;
        Node cur=head;
        while(cur.next!=null){
            pre=cur;
            cur=cur.next;
            if(cur.key.equals(key)){
             pre.next=cur.next;
                N--;
             return;
                        }
        }
            }
    public Value get(Key key){
        Node n=head;
        while(n.next!=null){
            n=n.next;
            if(n.key.equals(key)){
                return n.value;
            }
        }
        return null;
    }
    public int size(){
        return N;
    }
}
