package symbol;

public class SymbolTableTest {
    public static void main(String[] args){
        //创建符号表对象
        符号表<Integer,String> s1 =new 符号表<>();
        s1.put(1,"李宁");
        s1.put(2,"安踏");
        s1.put(3,"361");
        s1.put(4,"特步");
        System.out.println("插入完毕后，元素的个数为"+s1.size());
        s1.put(2,"彪马");
        System.out.println("替换完毕后元素的个数为"+s1.size());
        //测试get方法
        System.out.println("替换完毕后键2对应的值为"+s1.get(2));
        //测试删除方法
        s1.delete(2);
        System.out.println("删除后元素的个数为"+s1.size());
    }
}
