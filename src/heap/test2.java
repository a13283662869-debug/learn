package heap;

public class test2 {
    static void main() {
        Integer[] arr = {4, 5, 8, 6, 7};
        HeapSort.sort(arr);
        System.out.println(java.util.Arrays.toString(arr)); // [4, 5, 6, 7, 8]
    }
}
