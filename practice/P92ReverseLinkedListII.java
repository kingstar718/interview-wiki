/**
 * LeetCode 92: 反转链表 II (Reverse Linked List II)
 * https://leetcode.cn/problems/reverse-linked-list-ii/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 1/18·CodeTop 频次 273）
 *
 * <p>■ 题目描述
 *   给单链表头节点 head 和两个整数 left、right（left ≤ right），
 *   反转链表中**第 left 到第 right 个节点**（1 起计数）的部分，返回反转后的链表。
 *   只能改指针（不许改值），一次遍历完成（进阶要求 O(n)）。
 *
 * <p>■ 输入输出（约束）
 *   输入：ListNode head（节点数 [1, 500]）；1 ≤ left ≤ right ≤ n
 *   输出：ListNode
 *
 * <p>■ 示例逐条
 * <pre>
 * [1,2,3,4,5], left=2, right=4 → [1,4,3,2,5]
 * [5], left=1, right=1 → [5]
 * [1,2,3,4,5], left=1, right=5 → [5,4,3,2,1]（整链=206）
 * [1,2,3], left=1, right=2 → [2,1,3]（含头节点）
 * [3,5], left=1, right=2 → [5,3]
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★★·字节/腾讯）
 * <p>【标签】链表
 * <p>【题型】区间反转（206+25 的合体应用——四个接缝指针）：
 * <p>　　dummy + 前驱 prevNode 定位到 left 前一个；
 * <p>　　206 的 reverse(start,end) 复用；接缝：prevNode.next=新区头、旧头.next=后继
 * <p>【考点】四指针接缝（prevNode/sectionHead/sectionTail/nextNode）；
 * <p>　　　　dummy 头哨兵（left=1 时前驱不存在）；一次遍历定位
 * <p>【关联】P25（区间反转直接复用——先探 k 个再翻的同族）；P206（主料）；
 * <p>　　　　P21/146（dummy 三件套）
 *
 * <p>LCS 签名：reverseBetween(ListNode head, int left, int right)。
 */
import java.util.ArrayList;
import java.util.List;

public class P92ReverseLinkedListII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /** 你的实现（四指针接缝：dummy 定位前驱→计步反转→旧头接后继/前驱接新头）。 */
    public ListNode reverseBetween(ListNode head, int left, int right) {

        ListNode dummy = new ListNode(0, head);
        ListNode prevzNode = dummy;
        for (int i = 0; i < left - 1; i++) {
            prevzNode = prevzNode.next;
        }
        ListNode head2 = prevzNode.next;
        ListNode start = head2;
        int step = right - left + 1;
        ListNode prev = null, cur = start;
        while (step > 0) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
            step--;
        }
        start.next = cur;
        prevzNode.next = prev;
        return dummy.next;
    }

    public static void main(String[] args) {
        P92ReverseLinkedListII solver = new P92ReverseLinkedListII();

        run(solver, of(1, 2, 3, 4, 5), 2, 4, "官方例1 [1,4,3,2,5]");
        run(solver, of(5), 1, 1, "单节点 → [5]");
        run(solver, of(1, 2, 3, 4, 5), 1, 5, "整链反转 → [5,4,3,2,1]");
        run(solver, of(1, 2, 3), 1, 2, "含头反转 → [2,1,3]");
        run(solver, of(3, 5), 1, 2, "两节点全翻 → [5,3]");
        run(solver, of(1, 2, 3, 4, 5), 4, 5, "尾部反转 → [1,2,3,5,4]");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    private static ListNode of(int... vals) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : vals) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    /** 独立暴力参考：转数组→区间 reverse→串回（机制独立）。 */
    private static ListNode bruteForce(ListNode head, int left, int right) {
        List<Integer> vals = new java.util.ArrayList<>();
        for (ListNode p = head; p != null; p = p.next) vals.add(p.val);
        for (int l = left - 1, r = right - 1; l < r; l++, r--) {
            int t = vals.get(l); vals.set(l, vals.get(r)); vals.set(r, t);
        }
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : vals) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    private static String show(ListNode n) {
        StringBuilder sb = new StringBuilder("[");
        for (; n != null; n = n.next) sb.append(n.val).append(n.next != null ? "," : "");
        return sb.append("]").toString();
    }

    private static void run(P92ReverseLinkedListII solver, ListNode head, int left, int right, String label) {
        try {
            ListNode want = bruteForce(head, left, right);   // 参考先算
            ListNode got = solver.reverseBetween(head, left, right);
            boolean ok = show(want).equals(show(got));

            System.out.printf("[%s] %-22s | 参考=%s 实得=%s%n",
                    ok ? "PASS" : "FAIL", label, show(want), show(got));
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-22s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-22s | 异常: %s%n", label, e);
        }
    }
}
