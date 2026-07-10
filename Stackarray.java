import java.util.Stack;
class Stackarray{
    public static void main(String[] args){
       
        Stack<Integer> stack=new Stack<>();
//push
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        System.out.println("The stacks are:"+stack);

        //pop
        int remove=stack.pop();
        System.out.println("The pop element is:"+ remove);

        //peek
        System.out.println("The peek element:"+stack.peek());

        //size
        System.out.println("the stack element is:"+ stack.size());

        //isEmpty
        System.out.println("The stack is Empty is:"+stack.empty());




        

    }

}