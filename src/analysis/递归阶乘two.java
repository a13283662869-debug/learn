package analysis;

public class 递归阶乘two {
    public static void main(String[] args){
        long start=System.currentTimeMillis();
        long n=10l;
        long result=fun1(n);
        System.out.println("阶乘的结果为"+result);
        long end=System.currentTimeMillis();
        System.out.println("程序耗时"+(end-start));
    }
    public static long fun1(long n){
        long result1=1;
        for(int i=1;i<=n;i++){
            result1=result1*i;
        }
        return result1;
    }
}
