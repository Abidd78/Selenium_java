package com.demo_webshop_Testcases;

import org.testng.annotations.Test;

public class Demo_Test_cases {
    @Test(priority = 5)//using this priority its totally changed the priority of the test cases in which -ve then zero then +ve
    void Atest1() { // given the name before using the priority to check the default priority and that is alphabetical order
        System.out.println("Test1");
    }

    @Test(priority = 2)
    void Atest2() {
        System.out.println("Test2");
    }

    @Test(priority = 0)
    void Ztest3() {
        System.out.println("Test3");
    }

    @Test(priority = -2)
    void Gtest4() {
        System.out.println("Test4");
    }

    @Test(priority = -3)
    void test5() {
        System.out.println("Test5");
    }

}

