public class Length{
    public static void main(String[] args){

        String Name= "Alen V Varughese";
        String S = "Mr.";

        String Dog = "DOBERMAN";
        String Bow = "doberman";

        System.out.println("Name:"+ Name.length());
        System.out.println("Name:"+ Name.charAt(9));
        System.out.println("Name:"+ Name.toLowerCase());
        System.out.println("Name:"+ Name.toUpperCase());
         System.out.println(S.concat(Name));

        System.out.println(Dog.equals(Bow));
        System.out.println(Dog.equalsIgnoreCase(Bow));

         System.out.println(Name.contains("l"));
    }
}