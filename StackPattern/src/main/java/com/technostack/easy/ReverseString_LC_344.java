package com.technostack.easy;

import java.util.Stack;

public class ReverseString_LC_344 {
    public static void main(String[] args) {
        String s = "Bikash";
        char[] ch = s.toCharArray();
        reverseStringUsingStack(ch); // it is taking argument as char[]  character Array

        System.out.println("================================");

       String value =  reverseStringusongStack_StringArgument(s);
        System.out.println(" "+value);

    }

    private static void reverseStringUsingStack(char[] charArray) {

        //implementing stack
        Stack<Character> stackChar = new Stack<>();

        for(int i = 0;i< charArray.length; i++){
            stackChar.push(charArray[i]);
        }

        int idx = 0;
        while(!stackChar.isEmpty()){
            Character element = stackChar.peek();
            charArray[idx] = element;
            stackChar.pop();
            idx++;
        }
    }

    private static String reverseStringusongStack_StringArgument(String val){

        Stack<Character>  st = new Stack<Character>();

        StringBuilder sb = new StringBuilder();

        for(int i = 0;i<val.length();i++){
            st.push(val.charAt(i));
        }


        while(!st.isEmpty()){
            Character popElement = st.pop();
            sb.append(popElement);
        }
        return sb.toString();
    }
}
