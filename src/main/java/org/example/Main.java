package org.example;

import org.example.tests.CalculatorTest;
import org.example.tests.TestInspectorAndExecutor;

import java.lang.reflect.InvocationTargetException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws NoSuchMethodException, NoSuchFieldException, IllegalAccessException, InvocationTargetException, InstantiationException {

        TestInspectorAndExecutor.testInspectorAndExecutor(CalculatorTest.class);
    }
}
