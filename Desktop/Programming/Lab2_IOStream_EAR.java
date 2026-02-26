
import java.io.*;


public static void main() throws Exception {
    //Task 1
    System.out.println("-------------Task 1------------");
    //File name for this task is : stock.txt

    DataInputStream file = new DataInputStream(new FileInputStream("stock.txt"));
    int x;
    while (true) {
    String Company = file.readUTF();
    Double P = file.readDouble();
    System.out.print("Company" +Company + "Price"+ P );


    }



   // DataInputStream Din = new DataInputStream(new FileInputStream("stock.txt"));

   // try {
       // while (true) {
           // String company = Din.readUTF();
          //  double price = Din.readDouble();
          //  System.out.println("Company: " + company + " | Stock price: " + price);
    //    }
   // } catch (EOFException e) {
     //   System.out.println("The file end. ");
    
    //Statement to display in the console.
    //System.out.println("Company: " + company + " | Stock price: " + price);


    //Task 2
    //File name for this task is : EAR.txt
    System.out.println("-------------Task 2------------");
    System.out.println("Check the file");
    var BW = new BufferedWriter(new FileWriter("EAR.txt",true));
    BW.newLine();
    BW.write("Taghreed mohammed almalki");
    BW.close();


    //Task 3
    //File name for this task is : EAR.txt
    System.out.println("-------------Task 3------------");
    BufferedReader buffRead = new BufferedReader(new FileReader("EAR.txt"));
    int v;
    while (buffRead.ready() && (v = buffRead.read()) != -1) {
        if (v == 'a') System.out.print('@');
        else System.out.print((char) v);
    }

    buffRead.close();
}