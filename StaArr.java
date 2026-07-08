import java.util.ArrayList;
public class StaArr{
    public static void main(String [] args){
        ArrayList<String>  names = new ArrayList<>();

        names.add  ("Jhon");
        names.add  ("Gowtham");
        names.add  ("Faruhk");
        names.add  ("Raj");
        names.add ("Prem");

        System.out.println("Names :" +names);

        System.out.println("Name of Student :" + names.get(4));

        System.out.println("Updated Name List :" + names.set(3,"Haas"));

        System.out.println(" Final List :" + names.remove(2));
    }
}