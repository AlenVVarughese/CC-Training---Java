class details{
     String name;
     int Cus_id;
     int ifc_code;
     String Branch;


     details(String n,int Cus,int ifc, String B){
       name=n;
       Cus_id=Cus;
       ifc_code=ifc;
       Branch= B;
     }
     
      void View(){
        System.out.println("Customer Name : "+ name);
        System.out.println("Customer id : "+ Cus_id);
        System.out.println("IFC Code : "+ ifc_code);
        System.out.println("Branch name : "+ Branch);
     }
}

public class Bank{
    public static void main (String[] args){
        details Cus1 =  new details("Guru",1928,978827600,"Ram Nagar");
        details Cus2 =  new details("Haas",19998,978898600,"Gandhi Nagar");
        details Cus3 =  new details("Veera",1498,973898600,"Gandhipuram");

        Cus1.View();
        System.out.println("\n************\n");
        Cus2.View();
        System.out.println("\n************\n");
        Cus3.View();
    }
}
