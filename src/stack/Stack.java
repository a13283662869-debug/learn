package stack;

import java.util.Iterator;

public class Stack<T> implements Iterable<T>{
    private Node head;
    private int N;
    private class Node{
        public T item;
        public Node next;
        public Node(T item,Node next){
            this.item=item;
            this.next=next;
        }
    }
    public Stack(){
        this.head=new Node(null,null);
        this.N=0;
    }
    //判断当前栈元素个数是否为空
    public boolean isEmpty(){
        return N==0;
    }
    //获取栈元素中的个数
    public int size(){
        return N;
    }
    //把元素压入栈
    public void push(T t){
        Node first=head.next;
        Node newNode=new Node(t,null);
        head.next=newNode;
        newNode.next=first;
        N++;
    }
    public T pop(){
        //找到首节点指向的第一个节点
        Node first=head.next;
        //让首节点指向第一个节点的下一个节点
        if(isEmpty()){
            return null;
        }
        head.next=first.next;
        //元素个数减一
        N--;
        return first.item;
    }
    @Override
    public Iterator<T> iterator() {
        return new SIterator();
    }
    private class SIterator implements Iterator{
        private Node n;

        public SIterator() {
            this.n =head;
        }

        @Override
        public boolean hasNext() {

            return n.next!=null;
        }

        @Override
        public Object next() {
            n=n.next;
            return n.item;
        }
    }
}