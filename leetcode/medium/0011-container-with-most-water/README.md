# Container With Most Water

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `height` of length `n`. There are `n` vertical lines drawn such that the two endpoints of the `ith` line are `(i, 0)` and `(i, height[i])`.

Find two lines that together with the x-axis form a container, such that the container contains the most water.

Return *the maximum amount of water a container can store*.

 **Notice** that you may not slant the container.

 

Original
Java
 **Example 1:** 

```
Input: height = [1,8,6,2,5,4,8,3,7]
Output: 49
Explanation: The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, the max area of water (blue section) the container can contain is 49.

```

 **Example 2:** 

```
Input: height = [1,1]
Output: 1

```

 

 **Constraints:** 

- `n == height.length`
- `2 <= n <= 105`
- `0 <= height[i] <= 104`

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 84.96%)  
**Memory:** 77.1 MB (beats 13.04%)  
**Submitted:** 2026-12-24T01:05:41.211Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/container-with-most-water/)