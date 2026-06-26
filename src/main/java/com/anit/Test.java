package com.anit;

import java.util.*;

class Test {
    static int[] values = {1,4,5,9,10,40,50,90,100,400,500,900,1000};
    static String[] symbols = {"I","IV","V","IX","X","XL","L","XC","C","CD","D","CM","M"};
    public static void main(String[] args) {


        List<String> result = intToRoman(Arrays.asList(999,2,455,190));//CCXXXIV

        System.out.println(result);
    }

    private static List<String> intToRoman(List<Integer> i) {
        StringBuilder res = null;
        List<String> r = new ArrayList<>();
        for (Integer a : i) {
            res = new StringBuilder();
            for (int k= values.length-1; k>=0 ;k--){
                while (a>=values[k]){
                    a-=values[k];
                    res.append(symbols[k]);
                }
            }
            r.add(res.toString());
        }
        return r;
    }
}