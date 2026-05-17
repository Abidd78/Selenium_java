package com.demo_webshop_Testcases;

import org.testng.annotations.Test;

public class Demo_Test_cases1 {

    @Test //(dependsOnMethods = "test5")
    void test1() {
        System.out.println("Test1");
    }

    @Test//(enabled = false)
    void test2() {
        System.out.println("Test2");
    }

    @Test(invocationCount = 3)
    void test3() {
        System.out.println("Test3");
    }

    @Test(timeOut = 5000)
    void test4() {
        System.out.println("Test4");
    }

    @Test
    void test5() {
        System.out.println("Test5");
    }
}
