// 680 https://leetcode.com/problems/valid-palindrome-ii/description/

class Solution 
{
    public boolean palindromHelper(int i, int j, String s)
    {
        while(i < j)
        {
            if(s.charAt(i) != s.charAt(j)) 
            {
                return false;
            }
            else
            {
                i++ ;
                j-- ;
            }
        }
        return true;
    }
    public boolean validPalindrome(String s) 
    {
        int i = 0 ;
        int j = s.length() - 1 ;

        while (i < j)
        {
            char left = s.charAt(i),
                 right = s.charAt(j);

            if (left != right)
            {
                return palindromHelper(i+1, j, s) || palindromHelper(i, j-1, s) ;
            }
            else
            {
                i++ ;
                j-- ;
            }
        }
        return true;
    }
}

// T: 0(n), S: 0(1)
// abbxa
//  i
//    j