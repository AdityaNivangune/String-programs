/*
    Longest Common Prefix using Sorting

    Given an array of strings arr[], the task is to return the longest common prefix among each and 
    every strings present in the array. If there’s no prefix common in all the strings, return “”.

    Examples:

    Input: arr[] = [“apple”, “ape”, “april”]
    Output : “ap”
    Explanation: “ap” is the longest common prefix in all the given strings: “apple”, “ape” and “april”.

    Input: arr[] = [“hello”, “world”]
    Output: “”
    Explanation: There’s no common prefix in the given strings.
*/

import java.util.Arrays;

class Solution {
    
    static String longestCommonPrefix(String[] arr) {
        Arrays.sort(arr);

        String first = arr[0];
        String last = arr[arr.length-1];

        int minLength = Math.min(first.length(), last.length());
        
        int i = 0;

        while(i < minLength && first.charAt(i) == last.charAt(i)) {
                i++;
        }

        return first.substring(0, i);
    }
    
    public static void main(String[] args){
        String[] arr = { "apple", "ape", "april" };
        System.out.println(longestCommonPrefix(arr));
    }
}
