package queue;

import java.security.Key;
import java.util.Iterator;

public class 队列<T> implements Iterable<T> {
       private Node head;
    private Node last;
    private int N;
    private class Node{
        public T item;
        public Node next;

        public Node(T item, Node next) {
            this.item = item;
            this.next = next;
        }
    }
    //队列的构造方法
    public 队列(){
        this.head=new Node(null,null);
        this.last=null;
        this.N=0;
    }
    //判断队列是否为空
    public boolean isEmpty(){
        return N==0;
    }
    //返回队列中元素的个数
    public int number(){
        return N;
    }
    //向队列中插入一个元素
    public void insert(T t){
        if(last==null){
           last = new Node(t,null);
            head.next=last;
        }else{
            Node oldLast=last;
            last=new Node(t,null);
            oldLast.next=last;
        }
        N++;
    }
    //从队列中拿出一个元素
   public T desert(){
        if(isEmpty()){
            return null;
        }
        Node oldlast=head.next;
        head.next=oldlast.next;
        N--;
        if(isEmpty()){
            last=null;
        }
        return oldlast.item;

   }
    @Override
    public Iterator<T> iterator() {
        return new QIterator();
    }
    private class QIterator implements Iterator<T>{
        private Node n;

        public QIterator() {
            this.n = head ;
        }

        @Override
        public boolean hasNext() {
            return n.next!=null;
        }

        @Override
        public T next() {
            n=n.next;
            return n.item;
        }
    }

}
