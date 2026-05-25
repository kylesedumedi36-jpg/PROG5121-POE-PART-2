
package part1;

import org.junit.Test;
import static org.junit.Assert.*;

public class MessageTest {

    @Test
    public void testRecipient() {

        Message msg = new Message(1, "+27718693002", "Hello");

        assertTrue(msg.checkRecipientCell());
    }
}
