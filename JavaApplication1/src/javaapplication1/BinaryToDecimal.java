/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication1;

/**
 *
 * @author Lenovo
 */
import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        // The binary number to convert
        Scanner s=new Scanner(System.in);
        int i=0;
        String str1="";
        String str[]=new String [3];
        String [] binary = String.parseString("1010101");
        binary=s.next();
        // Convert the binary number to a long
        while(i!=3){
        String [i] str =String.parseString(binary.split("."));
        i++;
        }
        int j=0;
        while (str[j]!=null){
        long decimal = Long.parseLong(str[i], 2);
        str1=decimal+".";
        j++;
        }

        // Print the result
        System.out.println("Binary: " + binary);
        System.out.println("Decimal: " + decimal);
    }
}
