package com.PrepInsta100;

import java.util.Scanner;

public class PrepInsta100 {

    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);
        int x = s1.nextInt();
        int y = s1.nextInt();
        int output = HcfOf(x,y);
        System.out.print(output);
    }

    private static int HcfOf(int x, int y) {
        int hcf = 0;
        if(x<y){
            for(int i =1;i<x;i++){
                if(x %i==0 && y%i ==0){
                    hcf =i;
                }
            }
        }
        else{
            for(int i =1;i<y;i++){
                if(x %i==0 && y%i ==0){
                    hcf =i;
                }
        }
    }
        return hcf;
} }
