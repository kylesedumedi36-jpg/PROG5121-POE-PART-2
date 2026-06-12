package com.mycompany.prog5121poep3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author @Gaopalelwe
 */
public class MessageTest {

    @Test
    public void testMessageLengthValid() {
        Message m = new Message("+27843355044", "Hello");
        assertTrue(m.checkMessageLength());
    }
}
