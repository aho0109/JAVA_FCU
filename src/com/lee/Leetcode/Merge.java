package com.lee.Leetcode;

public class Merge {
    public static void main(String[] args) {
        ListNode listnode = new ListNode(5);
        System.out.print(listnode);

    }
}

/**
 * 定義單鏈表的節點。
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) {
        this.val = val;
    }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

// 錯
class Test01 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode ans = new ListNode();
        if (list1 == null) {
            ans = list2;
        }
        if (list2 == null) {
            ans = list1;
        }

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                ans = list1;
                list1 = list1.next;
            } else if (list1.val > list2.val){
                ans = list2;
                list2 = list2.next;
            } else {
                ans = list1;
                list1 = list1.next;
                ans = list2;
                list2 = list2.next;
            }
            ans = ans.next;
        }
        return ans;
    }
}

// 好解答
class Solution00 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode prehead = new ListNode();
        ListNode cur = prehead; // cur當工具人，代理人

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                cur.next = list1;
                list1 = list1.next;
            } else {
                cur.next = list2;
                list2 = list2.next;
            }
            cur = cur.next; // 重點，改變的是cur變數的值，不是prehead的值，prehead繼續爽爽收益
        }
        cur.next = list1 == null ? list2 : list1;
        return prehead.next;
    }
}


class Solution01 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // 如果其中一個鏈表為空，直接返回另一個鏈表
        if (list1 == null) return list2;
        if (list2 == null) return list1;

        // 初始化合併後的鏈表的頭節點
        ListNode head;
        if (list1.val <= list2.val) {
            head = list1;
            list1 = list1.next;
        } else {
            head = list2;
            list2 = list2.next;
        }

        // 使用 head 來追蹤合併後的鏈表
        ListNode current = head;

        // 合併兩個鏈表
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        // 將剩餘的非空鏈表附加到合併後的鏈表末尾
        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        // 返回合併後的鏈表
        return head;
    }
}



