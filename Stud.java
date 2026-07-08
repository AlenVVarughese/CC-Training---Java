import java.util.ArrayList;

public class Stud{
    public static void main(String [] args){
        ArrayList <Integer> marks = new ArrayList<>();
        marks.add (70);
        marks.add (90);
        marks.add (80);
        marks.add (30);

        System.out.println( "Marks : " + marks);
        System.out.println( "Highest mark : " +marks.get(1));
        System.out.println("Lowest mark :" + marks.set(3,50));
        System.out.println("Marks :" + marks.remove(2) );
        System.out.println("Final Mark List :" + marks);
        
    }
}