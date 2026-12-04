package tree.bst;

public class test1 {
    static void main() {
        BinaryTree<Integer,String> tree=new BinaryTree<>();
        tree.put(1,"张三");
        tree.put(2,"李四");
        tree.put(3,"王五");
        //测试输入
        System.out.println("插入完毕后元素的个数为："+tree.size());
        //测试获取
        System.out.println("查找键为2的元素"+tree.get(2));
        //测试删除
        tree.delet(2);
        System.out.println("删除键2后元素的个数为"+tree.size());
        System.out.println("删除后键3对应的元素为"+tree.get(2));
    }
}
