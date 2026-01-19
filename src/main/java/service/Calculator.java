package service;

public class Calculator {
    public int plus(int a, int b) {
        return a+b;
    }

    public int minus(int a,int b) {
        return a-b;
    }

    public int umn(int a, int b) {
        return a*b;
    }

    public int del(int a, int b) {
        if (b==0) {
            throw new ArithmeticException("eRR");
        }
        return a/b;
    }
    //pow
    public double pow(double a, double b) {
        return Math.pow(a, b);
    }
}
