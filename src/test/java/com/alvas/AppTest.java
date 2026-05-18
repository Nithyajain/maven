
package com.alvas;

import junit.framework.TestCase;

/**
 * Unit test for App factorial.
 */
public class AppTest extends TestCase {

    public void testFactorial() {
        App app = new App();
        int result = app.factorial(5);

        System.out.println("Running test: factorial of 5 = " + result);

        assertEquals(120, result);
    }
}