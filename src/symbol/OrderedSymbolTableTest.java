package symbol;

public class OrderedSymbolTableTest {
    public static void main(String[] args) {
        //创建对象
        有序符号表<Integer, String> s1 = new 有序符号表<>();
        s1.put(1,"张三");
        s1.put(2,"李四");
        s1.put(4,"王五");
        s1.put(5,"张三");
        s1.put(3,"田七");
    }
}
