/*

Intuition -
Start iterating from the head of the linked list and keep moving to the subsequent node until we reach the end node,
which points to NULL.

Approach -
Initialize a pointer variable let's say temp to store the copy of the original linked list's head because we need to
preserve the original list. Declare a vector data structure let's say answer to store the result.
Keep traversing the linked list and store the value of the present node in the ans vector,
until the next node points to null. Return the ans vector.

*/

package LinkedList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class ListNode{
    public int data;
    public ListNode next;
    ListNode(){
        this.data = 0;
        this.next = null;
    }
    ListNode(int x){
        this.data = x;
        this.next = null;
    }
    ListNode(int x, ListNode next){
        this.data = x;
        this.next = next;
    }
}

class Solution {
    public List<Integer> LLTraversal(ListNode head) {
        //your code goes here
        List<Integer> res = new ArrayList<>();
        ListNode trav = head;
        while(trav != null){
            res.add(trav.data);
            trav = trav.next;
        }
        return res;
    }
}
public class Q01_Traversal_in_LinkedList{
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ListNode head = null;
        ListNode trav = null;
        for(int i = 0;i<n;i++){
            int x = sc.nextInt();
            ListNode newNode = new ListNode(x);
            if(head == null){
                head = newNode;
                trav = head;
            }else{
                trav.next = newNode;
                trav = trav.next;
            }
        }
        Solution solution = new Solution();
        List<Integer> result = solution.LLTraversal(head);
        System.out.println("Linked List Values:");
        for (int val : result) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
