
//Solution
//
//        Intuition:
//        Update the linked list by pointing the second-to-last node to null. Iterate through the list until reaching
//        this node, then set its next pointer to null. This will remove the last node from the list. In C++, remember
//        to free the memory occupied by the last node to avoid memory leaks.

//        Approach:
//        Initialize a pointer to the head of the list and iterate to the second-to-last node, which will become the new tail.
//        Free the memory occupied by the last node. In languages with automatic garbage collection
//        (e.g., Java, Python, JavaScript), this step is handled automatically.
//        Set the next pointer of the new tail (second-to-last node) to null to update the linked list.

//        Edge cases:
//        If the input linked list is empty, return null.
//        If there is only one node in the list, delete that node and return null.

package LinkedList;

import java.util.Scanner;

class ListNode3{
    public int data;
    public ListNode3 next;
    ListNode3(){
        this.data = 0;
        this.next = null;
    }
    ListNode3(int x){
        this.data = x;
        this.next = null;
    }
    ListNode3(int x, ListNode3 next){
        this.data = x;
        this.next = next;
    }
}


class Solution3 {
    public ListNode3 deleteTail(ListNode3 head) {
        if(head == null || head.next == null) return null;
        ListNode3 trav = head;
        while(trav.next.next != null){
            trav = trav.next;
        }
        trav.next = null;
        return head;

    }
}
public class Q03_Deletion_of_the_tail_of_Linked_List {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ListNode3 head = null;
        ListNode3 trav = null;
        for(int i = 0;i<n;i++){
            int x = sc.nextInt();
            ListNode3 newNode = new ListNode3(x);
            if(head == null){
                head = newNode;
                trav = head;
            }else{
                trav.next = newNode;
                trav = trav.next;
            }
        }
        Solution3 solution = new Solution3();
        ListNode3 result = solution.deleteTail(head);

        System.out.println("Linked List Values:");
        while(result != null){
            System.out.print(result.data +" ");
            result = result.next;
        }
        System.out.println();
    }
}