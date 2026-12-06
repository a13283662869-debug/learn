package heap;

public class HeapSort {
    //判断heap堆中索引i处的元素是否小于索引j处的元素
    private static boolean less (Comparable[] heap,int i,int j){
        return heap[i].compareTo(heap[j])<0;
    }
    //交换heap堆中i索引和j索引处的值
    private static void exch(Comparable[] heap,int i,int j){
         Comparable temp=heap[i];
         heap[i]=heap[j];
         heap[j]=temp;
    }
    //根据原数组source,构造出堆heap
    private static void creatHeap(Comparable[] source,Comparable[] heap){
          System.arraycopy(source,0,heap,0,source.length);
          for(int i=source.length/2-1;i>=0;i--){
              sink(heap,i,source.length-1);
          }
    }
    //对source数组中的数据从小到大的排序
    public static void sort(Comparable[] source){
          Comparable[] heap=new Comparable[source.length];
          creatHeap(source,heap);
          int N=source.length-1;
          while(N>0){
              exch(heap,0,N);
              N--;
              sink(heap,0,N);
          }
          System.arraycopy(heap,0,source,0,source.length);
    }
    //在heap堆中，对target处的元素做下沉，范围是0-range
    private static void sink(Comparable[] heap,int target,int range){
       while (2*target+1<=range){
           int maxIndex;
           if(2*target+2<=range){
               if(less(heap,2*target+1,2*target+2)){
                   maxIndex=2*target+2;
               }else{
                   maxIndex=2*target+1;
               }
           }else{
               maxIndex=2*target+1;
           }
           if(!less(heap,target,maxIndex)){
               break;
           }else{
               exch(heap,target,maxIndex);
           }
           target=maxIndex;
       }
    }
}
