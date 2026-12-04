package list.linked;

import java.util.Iterator;

public class LinkList <T> implements Iterable<T>{
    private   Node head;
    private  int N;
    private  class Node{
        T item;
        Node next;
        public Node(T item,Node next){
            this.item=item;
            this.next=next;
        }
    }
    //初始化头节点和元素个数
    public LinkList(){
        this.head=new Node(null,null);
        this.N=0;
    }
    //清空链表
    public void clear(){
        head.next=null;
        this.N=0;
    }
    //获取链表的长度
    public int length(){
        return N;
    }
    //判断链表是否为空
    public boolean isEmpty(){
        return N==0;
    }
    //获取指定位置i处的元素
    public T get(int i){
        //通过循环
        Node n=head.next;
        for(int index=0;index<i;index++){
            n=n.next;
        }
        return n.item;
    }
    //向链表中添加一个元素
    public void insert(T t){
        Node n=head;
        while(n.next!=null){
            n=n.next;
        }
        Node newNode=new Node(t,null);
        //让当前最后一个节点指向新节点
        n.next=newNode;
        N++;
    }
    //在指定位置处添加一个新节点
    public void add(int i,T t){
        //获取i-1位置的节点
        Node n=head;
        for(int index=0;index<i;index++){
            n=n.next;
        }
        //获取i位置处的节点
        Node nn=n.next;
        Node newNode=new Node(t,nn);
        n.next=newNode;
        N++;
    }
    //删除指定位置i处的元素，并返回被删除的元素
    public T delete(int i){
        Node n=head;
        for(int index=0;index<i-1;index++){
            n=n.next;
        }
        Node nn=n.next;
        Node nnn=nn.next;
        n.next=nnn;
        N--;
        return nn .item;
    }
    //查找元素t在链表中第一次出现的位置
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

    //返回一个迭代器，外部就可以用foreach遍历链表了
    @Override
    public Iterator<T> iterator(){
        return new ListIterator();
    }

    //私有内部类实现Iterator接口，能直接访问外部类的head
    private class ListIterator implements Iterator<T>{
        private Node cursor = head; //游标，一开始指向头节点

        @Override
        public boolean hasNext(){
            return cursor.next != null; //后面还有节点吗
        }

        @Override
        public T next(){
            cursor = cursor.next; //游标先往后走一步
            return cursor.item;   //再返回这个节点的元素
        }
    }
    //通过快慢指针查找链表的中间值
    public T getMid(){
        if(head.next==null){
            return null; //空链表没有中间值
        }
        Node slow=head.next; //慢指针一次走一步
        Node fast=head.next; //快指针一次走两步
        //快指针走完（或快指针的下一步为空）时，慢指针正好在中间
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow.item;
    }

    //判断链表是否有环：快指针一次两步，慢指针一次一步，能相遇说明有环
    public boolean hasCycle(){
        Node slow=head.next; //慢指针一次走一步
        Node fast=head.next; //快指针一次走两步
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true; //快慢指针相遇，说明有环
            }
        }
        return false; //快指针走到头都没相遇，说明没环
    }

    //造环：让最后一个节点指向第index个元素（下标从0开始），专门用来测试hasCycle
    public void createCycle(int index){
        if(head.next==null){
            return; //空链表造不了环
        }
        //先找到第index个元素
        Node target=head.next;
        for(int i=0;i<index;i++){
            target=target.next;
        }
        //再找到最后一个节点，让它指回target
        Node last=head.next;
        while(last.next!=null){
            last=last.next;
        }
        last.next=target;
    }

    //通过双指针的方式来实现链表的反转
    public Node reverselist(){
        Node cur=head.next;
        Node pre=null;
        while (cur!=null){
            Node temp=cur.next;
            cur.next=pre;
            pre=cur;
            cur=temp;
        }
        head.next=pre;
        return pre;
    }
    //通过递归方式来实现链表的反转
    public void reverseList(){
       head.next=reverse(head.next,null);
    }
    private Node reverse(Node cur,Node pre){
        if(cur==null){
            return pre;
        }
        Node temp=cur.next;
        cur.next=pre;
        return reverse(temp,cur);
    }
}
