class Solution {
    public int maxArea(int[] height) {
        int max=0;
        int left=0;
        int right=height.length-1;
        while(left<right){
            
            int t=right-left;
            if(height[left]>height[right]){
                t=t*height[right];
                right--;;

            }
            else{
                t=t*height[left];
                left++;
            }
            
            if(t>max){
                max=t;
            }
        }
        return max;
        
    }
}