package list.linked;

import java.util.Iterator;

public class 双向链表<T> implements Iterable<T>{
    private class Node{
        public Node(T item,Node pre,Node next){
            this.item=item;
            this.pre=pre;
            this.next=next;
        }
        public T item;
        public Node pre;
        public Node next;
    }
    private Node head;
    private Node last;
    private int N;
    //构造方法
    public 双向链表(){
        //初始化头节点和尾节点
         this.head=new Node(null,null,null);
         this.last=null;
        //初始化元素个数
        this.N=0;
    }
    //清空链表
    public void clear(){
        this.head.next=null;
        this.N=0;
        this.last=null;
    }
    //获取链表的长度
    public int length(){
        return N;
    }
    //判断当前链表是否为空
    public boolean isEmpty(){
        return N==0;
    }
    //获取链表第一个元素
    public T getFirst(){
        if(isEmpty()){
            return null;
        }
        return head.next.item;
    }
    //获取最后一个元素
    public T getLast(){
        if(isEmpty()){
            return null;
        }
        return last.item;
    }
    //插入元素
    public void insert(T t){
        //如果链表为空
        if(isEmpty()){
        Node newNode=new Node(t,head,null);
        //让新节点成为尾节点;
        last=newNode;
        head.next=last;
        }else{
            Node oldLast=last;
            //如果链表不为空
            Node newNode=new Node(t,oldLast,null);
            //创建新节点
            oldLast.next=newNode;
            //让当前的尾节点指向新节点
            last=newNode;
            //让新节点称为尾节点
        }
        N++;
    }
    //在指定位置处插入元素
    public void insert(int i,T t){
        Node example=head;
        for(int index=0;index<i;index++){
            example=example.next;
        }
        Node curr=example.next;
        Node newNode=new Node(t,example,curr);
        example.next=newNode;
        curr.pre=newNode;
        N++;
    }
    //获取指定位置i处的元素
    public T get(int i){
        Node n=head;
        for(int index=0;index<=i;index++){
            n=n.next;
        }
        return n.item;
    }
    //找到元素t在链表中第一次出现的位置
    public int indexOf(T t){
        Node n=head;
        for(int i=0;n.next!=null;i++){
            n=n.next;
            if(n.item.equals(t)){
                return i;
            }
    }
        return -1;
    }
    //删除位置i处的元素，并返回该元素
    public T remove(int i){
        Node pre=head;
        //找到i位置的前一个节点
        for(int index=0;index<i;index++){
            pre=pre.next;
        }
        Node curr=pre.next;
        Node nextNode=curr.next;
        pre.next=nextNode;
        nextNode.pre=pre;
        N--;
        return curr.item;
    }
    @Override
    public Iterator<T> iterator() {
        return new TIterator();
    }
    private class TIterator implements Iterator<T>{
        private Node n;
        public TIterator(){
            this.n=head;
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

