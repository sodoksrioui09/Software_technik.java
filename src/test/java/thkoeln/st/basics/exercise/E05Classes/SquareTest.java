package thkoeln.st.basics.exercise.E05Classes;

import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import static org.junit.Assert.*;

public class SquareTest {

    @Test
    public void createSquareClassWithDefaultConstructorTest() throws Exception {
        Class squareClass = Class.forName("thkoeln.st.basics.exercise.E05Classes.Square");
        Object squareObject = squareClass.newInstance();

        Method getRadiusMethod = squareClass.getMethod("getWidth", new Class[]{});
        assertEquals(1d, getRadiusMethod.invoke(squareObject, new Object[]{}));

        Method getColorMethod = squareClass.getMethod("getColor", new Class[]{});
        assertEquals("red", getColorMethod.invoke(squareObject, new Object[]{}));

        Method getAreaMethod = squareClass.getMethod("getArea", new Class[]{});
        assertEquals(1d, getAreaMethod.invoke(squareObject, new Object[]{}));
    }

    @Test
    public void createSquareClassWithArgumentConstructorTest() throws Exception {
        Class squareClass = Class.forName("thkoeln.st.basics.exercise.E05Classes.Square");
        Constructor ctor = squareClass.getConstructor(double.class, String.class);
        Object circleObject = ctor.newInstance(new Object[] { 2.5d, "blue" });

        Method getRadiusMethod = squareClass.getMethod("getWidth", new Class[]{});
        assertEquals(2.5d, getRadiusMethod.invoke(circleObject, new Object[]{}));

        Method getColorMethod = squareClass.getMethod("getColor", new Class[]{});
        assertEquals("blue", getColorMethod.invoke(circleObject, new Object[]{}));

        Method getAreaMethod = squareClass.getMethod("getArea", new Class[]{});
        assertEquals(6.25d, getAreaMethod.invoke(circleObject, new Object[]{}));
    }
}
