package Uni.CC_PracticalEST.Question1;

public class solution {
    public static int maxArea(int[] height) {
        int i = 0;
        int j = height.length-1;
        int max = Integer.MIN_VALUE;

        while(i < j){
            int h = Math.min(height[i], height[j]);
            int b = j-i;
            max = Math.max(max, h*b);
            if(height[i] < height[j]) i++;
            else j--;
        }
        return max;
    }
    public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }
}
