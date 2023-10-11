package thkoeln.st.basics.exercise.E04Methods;

import org.junit.Test;
import static org.junit.Assert.*;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.Assert.assertEquals;

public class NumberOfVowelsTest {

    @Test
    public void numberOfVowelsTest() {
        assertEquals(2, invokeMethod(NumberOfVowels.class, "numberOfVowels", new Class[]{String.class}, new Object[]{"Vowels"}));
        assertEquals(5, invokeMethod(NumberOfVowels.class, "numberOfVowels", new Class[]{String.class}, new Object[]{"Code and Context"}));
        assertEquals(5, invokeMethod(NumberOfVowels.class, "numberOfVowels", new Class[]{String.class}, new Object[]{"Architecture"}));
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
