package tree.bst;

import queue.队列;

public class test2 {
    static void main() {
        BinaryTree<Integer, String> tree = new BinaryTree<>();
        tree.put(8, "a"); tree.put(3, "b"); tree.put(10, "c");
        tree.put(1, "d"); tree.put(6, "e"); tree.put(14, "f");
        tree.put(4, "g"); tree.put(7, "h"); tree.put(13, "i");

        队列<Integer> pre = tree.preErgodic();
        for (Integer key : pre){
            System.out.println(key + " ");
        }
        队列<Integer> mid = tree.midErgodic();
        for (Integer key : mid){
            System.out.println(key + " ");
        }
        队列<Integer> after = tree.afterErgodic();
        for (Integer key : after){
            System.out.println(key + " ");
        }
        System.out.println("------------");
        队列<Integer> level=tree.levelErgodic();
        for(Integer key:level){
            System.out.println(key+"  ");
        }
    }
}
