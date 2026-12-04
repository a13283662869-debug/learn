package list.linked;

public class TwoWayLinkListTest {
    public static void main(String[] args){
        双向链表<String> s1 =new 双向链表<>();
        s1.insert("姚明");
        s1.insert("科比");
        s1.insert(1,"詹姆斯");
        s1.insert("麦迪");
        for(String s:s1){
            System.out.println(s);
        }
        System.out.println(".............");
        String getResult=s1.get(1);
        System.out.println("获取索引1处的结果为"+getResult);
        //测试删除
        String remove1=s1.remove(0);
        System.out.println("删除的元素是："+remove1);
        System.out.println("第一个元素是："+s1.getFirst());
        System.out.println("最后一个元素是："+s1.getLast());
        s1.clear();
        System.out.println("清空后链表的元素个数为："+s1.length());
    }
}
