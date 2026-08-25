import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
public class Main{
 public static void main(String[]args){
     Scanner input = new Scanner(System.in);
        int choice;
 
     do{
        System.out.println("====================");
        System.out.println("     ATM System     ");
        System.out.println("====================");
        System.out.println("1. Create Account");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println("Enter the choice: ");
         choice = input.nextInt();
       switch(choice){
         case 1:
            System.out.println("Enter account number");
            int accno = input.nextInt();
            if(accno<=0){System.out.println("Invalid account number");}
            else { System.out.println("Account number is valid");}
            System.out.println("Enter the name");
            input.nextLine();
            String name = input.nextLine();
            System.out.println("Enter PIN");
            int pin = input.nextInt();
            if(pin<1000||pin>9999){System.out.println("Invalid PIN");}
            else{System.out.println("PIN is valid");}
            System.out.println("Enter initial balance");
            double balance = input.nextDouble();
            if(balance<0){System.out.println("Invalid Balance");}
            else{System.out.println("Balance is valid");}
            try{
                 FileWriter writer = new FileWriter("accounts.txt",true);
                 writer.write(accno + "," + name + "," + pin + ","+ balance+ "\n");
                 writer.close();
            } catch(IOException e){
                System.out.println(e);
            }
            System.out.println("Account created successfully");
            break;
        case 2:
            System.out.println("Enter account number: ");
             int acc = input.nextInt();
            System.out.println("Enter PIN: ");
            int pass = input.nextInt();
            boolean loggedIn = false;
            try{
                FileReader reader = new FileReader("accounts.txt");
                BufferedReader br = new BufferedReader(reader);
                String line = br.readLine();
                
                while(line != null){
                    String[] data = line.split(",");
                    int storedAcc = Integer.parseInt(data[0]);
                      int storedPin = Integer.parseInt(data[2]);
                     if(acc==storedAcc&&pass==storedPin){
                      loggedIn = true;     }
                 line = br.readLine();
                  
                }
                if(loggedIn=true){System.out.println("Login Successful");}
             else{System.out.println("Invalid Account or PIN");} 
             } 
            catch(IOException e){
                System.out.println("System error");
            }
            break;
        case 3:
            System.out.println("3. Exiting....");
            break;
        default:
            System.out.println("Invalid choice");
       } 
     } while(choice!=3);







 }
}