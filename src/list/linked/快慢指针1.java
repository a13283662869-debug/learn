package list.linked;

public class 快慢指针1 {
    public static void main(String[] args) {
        //核心思想：快指针一次走两步，慢指针一次走一步
        //快指针走到头时，慢指针刚好停在中间，只遍历一遍，时间复杂度 O(n)

        //1. 奇数个元素：1 2 3 4 5，中间值是 3
        LinkList<Integer> odd = new LinkList<>();
        for (int i = 1; i <= 5; i++) {
            odd.insert(i);
        }
        System.out.println("奇数个 " + toStr(odd) + " 中间值 = " + odd.getMid());

        //2. 偶数个元素：1 2 3 4，慢指针会停在中间偏后的那个，也就是 3
        LinkList<Integer> even = new LinkList<>();
        for (int i = 1; i <= 4; i++) {
            even.insert(i);
        }
        System.out.println("偶数个 " + toStr(even) + " 中间值 = " + even.getMid());

        //3. 只有一个元素，中间值就是它自己
        LinkList<Integer> one = new LinkList<>();
        one.insert(100);
        System.out.println("一个元素 " + toStr(one) + " 中间值 = " + one.getMid());

        //4. 空链表，返回 null
        LinkList<Integer> empty = new LinkList<>();
        System.out.println("空链表 " + toStr(empty) + " 中间值 = " + empty.getMid());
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
