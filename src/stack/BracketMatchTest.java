package stack;

public class BracketMatchTest {
    public static void main(String[] args){
        String str="(上海(长安)()";
        boolean match=isMatch(str);
        System.out.println(str+"中的括号是否匹配"+match);
    }
    public static boolean isMatch(String str){
     Stack<Character> newstack=new Stack<>();
     for(int i=0;i< str.length();i++){
         char c=str.charAt(i);
         if(c=='('){
          newstack.push(c);
         } else if (c==')') {
             Character temp=newstack.pop();
         if(temp==null){
                return false;
         }
         }else{
             continue;
         }
     }
     if(newstack.isEmpty()){
         return true;
     }else return false;
    }
}
