package org.example.tests;

import org.example.annotations.Always;
import org.example.annotations.Mytest;

import java.lang.reflect.Constructor;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TestInspectorAndExecutor {

   public static void testInspectorAndExecutor(Class<?> testClass) throws NoSuchMethodException, NoSuchFieldException, IllegalAccessException, InvocationTargetException, InstantiationException {
      System.out.println("Running test by java reflection...");
      Method[] methods = testClass.getDeclaredMethods();

      Constructor<?> constructor = testClass.getDeclaredConstructor();
      Object instanceTest = constructor.newInstance();

         int passed = 0;
         int failed = 0;

         for (Method method : methods) {

            if(method.isAnnotationPresent(Mytest.class)){
               try{

                  TestInspectorAndExecutor.executeAlwaysMethods(instanceTest, methods);

                  Mytest mytest = method.getAnnotation(Mytest.class);

                  if(method.getParameterCount() == 2){
                     method.invoke(instanceTest, mytest.operand1(), mytest.operand2());
                  } else {
                     method.invoke(instanceTest);
                  }

                  passed++;
                  System.out.println("✅ " + method.getName() + " passed");

               }catch (InvocationTargetException | IllegalAccessException e){
                  failed++;
                  System.out.println("❌ " + method.getName() + " failed");
                  System.out.println("Cause: " + e.getCause());
               }
            }

            System.out.println("*********************************");
         }

      System.out.println("Result:");
      System.out.println("Passed: " + passed);
      System.out.println("Failed: " + failed);
   }

   private static void executeAlwaysMethods(Object instance, Method[] methods) throws InvocationTargetException, IllegalAccessException {

      for(Method method: methods){
         if(method.isAnnotationPresent(Always.class)){
            method.setAccessible(true);
            method.invoke(instance);
         }
      }
   }
}