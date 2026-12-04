package stack;

public class ReversePolishNotationTest {
    public static void main(String[] args){
        String[] notaion={"3","17","15","-","*","18","6","/","+"};
        int result=caculate(notaion);
        System.out.println("逆波兰表达式的结果为："+result);
    }
    public static int caculate(String[] notation){
        Stack<String> temp=new Stack<String>();
        for(String token:notation){
            if(isOperator(token)){
                if(temp.size()<2){
                    throw new IllegalArgumentException("操作数不足，无法执行运算：" + token);
                }else{
                    int right = Integer.parseInt(temp.pop());
                    int left = Integer.parseInt(temp.pop());

                    int result = switch (token) {
                        case "+" -> left + right;
                        case "-" -> left - right;
                        case "*" -> left * right;
                        case "/" -> left / right;
                        default -> throw new IllegalArgumentException("未知运算符：" + token);
                    };

                    temp.push(String.valueOf(result));
                }
            }else{
                temp.push(token);
            }
        }
        return Integer.parseInt(temp.pop());
    }
    private static boolean isOperator(String token) {
        return "+".equals(token)
                || "-".equals(token)
                || "*".equals(token)
                || "/".equals(token);
    }
}
