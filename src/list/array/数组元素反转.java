package list.array;

public class 数组元素反转 {
    public static void main(String[] args){
        int [] arr={1,2,3,4,5};
        int end=arr.length-1;
        for(int start=0;start<=end;start++,end--){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
        }
        for(int i=0;i<=arr.length-1;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
