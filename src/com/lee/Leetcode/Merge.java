package com.lee.Leetcode;

public class Merge {
    public static void main(String[] args) {
        ListNode listnode = new ListNode(5);
        System.out.print(listnode);

    }


}


class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) {
        this.val = val;
    }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        int sum = list1.val + list2.val;
        ListNode listnode = new ListNode(sum);

        System.out.print(sum);
        return listnode;
    }
}