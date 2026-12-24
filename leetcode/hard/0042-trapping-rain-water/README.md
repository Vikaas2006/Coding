# Trapping Rain Water

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given `n` non-negative integers representing an elevation map where the width of each bar is `1`, compute how much water it can trap after raining.

 

Original
Java
 **Example 1:** 

```
Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
Output: 6
Explanation: The above elevation map (black section) is represented by array [0,1,0,2,1,0,1,3,2,1,2,1]. In this case, 6 units of rain water (blue section) are being trapped.

```

 **Example 2:** 

```
Input: height = [4,2,0,3,2,5]
Output: 9

```

 

 **Constraints:** 

- `n == height.length`
- `1 <= n <= 2 * 104`
- `0 <= height[i] <= 105`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.81%)  
**Memory:** 47.3 MB (beats 41.66%)  
**Submitted:** 2026-12-24T09:13:14.986Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/trapping-rain-water/)