package list.array;

public class SequenceList<T>{
    //存储元素的数组
    private T[] eles;
    //存储当前顺序表中元素的个数
    private int N;
    //构造方法
    public SequenceList(int capacity){
        //初始化数组
        this.eles=(T[])new Object[capacity];
        //初始化长度
        this.N=0;
    }
    //清空顺序表
    public void clear(){
        this.N=0;
    }
    //判断顺序表是否为空
    public boolean isempy(){
         return N==0;
    }
    //获取线性表的长度
    public int length(){
        return N;
    }
    //获取指定位置的元素
    public T get(int i){
        return eles[i];
    }
    //向线性表中添加元素t
    public void insert(T t){
        eles[N++]=t;
    }
    //在i元素处插入元素t
    public void insert(int i,T t){
        for(int index=N-1;index>i;index--){
            eles[index]=eles[index-1];
        }
        eles[i]=t;
        N++;
    }
    //删除指定位置i处的元素，并返回该元素
    public T remove(int i){
        T current=eles[i];
        for(int index=i;index<N-1;index++){
            eles[index]=eles[index+1];
        }
        N--;
        return current;
    }
    //查找t元素第一次出现的位置
    public int indexof(T t){
        for(int i=0;i<N;i++){
            if(eles[i].equals(t)){
                return i;
            }
        }
        return -1;
    }
}
