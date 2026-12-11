/*
 Merge k Sorted Lists
Hard
Topics
premium lock icon
Companies
You are given an array of k linked-lists lists, each linked-list is sorted in ascending order.

Merge all the linked-lists into one sorted linked-list and return it.

 

Example 1:

Input: lists = [[1,4,5],[1,3,4],[2,6]]
Output: [1,1,2,3,4,4,5,6]
Explanation: The linked-lists are:
[
  1->4->5,
  1->3->4,
  2->6
]
merging them into one sorted linked list:
1->1->2->3->4->4->5->6
Example 2:

Input: lists = []
Output: []
Example 3:

Input: lists = [[]]
Output: []
 

Constraints:

k == lists.length
0 <= k <= 104
0 <= lists[i].length <= 500
-104 <= lists[i][j] <= 104
lists[i] is sorted in ascending order.
The sum of lists[i].length will not exceed 104.
*/


import java.util.PriorityQueue;

public class MergeKSortedLists {

    // Linked List Node
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public static ListNode mergeKLists(ListNode[] lists) {

        // Create Min Heap
        PriorityQueue<ListNode> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));

        // Add first node of every list
        for (int i = 0; i < lists.length; i++) {

            if (lists[i] != null) {
                pq.add(lists[i]);
            }
        }

        // Dummy node for result
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        // Process heap until empty
        while (!pq.isEmpty()) {

            // Remove smallest node
            ListNode smallest = pq.poll();

            // Add it to merged list
            current.next = smallest;
            current = current.next;

            // Add next node of the same list
            if (smallest.next != null) {
                pq.add(smallest.next);
            }
        }

        current.next = null;

        return dummy.next;
    }

    // Print Linked List
    public static void printList(ListNode head) {

        while (head != null) {
            System.out.print(head.val);

            if (head.next != null) {
                System.out.print(" -> ");
            }

            head = head.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        // First sorted list: 1 -> 4 -> 5
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(4);
        list1.next.next = new ListNode(5);

        // Second sorted list: 1 -> 3 -> 4
        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(3);
        list2.next.next = new ListNode(4);

        // Third sorted list: 2 -> 6
        ListNode list3 = new ListNode(2);
        list3.next = new ListNode(6);

        // Store all lists in an array
        ListNode[] lists = {list1, list2, list3};

        // Merge all lists
        ListNode result = mergeKLists(lists);

        System.out.println("Merged Sorted List:");
        printList(result);
    }
}
