/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registration;

/**
 *
 * @author Oreneile Kwenane
 */
import java.util.Scanner;

public class Registration {

    public static void main(String[] args) {

        Login login = new Login();
        Scanner scanner = new Scanner(System.in);
        Message message = new Message();
        MessageStorage storage = new MessageStorage();
        
                    storage.saveMessagesToJson("messages.json");


        System.out.println("\n________Register________");
        System.out.print("Enter your first name: ");
        login.firstName = scanner.next();

        System.out.print("Enter your last name: ");
        login.lastName = scanner.next();

        System.out.print("Enter Username: ");
        login.userName = scanner.next();

        System.out.print("Enter password: ");
        login.password = scanner.next();

        System.out.print("Enter cellphone number: ");
        login.cellPhone = scanner.next();

        System.out.println(login.registerUser());

        while (!login.checkUserName() || !login.checkPasswordComplexity()) {

            System.out.println("Try to register again!!!!!");

            System.out.print("Enter Username: ");
            login.userName = scanner.next();

            System.out.print("Enter Password: ");
            login.password = scanner.next();

            System.out.print("Enter cellphone number: ");
            login.cellPhone = scanner.next();

            System.out.println(login.registerUser());
        }

        System.out.println("\n________Login________");

        System.out.print("Enter Username: ");
        login.enteredUser = scanner.next();

        System.out.print("Enter Password: ");
        login.enteredPass = scanner.next();

        System.out.print("Enter cellphone number: ");
        login.enteredCell = scanner.next();

        System.out.println(login.returnLoginStatus());

        while (!login.loginUser()) {

            System.out.println("\nTry to Login again ..........");

            System.out.print("Enter Username: ");
            login.enteredUser = scanner.next();

            System.out.print("Enter Password: ");
            login.enteredPass = scanner.next();

            System.out.print("Enter cellphone number: ");
            login.enteredCell = scanner.next();

            System.out.println(login.returnLoginStatus());
        }

        System.out.println("\nWelcome to QuickChat.");

        do {
            System.out.println("1. Send Message");
            System.out.println("2. Show Messages");
            System.out.println("3. Search Message by ID");
            System.out.println("4. Delete Message by Hash");
            System.out.println("5. Show sender and recipient");
            System.out.println("6. Show Longest Message");
            System.out.println("7. Quit");
            System.out.print("Choose an option: ");

            message.choice = scanner.nextInt();

            switch (message.choice) {

                case 1:

                    System.out.print("How many messages would you like to send?: ");
                    int totalMessages = scanner.nextInt();
                    scanner.nextLine();

                    for (int i = 0; i < totalMessages; i++) {

                        System.out.println("\n________Message " + (i + 1) + "________");

                        System.out.print("Enter recipient number(include (+) country code): ");
                        message.recipient = scanner.next();

                        while (!message.checkRecipientCell()
                                .equals("Cellphone number successfully captured.")) {

                            System.out.print("Re-enter recipient number: ");
                            message.recipient = scanner.next();
                        }

                        scanner.nextLine();

                        System.out.print("Type message (max 250 characters): ");
                        message.message = scanner.nextLine();

                        while (message.message.length() > 250) {
                            System.out.println("Message too long.");
                            System.out.print("Type message (max 250 characters): ");
                            message.message = scanner.nextLine();
                        }

                        message.messageID =
                                String.valueOf((long) (Math.random() * 1000000000L));

                        message.createMessageHash();

                        System.out.println("""
                            1. Send Message
                            2. Store Message
                            3. Disregard
                            """);

                        int action = scanner.nextInt();

                        switch (action) {

                            case 1:
                                System.out.println(message.sentMessage());

                                storage.addMessage(
                                        message.messageID,
                                        message.recipient,
                                        message.message,
                                        message.messageHash,
                                        "SENT"
                                );
                                break;

                            case 2:
                                storage.addMessage(
                                        message.messageID,
                                        message.recipient,
                                        message.message,
                                        message.messageHash,
                                        "STORED"
                                );
                                
                                System.out.println("Message stored.");
                                break;

                            case 3:
                                System.out.println("Message disregarded.");
                                break;

                            default:
                                System.out.println("Invalid option.");
                        }
                    }

                    break;

                case 2:
                    System.out.println(storage.printMessages());
                    break;

                case 3:
                    scanner.nextLine();
                    System.out.print("Enter Message ID to search: ");
                    String searchID = scanner.nextLine();

                    System.out.println(storage.searchMessageByID(searchID));
                    break;

                case 4:
                    scanner.nextLine();
                    System.out.print("Enter Message Hash to delete: ");
                    String hash = scanner.nextLine();

                    System.out.println(storage.deleteMessageByHash(hash));
                    break;
                    
                case 5:
                        
                System.out.println(storage.displaySenderAndRecipient());
                break;
                    
                 case 6:
                      System.out.println("Longest Message:");
                      System.out.println(storage.getLongestMessage());
                        break;
                        
                        case 7:
                    System.out.println(login.firstName + " " + login.lastName + " Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
            
            
        } while (message.choice != 7);
    }
}