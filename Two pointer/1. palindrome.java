class Palindrome {
    public void isPalindrome(String s )
    {
        int i = 0;
        int j = s.length()-1;

        while ( i < j )
        {
            if (s.charAt(i) != s.charAt(j) ) 
            {
                System.out.println("not palindrome");
            }

            i++ ;
            j-- ;
        }
        System.out.println("palindrome");
    }
}

/* 
- Time Complexity: O(n) — We traverse half the string.
- Space Complexity: O(1) — No extra data structure.
*/


//--------------------------------------------------------------------------------------------------------------------------
// Palindrome using char array
/*
class Solution 
{
    public boolean isPalindrome(String s) 
    {

        char[] arr = s.toCharArray();

        int i = 0;
        int j = arr.length - 1;

        while (i < j) 
        {

            if (arr[i] != arr[j]) 
            {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }
}

*/


/*
char[] arr = s.toCharArray();  // String to char array

arr.length;                    // Array length

arr[i];                      // Access character

- Time: O(n)
- Auxiliary Space: O(n) for the character array.
*/