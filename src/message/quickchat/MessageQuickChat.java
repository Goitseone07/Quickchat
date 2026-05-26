/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package message.quickchat;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class MessageQuickChat {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
       Scanner input = new Scanner(System.in);
       System.out.println("Welcome to QuickChat.");
       
       System.out.print("How many messages do you wish to enter?");
       int totalToEnter = input.nextInt();
       input.nextLine();
        //consume newline
       int messageSent = 0;
       
       while (messageSent < totalToEnter){
           System.out.println("\n1)send Messages\n2)Show recently sent messages\n3)Quit");
           String choice = input.nextLine();
           
           switch (choice){
               case"1":
                   processNewMessage(input);
                   messageSent++;
                   break;
               case"2":
                      System.out.println("Coming Soon.");
                   break;
               case"3":
                   System.out.println("Goodbye!");
                   return;
               default:
                   System.out.println("Invalid option.");
           }
       } 
        System.out.println("Total messages processed:"+ messageSent);
       input.close();
    }
    private static void processNewMessage(Scanner input){
          System.out.print("Enter recipient(+code...):");
        String recipient = input.nextLine();
        System.out.print("Enter message:");
        String content = input.nextLine();
        
         Message msg = new Message(content, recipient);
         
          if (!msg.checkMessageLength()){
            System.out.println("Please enter a message of less than 250 characters.");
            return;
        }
        if (!msg.checkRecipientCell()){
            System.out.println("Cell phone number is incorrectly formatted.");
            return;
       }
        System.out.println("Message ready to send. choose: (S)end, (D)isregard, (St)ore");
        String action = input.nextLine().toLowerCase();
        
        if (action.contains("s")){
            System.out.println("Message successfully sent.");
            System.out.println("ID:" + msg.getMessageID() + "| Hash:"+ msg.getMessageHash());
            
        }else if (action.equals("0")|| action.contains("d")){
            System.out.println("Press 0 to delete the message");
        }else{
            System.out.println("Message successfully stored.");
        }
        
    }
        
}
