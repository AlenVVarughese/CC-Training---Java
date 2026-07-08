import java.util.ArrayList;
public class IntArr{
    public static void main (String [] args){

        ArrayList<Integer> Token =  new ArrayList<>();
        Token.add (90);
        Token.add (89);
        Token.add (69);
        Token.add (78);
        Token.add (49);


        System.out.println("Token Numbers :" + Token);
        System.out.println("Token Number :" + Token.get(3));
        System.out.println("Updated List :" + Token.set(2,100));
        System.out.println("Index of 90 : " + Token.indexOf(90));
         System.out.println("Final List :" +Token);



    }
}