/*
Reverse Linked List
Easy
Linked List

Problem
Given the head of a singly linked list, reverse the list and return the reversed list.
Example 1
Input: head = [1,2,3,4,5]

Output: [5,4,3,2,1]


Example 2
Input: head = [1,2]

Output: [2,1]


Example 3
Input: head = []

Output: []


Constraints
- The number of nodes in the list is between 0 and 5000.
- -5000 <= Node.val <= 5000
Hint
Use three pointers:
- prev – initially null
- current – initially head
- next – temporarily stores the next node
*/
public class ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode current = head;

        while (current != null) {

            ListNode next = current.next;

            current.next = prev;

            prev = current;
            current = next;
        }

        return prev;
    }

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

        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        System.out.print("Original List: ");
        printList(head);

        head = reverseList(head);

        System.out.print("Reversed List: ");
        printList(head);
    }
}
