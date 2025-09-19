/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandregister;

/**
 *
 * @author Montle Gqola
 */
public class main {
        public static void main(String[] args) {
        // Create a new user
        login user = new login("Ernie", "Mtirara", "jd_", "Password1@", "+27123456789");

        // Try to register the user
        System.out.println(user.registerUser());

        // Attempt login with correct details
        System.out.println(user.returnLoginStatus("jd_", "Password1@"));

        // Attempt login with wrong details
        System.out.println(user.returnLoginStatus("jd_", "WrongPass"));
    }
   
    }

