package com.mtiger.demo_java;

public class ReverseString {

    public String reverse(String input) {
        if (input == null) return null; // defensive check
        return new StringBuilder(input).reverse().toString();
    }
}
