package org.example.tests;
import static org.assertj.core.api.Assertions.*;

import org.example.annotations.Always;

import org.example.annotations.Mytest;

public class CalculatorTest {

    @Always
    public void setUp(){
        System.out.println("Setting up test");
    }

    @Mytest(operand1 = 10, operand2 = 5)
    public void testAdd(int operand1, int operand2){
         int result = operand1 + operand2;
        assertThat(operand1 + operand2).isEqualTo(result);
        System.out.println(operand1+ " + " + operand2 + " = " + (operand1 + operand2));
    }

    @Mytest(operand1 = 4, operand2 = 9)
    public void testSub(int operand1, int operand2){
         int result = operand1 - operand2;
         assertThat(operand1 - operand2).isEqualTo(result);
         System.out.println(operand1+" - " +operand2+" = " +(operand1 - operand2));
    }

    @Mytest(operand1 = 3, operand2 = 19)
    public void testMultiply(int operand1, int operand2){
         int result = operand1 * operand2;
         assertThat(operand1 * operand2).isEqualTo(result);
         System.out.println(operand1+" * " +operand2+" = " +(operand1 * operand2));
    }

    @Mytest(operand1 = 10, operand2 = 0)
    public void testDivide(int operand1, int operand2){

         assertThat(operand2).isNotZero().describedAs("operand2 must be not zero");

         float result = (float) operand1 / operand2;
         assertThat(operand1 / operand2).isEqualTo(result);
        System.out.println(operand1+" / " +operand2+" is " +(operand1 / operand2));
    }

}
