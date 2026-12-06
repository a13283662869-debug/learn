package heap;

public class test {
    public static void main(String[] args) {
        Heap_api<String> heap=new Heap_api<>(10);
        heap.insert("a");
        heap.insert("b");
        heap.insert("c");
        heap.insert("d");
        heap.insert("e");
        String result=null;
        while((result=heap.delMax())!=null){
            System.out.print(result+" ");
        }
    }

}
