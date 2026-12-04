package analysis;

public class 递归阶乘 {
    static void main(String[] args){
        long n=10L;
        long result=fun1(n);
        System.out.println("阶乘的结果为"+result);
    }
    public static long fun1(long n){
        if(n==1){
            return 1;
        }
        return n*fun1(n-1);
    }
}
