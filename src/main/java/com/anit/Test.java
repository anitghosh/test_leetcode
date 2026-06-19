package com.anit;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

class Test {
    public static void main(String[] args) {
        String word = "ABCSaafdseef";//-->BCSfdsf-->fsdfSCB
        StringBuilder result = new StringBuilder();
        Set<Character> vowels = new HashSet<>();
        vowels.addAll(new ArrayList<>(Arrays.asList('A','E','I','O','U','a','e','i','o','u')));
        for(char c : word.toCharArray()){
            if(!vowels.contains(c)){
                result.append(c);
            }
        }
        String res = result.reverse().toString();
        System.out.println(Character.isLetterOrDigit(')'););

    }
}