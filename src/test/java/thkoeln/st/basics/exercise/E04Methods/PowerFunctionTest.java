package thkoeln.st.basics.exercise.E04Methods;

import org.junit.Test;
import static org.junit.Assert.*;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.Assert.assertEquals;

public class PowerFunctionTest {
    @Test
    public void powerFunctionTest() {
        assertEquals(64, invokeMethod(PowerFunction.class, "powerFunction", new Class[]{int.class, int.class}, new Object[]{4, 3}));
        assertEquals(0, invokeMethod(PowerFunction.class, "powerFunction", new Class[]{int.class, int.class}, new Object[]{0, 1}));
        assertEquals(1, invokeMethod(PowerFunction.class, "powerFunction", new Class[]{int.class, int.class}, new Object[]{0, 0}));
        assertEquals(64, invokeMethod(PowerFunction.class, "powerFunction", new Class[]{int.class, int.class}, new Object[]{8, 2}));
        assertEquals(1024, invokeMethod(PowerFunction.class, "powerFunction", new Class[]{int.class, int.class}, new Object[]{2, 10}));
        assertEquals(-27, invokeMethod(PowerFunction.class, "powerFunction", new Class[]{int.class, int.class}, new Object[]{-3, 3}));
        assertEquals(81, invokeMethod(PowerFunction.class, "powerFunction", new Class[]{int.class, int.class}, new Object[]{-3, 4}));
    }

    private Object invokeMethod(Class<?> testClass, String methodName, Class[] parameterTypes, Object[] parameterValues) {
        Object result = null;

        try {
            Method method = testClass.getMethod(methodName, parameterTypes);
            result = method.invoke(testClass, parameterValues);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e) {
            e.printStackTrace();
        }

        return result;
    }
}
