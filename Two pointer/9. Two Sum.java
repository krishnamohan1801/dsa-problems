// 1 https://leetcode.com/problems/two-sum/description/

// Approach: Brute Force using Nested Loops

import java.util.*;

class Solution 
{
    public int[] twoSum(int[] nums, int target) 
    {
        int arr[] = new int[2];
        for (int i = 0; i < nums.length; i++)
        {
            for (int j = i + 1; j < nums.length; j++)
            {
                int sum = nums[i] + nums[j] ;
                if (sum == target)
                {
                    arr[0] = i;
                    arr[1] = j;
                    return arr;
                }
            }
        }
        return null;
    }
}

// T: O(n²)
// S: O(1)



//-----------------------------------------------------------------
// Approach: using HashMap
class Solution2 
{
    public int[] twoSum(int[] nums, int target) 
    {
        Map<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++)
        {
            int secondvalue = target - nums[i];

            if (map.containsKey(secondvalue))
            {
                return new int[] {i, map.get(secondvalue)};
            }
            map.put(nums[i] , i);
        }
        return null; // or return new int[] {-1, -1};
    }
}

// T: O(n)
// S: O(n)

