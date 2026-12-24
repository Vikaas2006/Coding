class Solution {
    public int trap(int[] height) {
       int l=0;
       int n=height.length;
       int r=n-1;
       int left_max=height[l];
       int right_max=height[r];
       int water=0;
       while(l<r){
        if(left_max<right_max){
            l++;
            left_max=Math.max(height[l],left_max);
            water+=left_max-height[l];
        }
        else{
            r--;
            right_max=Math.max(height[r],right_max);
            water+=right_max-height[r];
        }
       }
       return water;

    }
}