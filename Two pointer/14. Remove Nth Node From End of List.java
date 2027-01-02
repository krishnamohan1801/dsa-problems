// 19 https://leetcode.com/problems/remove-nth-node-from-end-of-list/description/


// Definition for singly-linked list.
class ListNode
{
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution 
{
    public ListNode removeNthFromEnd(ListNode head, int n) 
    {
        int count = 0;
        ListNode temp ;
        temp = head;

        while (temp != null)
        {
            temp = temp.next;
            count++;
        }
        
        // If head itself needs to be deleted
        if (count == n) 
        {
            return head.next;
        }

        temp = head;

        for(int i = 1; i < (count-n); i++)
        {
            temp = temp.next;
        }

        temp.next= temp.next.next;

        return head;
    }
}


//------------------------------------------------------------------------------------------------------------------------------
/*
approach 2

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        int len = 0;
        ListNode l = head;

        while (l != null) {
            len++;
            l = l.next;
        }

        int d = len - n + 1;

        ListNode prev = dummy;
        ListNode curr = head;

        int i = 0;

        while (i < d - 1) {
            curr = curr.next;
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;

        return dummy.next;
    }
}
*/

//------------------------------------------------------------------------------------------------------------------------------
/*
// approach 3
// Two pointers (fast and slow)

class Solution 
{
    public ListNode removeNthFromEnd(ListNode head, int n) 
    {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode curr = head;
        int jumps = 0;

        // Move curr pointer n steps ahead
        while (jumps < n && curr != null) {
            curr = curr.next;
            jumps++;
        }

        ListNode prev = dummy;

        // Move both pointers
        while (curr != null) 
        {
            curr = curr.next;
            prev = prev.next;
        }

        // Delete the target node
        prev.next = prev.next.next;

        return dummy.next;
    }
}
*/
//------------------------------------------------------------------------------------------------------------------------------

// T: O(n)
// S: O(1)
