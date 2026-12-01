/**
 * LeetCode 143: 重排链表 (Reorder List)
 * https://leetcode.cn/problems/reorder-list/
 *
 * <p>═════════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 4/18·CodeTop 频次 259）
 *
 * <p>■ 题目描述
 *   给单链表头 head：L₀→L₁→…→Lₙ₋₁，重排为 **L₀→Lₙ→L₁→Lₙ₋₁→L₂→Lₙ₋₂→…**
 *   （前半段正序与后半段逆序交错）。**原地改指针**（不得只改值）。
 *
 * <p>■ 输入输出（约束）
 *   输入：ListNode head（节点数 [1, 5*10^4]）
 *   输出：无（原地）
 *
 * <p>■ 示例逐条
 * <pre>
 * [1,2,3,4] → [1,4,2,3]
 * [1,2,3,4,5] → [1,5,2,4,3]（奇数：中点属于前半段）
 * [1] → [1]
 * [1,2] → [1,2]（已重排完成态）
 * [1,2,3] → [1,3,2]
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★★·字节/腾讯/微软）
 * <p>【标签】链表 · 双指针 · 递归
 * <p>【题型】三件套合体（原地）：
 * <p>　　① 876 找中点（快慢指针，中点归【前半段】）
 * <p>　　② 206 反转后半段（reverse(start,null)）
 * <p>　　③ 21 拼接（双指针交错穿线）
 * <p>【考点】三步各自是旧课、接缝顺序（先断开再各自处理）；
 * <p>　　　　奇偶边界的"中点归前半"约定
 * <p>【关联】P876（找中）；P206（反转）；P25（区间反转）；P92（接缝四指针）
 *
 * <p>LCS 签名：reorderList(ListNode head)。
 */
import java.util.ArrayList;
import java.util.List;

public class P143ReorderList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /** 你的实现（三件套：876 找中归前半→断开反转后半→交错拼接；先存后改纪律）。 */
    public void reorderList(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode second = slow.next;
        slow.next = null;

        ListNode prev = null , cur = second;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }

        ListNode first = head;
        while (prev != null) {
            ListNode n1 = first.next;
            ListNode n2 = prev.next;
            first.next = prev;
            prev.next = n1;
            first = n1;
            prev = n2;
        }
    }

    public static void main(String[] args) {
        P143ReorderList solver = new P143ReorderList();

        run(solver, of(1, 2, 3, 4), "官方例1 → [1,4,2,3]");
        run(solver, of(1, 2, 3, 4, 5), "官方例2 → [1,5,2,4,3]");
        run(solver, of(1), "单节点 → [1]");
        run(solver, of(1, 2), "两节点 → [1,2]");
        run(solver, of(1, 2, 3), "三节点 → [1,3,2]");
        run(solver, of(1, 2, 3, 4, 5, 6), "六节点 → [1,6,2,5,3,4]");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    private static ListNode of(int... vals) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : vals) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    /** 独立暴力参考：转数组→按重排规则串新链（机制独立）。 */
    private static ListNode bruteForce(ListNode head) {
        List<ListNode> nodes = new java.util.ArrayList<>();
        for (ListNode p = head; p != null; p = p.next) nodes.add(p);
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        int i = 0, j = nodes.size() - 1;
        while (i < j) {                       // 正序一个 + 逆序一个，成对收
            cur.next = nodes.get(i++);
            cur = cur.next;
            cur.next = nodes.get(j--);
            cur = cur.next;
        }
        if (i == j) {                         // 奇数长度：正中节点归前半，最后补
            cur.next = nodes.get(i);
            cur = cur.next;
        }
        cur.next = null;
        return dummy.next;
    }

    private static String show(ListNode n) {
        StringBuilder sb = new StringBuilder("[");
        for (int k = 0; n != null && k < 10; n = n.next, k++) sb.append(n.val).append(n.next != null ? "," : "");
        return sb.append("]").toString();
    }

    private static void run(P143ReorderList solver, ListNode head, String label) {
        try {
            ListNode want = bruteForce(copy(head));     // 参考先算（copy 防污染）
            solver.reorderList(head);                    // 原地改用户链
            boolean ok = show(want).equals(show(head));

            System.out.printf("[%s] %-22s | 参考=%s 实得=%s%n",
                    ok ? "PASS" : "FAIL", label, show(want), show(head));
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-22s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-22s | 异常: %s%n", label, e);
        }
    }

    private static ListNode copy(ListNode n) {
        if (n == null) return null;
        return new ListNode(n.val, copy(n.next));
    }
}
