# Majority Element

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `nums` of size `n`, return *the majority element*.

The majority element is the element that appears more than `⌊n / 2⌋` times. You may assume that the majority element always exists in the array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,3]
Output: 3

```

 **Example 2:** 

```
Input: nums = [2,2,1,1,1,2,2]
Output: 2

```

 

 **Constraints:** 

- `n == nums.length`
- `1 <= n <= 5 * 104`
- `-109 <= nums[i] <= 109`
- The input is generated such that a majority element will exist in the array.

 

 **Follow-up:** Could you solve the problem in linear time and in `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 15 ms (beats 31.53%)  
**Memory:** 54.6 MB (beats 92.56%)  
**Submitted:** 2027-01-02T08:39:54.234Z  

```java
class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
            
        }
        int maxFreq=0;
        int freq=0;
        int ans=0;
        for(int num:map.keySet()){
            freq=map.get(num);
            if(maxFreq<freq){
                maxFreq=freq;
                ans=num;
            }

        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/majority-element/)