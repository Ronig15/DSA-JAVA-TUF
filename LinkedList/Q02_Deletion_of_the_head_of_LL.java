//
//        Intuition:
//        Deleting the head node of a linked list involves changing the head pointer to point to the next node.
//        This makes the second node the new head of the list, effectively removing the original head node.


//        Approach:
//        Set a temporary pointer to the current head of the linked list and update the head to point to the next node,
//        effectively skipping the original head node. The original head node is now disconnected and can be deleted
//        to free up memory. Note that in languages with automatic garbage collection like Java, Python, and JavaScript,
//        manual deletion is not needed. Return the new head of the linked list, which is now the original second node.

//        Edge Cases:
//        If the input linked list is empty, we return null.
//        If there is only one node in the list, we return null after deleting that node.

package LinkedList;

import java.util.Scanner;

class ListNode1{
    public int data;
    public ListNode1 next;
    ListNode1(){
        this.data = 0;
        this.next = null;
    }
    ListNode1(int x){
        this.data = x;
        this.next = null;
    }
    ListNode1(int x, ListNode1 next){
        this.data = x;
        this.next = next;
    }
}


class Solution1 {
    public ListNode1 deleteHead(ListNode1 head) {
        //your code goes here
        if(head==null) return head;
        head = head.next;
        return head;
    }
}
public class Q02_Deletion_of_the_head_of_LL {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ListNode1 head = null;
        ListNode1 trav = null;
        for(int i = 0;i<n;i++){
            int x = sc.nextInt();
            ListNode1 newNode = new ListNode1(x);
            if(head == null){
                head = newNode;
                trav = head;
            }else{
                trav.next = newNode;
                trav = trav.next;
            }
        }
        Solution1 solution = new Solution1();
        ListNode1 result = solution.deleteHead(head);

        System.out.println("Linked List Values:");
        while(result != null){
            System.out.print(result.data +" ");
            result = result.next;
        }
        System.out.println();
    }
}