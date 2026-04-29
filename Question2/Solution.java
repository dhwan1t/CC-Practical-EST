package Uni.CC_PracticalEST.Question2;

import java.util.Arrays;

class Solution {
    public static boolean helper(int sum, int[] arr, int i, int[][] dp){
        if(sum == 0 ) return true;
        if(sum < 0) return false;
        if(i >= arr.length) return false;
        if(dp[i][sum] != -1) return dp[i][sum] == 1;

        boolean take = helper(sum, arr, i+1, dp);
        boolean skip = helper(sum-arr[i], arr, i+1, dp);
        dp[i][sum] = (take | skip == true) ?1:0;
        return take | skip;
    }

    public static Boolean isSubsetSum(int arr[], int sum) {
        int[][] dp = new int[arr.length+1][sum+1];
        for(int[] i : dp){
            Arrays.fill(i, -1);
        }
        return helper(sum, arr, 0, dp);
    }

    public static void main(String[] args) {
        int[] arr = {3, 34, 4, 12, 5, 2};
        int sum = 9;
        isSubsetSum(arr, sum);
    }
}