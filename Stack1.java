import java.util.Stack;

public class Stack1{
    public static void main (String [] args){
        Stack<Integer> Sta = new Stack<>();
        Sta.push(10);
        Sta.push(20);
        Sta.push(30);
        Sta.push(40);
        Sta.push(50);

        System.out.println("Stack Values :\n" +Sta);
        System.out.println("Top Element :\n" + Sta.peek());
        System.out.println("Removed Element: \n" + Sta.pop());
        System.out.println("Size of the Stack :\n" +Sta.size());
        System.out.println("3rd Element :\n" + Sta.search(40));
        Sta.clear();
        System.out.println("Check the stack is Empty: \n" + Sta.isEmpty());

    }
}