public class exception1{
public static void main(String[] args) {

try{
    int a =20;
    int b=30;
    int result = a/b;
    System.out.println(result);
    
}
catch ( ArithmeticException e){
     System.out.println(" Cannot divided by zero");

}
System.out.println( "Program Continues...");
}

}