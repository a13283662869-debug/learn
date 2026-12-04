package list.linked;

public class 快慢指针2 {
    public static void main(String[] args) {
        //核心思想：快指针一次走两步，慢指针一次走一步
        //如果有环，快指针一定会在环里追上慢指针；如果没环，快指针先走到 null，流程结束

        //1. 没有环的链表：1 2 3 4 5
        LinkList<Integer> noCycle = new LinkList<>();
        for (int i = 1; i <= 5; i++) {
            noCycle.insert(i);
        }
        System.out.println("无环链表 " + toStr(noCycle) + " 有环吗 = " + noCycle.hasCycle());

        //2. 有环的链表：1 2 3 4 5，让最后一个节点 5 再指回 3
        LinkList<Integer> cycle = new LinkList<>();
        for (int i = 1; i <= 5; i++) {
            cycle.insert(i);
        }
        //注意：链表有环以后就不能再用foreach遍历了，会死循环，所以内容要提前取好
        String content = toStr(cycle);
        cycle.createCycle(2); //下标2就是元素3
        System.out.println("有环链表 " + content + " 尾巴指回3，有环吗 = " + cycle.hasCycle());

        //3. 只有一个元素且自成一环：1 指向自己
        LinkList<Integer> self = new LinkList<>();
        self.insert(100);
        self.createCycle(0);
        System.out.println("单元素自环 有环吗 = " + self.hasCycle());

        //4. 空链表，没环
        LinkList<Integer> empty = new LinkList<>();
        System.out.println("空链表 有环吗 = " + empty.hasCycle());
    }

    //把链表元素拼成 [1,2,3] 的形式，方便打印
    private static String toStr(LinkList<Integer> list) {
        StringBuilder sb = new StringBuilder("[");
        for (Integer x : list) {
            sb.append(x).append(",");
        }
        if (list.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.append("]").toString();
    }
}
