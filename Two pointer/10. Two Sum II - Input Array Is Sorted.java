// 167 https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/description/
class Solution 
{
    public int[] twoSum(int[] numbers, int target) 
    {
        int i = 0;
        int j = numbers.length-1;
        
        int sum = 0;

        while (i < j)
        {
            sum = numbers[i] + numbers[j];
            if (sum < target) i++ ;
            if (sum > target) j-- ;
            if (sum == target) return new int[] {i+1 , j+1}; // for 1-indexed array
        }
        return new int[] {-1, -1};
    }
}

// T: O(n)
// S: O(1)