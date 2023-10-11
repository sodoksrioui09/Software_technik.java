package thkoeln.st.basics.exercise.E01Variables;

import org.junit.Test;
import static org.junit.Assert.*;

public class SayHelloTest {

    @Test
    public void sayHelloTest() {
        assertTrue(SayHello.sayHello().contains("Hello"));
    }
}
