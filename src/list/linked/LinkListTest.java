package list.linked;

public class LinkListTest {
    public static void main(String[] args) {
        //1. 创建一个链表对象（<>里面写你要装的元素类型，比如String、Integer）
        LinkList<String> list = new LinkList<>();

        //2. 往链表尾部放几个元素
        list.insert("张三");
        list.insert("李四");
        list.insert("王五");

        //3. 用foreach遍历：语法就是 for(元素类型 变量名 : 容器)
        //   能这样写，是因为LinkList实现了Iterable接口
        for (String name : list) {
            System.out.println(name);
        }

        //4. 对比一下：以前只能用下标挨个取
        System.out.println("---用get(i)取---");
        for (int i = 0; i < list.length(); i++) {
            System.out.println(list.get(i));
        }
    }
}
