package heap;

public class Heap_api<T extends Comparable<T>> {
    //存储堆中的元素
    private T[] items;
    private int N;
    public Heap_api(int capacity){
        this.items=(T[]) new Comparable[capacity]; ;
        this.N=0;
    }
    //判断堆中索引i处的元素是否小于索引j处的元素
    private boolean less(int i,int j){
        return items[i].compareTo(items[j])<0;
    }
    //交换堆中i索引和j索引处的值
    private void exch(int i,int j){
        T temp=items[i];
        items[i]=items[j];
        items[j]=temp;

    }
    //向堆中插入一个元素
    public void insert(T t){
        items[++N]=t;
        swim(N);
    }
    //上浮算法
    private void swim(int k){
        while(k>1){
            if(less(k/2,k)){
                exch(k/2,k);
            }else{
                break;
            }
            k=k/2;
        }
    }
    //删除堆中最大的元素，并返回这个最大元素
    public T delMax(){
        if(N==0){
            return null;
        }
        T max=items[1];
        exch(1,N);
        items[N]=null;
        N--;
        sink(1);
        return max;
    }
    private void sink(int k){
        while(2*k<=N){
            int maxIndex;
            if(2*k+1<=N){
                maxIndex=max(2*k,2*k+1);
            }else{
                maxIndex=2*k;
            }
            if(less(k,maxIndex)){
                exch(k,maxIndex);
            }else{
                break;
            }
            k=maxIndex;
        }
    }
    private int max(int i,int j){
        if(items[i].compareTo(items[j])<0){
            return j;
        }
        return i;

    }
}
