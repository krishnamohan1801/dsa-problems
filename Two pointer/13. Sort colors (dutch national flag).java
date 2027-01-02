// 75 https://leetcode.com/problems/sort-colors/description/


// brute force approach
/*
class Solution 
{
    public void sortColors(int[] nums) 
    {
        
        int c0 = 0, c1 = 0, c2 = 0;

        for( int i = 0; i < nums.length; i++)
        {
            if (nums[i] == 0) 
            {
                c0++;
            }
            else if (nums[i] == 1) 
            {
                c1++;
            }
            else 
            { 
                c2++;
            }
        }

        for( int i = 0; i < nums.length; i++)
        {
            if (c0 > 0)
            {
               nums[i] = 0;
               c0--;
            }
            else if (c1 > 0)
            {
               nums[i] = 1;
               c1--; 
            }
            else
            {
               nums[i] = 2;
               c2--; 
            }
        }
        System.out.println(Arrays.toString(nums));

    }
}
*/

class Solution 
{
    public static void swap(int[] arr, int i, int j) 
    {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public void sortColors(int[] nums) 
    {
        int start = 0;
        int mid = 0;
        int end = nums.length-1;

        while (mid <= end)
        {
                if(nums[mid] == 0) 
                {
                    swap(nums, start, mid);
                    start++; 
                    mid++;
                }
                else if(nums[mid] == 1) 
                {
                    mid++;
                }
                else  //nums[mid] == 2
                {
                    swap(nums, mid, end); 
                    end--;
                } 
        }
    }
}

// T: O(n)
// S: O(1)

