package symbol;

public class 符号表<Key,Value>{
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
    public 符号表(){
        this.head= new Node(null,null,null);
        this.N=0;
    }
    public void put(Key key,Value value){
        Node n=head;
        while(n.next!=null){
            n=n.next;
            if(n.key.equals(key)){
                n.value=value;
                return;
            }
        }
        //当n节点存储的键不为key时，创建新节点，保存要插入的键的值，把新节点插入到链表的头部
        Node newNode=new Node(key,value,head.next);
        head.next=newNode;
        N++;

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
