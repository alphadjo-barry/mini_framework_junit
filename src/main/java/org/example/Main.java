package org.example;

import java.lang.reflect.InvocationTargetException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {

        TestInspectorAndExecutor.testInspectorAndExecutor(CalculatorTest.class);
    }
}
