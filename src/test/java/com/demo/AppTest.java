package test.java.com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testMultiply() {
        App app = new App();
        assertEquals(6, app.multiply(2, 3));
    }
}