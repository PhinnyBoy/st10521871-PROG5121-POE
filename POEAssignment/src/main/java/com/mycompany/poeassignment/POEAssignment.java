/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//Pakage Files
package com.mycompany.poeassignment;

/**
 *
 * @author ST10521871 Mmola Matlou
 */

//Imports of Scanner
import java.util.Scanner;

//Main Class
public class POEAssignment {

    public static void main(String[] args) {
        
       //Declared my Scanner
       Scanner input = new Scanner(System.in);
        
      //This object allows me to use all the methods inside the LoginClass.
     LoginClass login = new LoginClass();
        
    //User must enter Registration Details. 
      System.out.println("<<<<< USER REGISTRATION >>>>>");
      
      //User must enter First Name
        System.out.println("Enter First Name: ");
       String firstName = input.nextLine();
        
      //User must enter Last Name
        System.out.println("Enter Last Name: ");
        String lastName = input.nextLine();

     //User must enter Username with the following requirements
        String username;
        do {
           System.out.println("Enter Username (must contain '_' and max 5 characters): ");
            username = input.nextLine();
         //If username is correct
            if (login.checkUserName(username)) {
                System.out.println("Username successfully captured");
                
                //if username is incorrect
            } else {
                System.out.println("Username incorrectly formatted.\nPlease ensure it contains an underscore\nand is no more than five characters long.");
            }
        //End loop
        } while (!login.checkUserName(username));

        
           // User must create a password with the following requirements
             String password;
        do {
            System.out.println("Enter Password (8+ chars, capital, number, special char): ");
            password = input.nextLine();
            
           //if password is entered correctly
           if (login.checkPasswordComplexity(password)) {
                System.out.println("Password successfully captured");
                
                // if Password is not entered correctly
            } else {
                System.out.println("Password is not correctly formatted.\nPlease esnure that the password contains 8 characters, \nA Capital letter, A Number and A Special charater.");
            }
        //End Loop
        } while (!login.checkPasswordComplexity(password));
        
        
         // User must Enter CellphoneNumber
         //Loop added
         String number;
         do {
            System.out.println("Enter Cellphone Number Starting with an international code(South Africa) (+27...): ");
            number = input.nextLine();
            
           //if user entered an international code
            if (login.checkCellphoneNumber(number)) {
                System.out.println("Cellphone number successfully added.");
                
            //If user entered the wrong international code or it has less or more numbers
            } else {
                System.out.println("Cell phone number incorrectly formated or \nDoes not contain international code.");
            }
         //end loop
        } while (!login.checkCellphoneNumber(number));

        // Register the user and the data is stored.
        System.out.println(login.registerUser(username, password, number, firstName, lastName));

        // User must enter login details
        System.out.println("\n<<<<< LOGIN >>>>");
        //Message if the user enterd the correct login details
        boolean success;
        //Loop added
        do {
            //User must enter login Details
            System.out.println("Enter Username: ");
            String loginusername = input.nextLine();
           
            System.out.println("Enter Password: ");
            String loginpassword = input.nextLine();
            
            
           //My message should display if the username and password are entered correctly
            success = login.loginUser(loginusername, loginpassword);
           //Not correct
            if (!success) {
                //if either username or password are entered incorrectly
                System.out.println("Username or password incorrect. Try again.");
            }
        //end loop
        } while (!success);
        //Display Messsaage
        System.out.println(login.returnLoginStatus(success));
       //close scanner
        input.close();
    }
}