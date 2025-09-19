/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandregister;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Montle Gqola
 */

public class loginTest {

    private login testUser;

    
    public void setUp() {
        testUser = new login("Ernie", "Mtirara", "jd_", "Password1@", "+27123456789");
    }

    // ------------------ USERNAME TESTS ------------------
    @Test
    public void testCheckUserName_CorrectFormat() {
        assertTrue(testUser.checkUserName());
    }

    @Test
    public void testCheckUserName_IncorrectFormat() {
        login user = new login("Ernie", "Mtirara", "kyle!!!!!!", "Password1@", "+27123456789");
        assertFalse(user.checkUserName());
    }

    // ------------------ PASSWORD TESTS ------------------
    @Test
    public void testCheckPasswordComplexity_Correct() {
        assertTrue(testUser.checkPasswordComplexity());
    }

    @Test
    public void testCheckPasswordComplexity_Incorrect() {
        login user = new login("Ernie", "Mtirara", "jd_", "password", "+27123456789");
        assertFalse(user.checkPasswordComplexity());
    }

    // ------------------ CELLPHONE TESTS ------------------
    @Test
    public void testCheckCellPhoneNumber_Correct() {
        assertTrue(testUser.checkCellPhoneNumber());
    }

    @Test
    public void testCheckCellPhoneNumber_Incorrect() {
        login user = new login("Ernie", "Mtirara", "jd_", "Password1@", "08966553");
        assertFalse(user.checkCellPhoneNumber());
    }

    // ------------------ REGISTRATION TESTS ------------------
    @Test
    public void testRegisterUser_Success() {
        assertEquals("User registered successfully!", testUser.registerUser());
    }

    @Test
    public void testRegisterUser_Failure() {
        login user = new login("Ernie", "Mtirara", "jd", "pass", "08966553");
        assertNotEquals("User registered successfully!", user.registerUser());
    }

    // ------------------ LOGIN TESTS ------------------
    @Test
    public void testLogin_Success() {
        assertTrue(testUser.loginUser("jd_", "Password1@"));
    }

    @Test
    public void testLogin_Failure() {
        assertFalse(testUser.loginUser("wrongUser", "wrongPass"));
    }

    @Test
    public void testReturnLoginStatus_Success() {
        assertEquals("Welcome Ernie Mtirara, it is great to see you",
                testUser.returnLoginStatus("jd_", "Password1@"));
    }

    @Test
    public void testReturnLoginStatus_Failure() {
        assertEquals("Username or password incorrect, please try again",
                testUser.returnLoginStatus("wrongUser", "wrongPass"));
    }
}
