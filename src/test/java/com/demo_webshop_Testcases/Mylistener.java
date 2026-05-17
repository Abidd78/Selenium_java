package com.demo_webshop_Testcases;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class Mylistener implements ITestListener {
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started "+result.getName());
    }
    public void onTestSuccess(ITestResult result) {
        System.out.println(result.getName());
    }
    public void onTestFailure(ITestResult result) {
        System.out.println("TestFailed "+result.getName());
    }

    public  void onTestSkipped(ITestResult result) {
        System.out.println("TestSkipped "+ result.getName());
    }
    }
