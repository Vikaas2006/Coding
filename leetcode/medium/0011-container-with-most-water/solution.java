class Solution {
    public int maxArea(int[] height) {
        int area;
        int l=0;
        int n=height.length;
        int r=n-1;
        int max_area=0;
        while(l<r){
            int h=Math.min(height[l],height[r]);
            int w=r-l;
            area=h*w;
             max_area=Math.max(area,max_area);
            if(height[l]<=height[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return max_area;
    }
}