package queue;
public class test {
    public static void main(String[] args){
        队列<String> s1=new 队列<>();
        s1.insert("a");
        s1.insert("b");
        s1.insert("c");
        s1.insert("d");
        for (String str : s1) {
            System.out.println(str);
        }
        s1.desert();
        for (String str : s1) {
            System.out.println(str);
        }

    }
}
