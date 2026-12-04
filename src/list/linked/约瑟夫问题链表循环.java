package list.linked;

public class 约瑟夫问题链表循环 {
    public static void main (String[] args){
      //构建循环链表，包含41个节点，分别存储1-41之间的值
        Node<Integer> first=null;
        Node<Integer> pre=null;
        for(int i=1;i<=41;i++){
            if(i==1){
                first=new Node<>(i,null);
                pre=first;
                continue;
            }
            Node<Integer> newNode=new Node(i,null);
            pre.next=newNode;
            pre=newNode;
            if(i==41){
            pre.next=first;
            }
        }
      // 需要count计数器，模拟报数
        int count=0;
        //记录每次遍历拿到的节点，默认从首节点开始
        Node<Integer> n=first;
        //记录当前节点的下一个节点
        Node<Integer> before=null;
      //遍历循环链表
        while (n!=n.next){
            //模拟报数
            count++;
            //判断报数是否为3
            if(count==3){
                before.next=n.next;
                System.out.print(n.item+",");
                count=0;
                n=n.next;
            }else{
                before=n;
                n=n.next;
            }
            //如果为3，把当前节点删除，打印该节点，重置count=0,让当前节点后移
        }
        System.out.print(n.item);
    }
    private Node head;
       private static class Node<T>{
        T item;
        Node next;
        public Node(T item, Node next){
            this.item=item;
            this.next=next;
        }
    }
}
