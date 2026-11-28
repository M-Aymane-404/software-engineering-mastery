package com.chat;

public class Main {

    public static void main(String[] args) {


        try {
            BinaryToolkit.getBit(10, -1);
            System.out.println("FAIL : getBit");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS : getBit");
        }

        try {
            BinaryToolkit.setBit(10, 32);
            System.out.println("FAIL : setBit");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS : setBit");
        }

        try {
            BinaryToolkit.clearBit(10, 100);
            System.out.println("FAIL : clearBit");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS : clearBit");
        }

        try {
            BinaryToolkit.toggleBit(10, -5);
            System.out.println("FAIL : toggleBit");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS : toggleBit");
        }
    }
}