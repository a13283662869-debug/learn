package list.linked;

/**
 * 单向链表 + 快慢指针判断是否有环
 */
public class CycleLinkedList {

    // 头节点
    private Node head;

    // 链表节点
    private static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }
      /**
     * 判断链表中是否有环（快慢指针）
     *
     * @return true 表示有环，false 表示无环
     */
    public int ifCycle(Node first) {
        Node fast=first;
        Node slow=first;
        while (fast!=null&&fast.next!=null){
                       fast=fast.next.next;
            slow=slow.next;
            if(fast == slow){
                Node temp=first;
                while (temp!=slow){
                    temp=temp.next;
                    slow=slow.next;

                        return slow.val;
                                    }
                            }
        }
        return 0;
            }

}
