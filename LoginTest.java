package com.mycompany.prog5121poep3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author @Gaopalelwe
 */
public class LoginTest {

    Login login = new Login();

    @Test
    public void testUsernameCorrect() {
        assertTrue(login.checkUserName("abc_"));
    }

    @Test
    public void testPasswordCorrect() {
        assertTrue(login.checkPasswordComplexity("Password1!"));
    }

    @Test
    public void testCellNumberCorrect() {
        assertTrue(login.checkCellPhoneNumber("+27843355044"));
    }
}
