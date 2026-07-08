import java.io.FileReader;
import java.io.IOException;

public class Check{
 static void  readfile() throws IOException {
     FileReader fr = new FileReader("data.txt");

     System.out.println(" File Successfull Opened\n");

     int ch;

      while((ch =fr.read()) != -1){
         System.out.print((char) ch);
      }
     fr.close();

 }

public static void main (String[] args){

    try{
        readfile();

    }catch(IOException e){
        System.out.println("File not Found");
    }
 }
}