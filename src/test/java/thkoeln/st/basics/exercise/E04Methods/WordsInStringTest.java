package thkoeln.st.basics.exercise.E04Methods;

import org.junit.Test;
import static org.junit.Assert.*;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.Assert.assertEquals;

public class WordsInStringTest {

    @Test
    public void wordsInStringTest() {
        assertEquals(1, invokeMethod(WordsInString.class, "wordsInString", new Class[]{String.class}, new Object[]{"Vowels"}));
        assertEquals(3, invokeMethod(WordsInString.class, "wordsInString", new Class[]{String.class}, new Object[]{"Code and Context"}));
        assertEquals(6, invokeMethod(WordsInString.class, "wordsInString", new Class[]{String.class}, new Object[]{"This   is a very loong sentence "}));
        assertEquals(9, invokeMethod(WordsInString.class, "wordsInString", new Class[]{String.class}, new Object[]{"  This string is    a string which   is very useful   "}));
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
