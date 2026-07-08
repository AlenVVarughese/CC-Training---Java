import java.util.ArrayList;
public class Str{
    public static void main (String [] args){
 ArrayList<Object>fruits = new ArrayList<>();

 fruits.add("Apple");
 fruits.add(89);
 fruits.add("Orange");
 fruits.add(70);

System.out.println(" List of fruits :"  + fruits);
System.out.println(" Price of the  Apple : "  + fruits.set(1,100));
System.out.println("Index of the orange :" + fruits.indexOf("Orange"));
System.out.println(" 3rd Row Fruit name :"  + fruits.get(2));


    }
}