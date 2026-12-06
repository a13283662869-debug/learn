package MaxQueue;

public class test {
    public static void main(String[] args) {
        //测试一：插入9 8 5 3，连续删除最大值，应输出9 8 5 3
        MaxPriorityQueue<Integer> queue=new MaxPriorityQueue<>(10);
        queue.insert(9);
        queue.insert(8);
        queue.insert(5);
        queue.insert(3);
        System.out.print("连续删除最大值：");
        while(!queue.isEmpty()){
            System.out.print(queue.delMax()+" ");
        }
        System.out.println();

        //测试二：空队列的边界情况，delMax应返回null且N不能被减成负数
        System.out.println("空队列isEmpty："+queue.isEmpty());
        System.out.println("空队列size："+queue.size());
        System.out.println("空队列delMax："+queue.delMax());

        //测试三：删除完再插入，验证N没有错乱
        queue.insert(1);
        System.out.println("重新插入后size："+queue.size());
        System.out.println("重新插入后delMax："+queue.delMax());
    }
}
