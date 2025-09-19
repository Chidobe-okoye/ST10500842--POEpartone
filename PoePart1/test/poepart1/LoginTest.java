
package poepart1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    @Test
    public void testValidUserRegistration() {
        Login login = new Login("usr_", "Password1!", "271234567890", "usr_", "Password1!");
        assertTrue(login.chechUserName(), "Username should be valid");
        assertTrue(login.checkPassword("Password1!"), "Password should meet requirements");
        assertTrue(login.checkCellphoneNumber(), "Cellphone should be valid");
        assertEquals("the user has been registered successfully", login.registerUser());
    }

    @Test
    public void testInvalidUsername() {
        Login login = new Login("user", "Password1!", "271234567890", "user", "Password1!");
        assertFalse(login.chechUserName(), "Username should be invalid");
        assertEquals("the username is incorrectly formatted", login.registerUser());
    }

    @Test
    public void testInvalidPassword() {
        Login login = new Login("usr_", "pass", "271234567890", "usr_", "pass");
        assertFalse(login.checkPassword("pass"), "Password should fail requirements");
        assertEquals("the password does not meet the complexity requirements", login.registerUser());
    }

    @Test
    public void testInvalidCellphoneNumber() {
        Login login = new Login("usr_", "Password1!", "0812345678", "usr_", "Password1!");
        assertFalse(login.checkCellphoneNumber(), "Cellphone number should be invalid");
    }

    @Test
    public void testLoginSuccess() {
        Login login = new Login("usr_", "Password1!", "271234567890", "usr_", "Password1!");
        assertTrue(login.loginUser(), "Login should succeed");
        assertEquals("welcomusr_it is nice to see you again!", login.returnLoginStatus());
    }

    @Test
    public void testLoginFail() {
        Login login = new Login("usr_", "Password1!", "271234567890", "wrongUser", "wrongPass");
        assertFalse(login.loginUser(), "Login should fail");
        assertEquals("Username or password is incorrect, pls try again.", login.returnLoginStatus());
    }
}
