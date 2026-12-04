package stack;

public class StackTest {
    public static void main(String[] args){
    Stack<String> stack =new Stack<>();
    stack.push("a");
    stack.push("b");
    stack.push("c");
    stack.push("d");
    for(String item:stack){
        System.out.println(item);
    }
    System.out.println("__________");
    stack.pop();
        for(String item:stack){
            System.out.println(item);
            System.out.println(" ");
        }
    stack.pop();
        for(String item:stack){
            System.out.println(item);
            System.out.println(" ");
        }
    stack.pop();
        for(String item:stack){
            System.out.println(item);
            System.out.println(" ");
        }
    stack.pop();
        for(String item:stack){
            System.out.println(item);
            System.out.println(" ");
        }
        System.out.println(stack.isEmpty());
}
}


