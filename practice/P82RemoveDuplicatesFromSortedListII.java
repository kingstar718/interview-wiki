import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 82: 删除排序链表中的重复元素 II (Remove Duplicates from Sorted List II)
 * https://leetcode.cn/problems/remove-duplicates-from-sorted-list-ii/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 8/18·CodeTop 频次 188）
 *
 * <p>■ 题目描述
 *   给**已排序**链表头 head，删除所有**出现过多次**的节点——
 *   只保留**没有重复出现**的数字（注意：与 83 的区别——83 保留一个，82 连一个都不留）。
 *   返回结果链表头。
 *
 * <p>■ 输入输出（约束）
 *   输入：ListNode head（节点数 [0, 300]；-100 ≤ val ≤ 100，已排序）
 *   输出：ListNode
 *
 * <p>■ 示例逐条
 * <pre>
 * [1,2,3,3,4,4,5] → [1,2,5]（3 和 4 重复，连根删）
 * [1,1,1,2,3] → [2,3]（1 全删——头节点自身被删！）
 * [] → []
 * [1] → [1]
 * [1,1] → []（全删——新头是 null）
 * [1,2,2] → [1]
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★·字节/微软）
 * <p>【标签】链表 · 双指针
 * <p>【题型】哨兵+快慢（83 的加强版——"连根删"导致头节点也可能被删）：
 * <p>　　dummy 哨兵（新头可能不是 head）；cur 站在"上一确定保留节点"上，
 * <p>　　探测 next 侧：next.val==next.next.val 则整段跳过，否则前进
 * <p>【考点】"确定保留" vs "探测"两指针分工；头节点被删（dummy 必须性——203 遇过）；
 * <p>　　　　跳过重复段后 cur.next 重新接线
 * <p>【关联】P203（清除清单——哨兵课）；P83（保留一个版）；P25（区间跳跃）
 *
 * <p>LCS 签名：deleteDuplicates(ListNode head)。
 */
public class P82RemoveDuplicatesFromSortedListII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /** 你的实现（快慢哨兵：fast 站"上一确定保留"，重复段连根跳；slow 变量冗余）。 */
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode slow = dummy, fast = dummy;
        while (fast.next != null && fast.next.next != null) {
            if (fast.next.val == fast.next.next.val) {
                while (fast.next.next != null &&fast.next.val == fast.next.next.val) {
                    fast.next = fast.next.next;
                }
                fast.next = fast.next.next;
            } else {
                fast = fast.next;
            }
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        P82RemoveDuplicatesFromSortedListII solver = new P82RemoveDuplicatesFromSortedListII();

        run(solver, of(1, 2, 3, 3, 4, 4, 5), "官方例1 → [1,2,5]");
        run(solver, of(1, 1, 1, 2, 3), "头节点全删 → [2,3]");
        run(solver, of(), "空链 → []");
        run(solver, of(1), "单节点 → [1]");
        run(solver, of(1, 1), "全删返空 → []");
        run(solver, of(1, 2, 2), "尾删 → [1]");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    private static ListNode of(int... vals) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : vals) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    /** 独立暴力参考：转数组统计次数→重建链表（机制独立）。 */
    private static ListNode bruteForce(ListNode head) {
        List<Integer> vals = new java.util.ArrayList<>();
        for (ListNode p = head; p != null; p = p.next) vals.add(p.val);
        List<Integer> keep = new java.util.ArrayList<>();
        for (int i = 0; i < vals.size(); i++) {
            int cnt = 0;
            for (int j = 0; j < vals.size(); j++) if (vals.get(j).equals(vals.get(i))) cnt++;
            if (cnt == 1) keep.add(vals.get(i));
        }
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : keep) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    private static String show(ListNode n) {
        StringBuilder sb = new StringBuilder("[");
        for (; n != null; n = n.next) sb.append(n.val).append(n.next != null ? "," : "");
        return sb.append("]").toString();
    }

    private static void run(P82RemoveDuplicatesFromSortedListII solver, ListNode head, String label) {
        try {
            ListNode want = bruteForce(head);       // 参考先算（用户实现改链不污染——先算）
            ListNode got = solver.deleteDuplicates(head);
            boolean ok = show(want).equals(show(got));

            System.out.printf("[%s] %-16s | 参考=%s 实得=%s%n",
                    ok ? "PASS" : "FAIL", label, show(want), show(got));
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-16s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-16s | 异常: %s%n", label, e);
        }
    }
}
