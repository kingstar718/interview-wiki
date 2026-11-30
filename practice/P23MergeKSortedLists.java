/**
 * LeetCode 23: 合并 K 个升序链表 (Merge k Sorted Lists)
 * https://leetcode.cn/problems/merge-k-sorted-lists/
 *
 * <p>═════════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 2/18·CodeTop 频次 264·Hard）
 *
 * <p>■ 题目描述
 *   给 k 个**升序**链表数组 lists，把所有链表合并成一个升序链表并返回。
 *
 * <p>■ 输入输出（约束）
 *   输入：ListNode[] lists（k == lists.length；0 ≤ k ≤ 10^4；
 *        0 ≤ lists[i].length ≤ 500；总节点数 ≤ 10^4）
 *   输出：ListNode
 *
 * <p>■ 示例逐条
 * <pre>
 * [[1,4,5],[1,3,4],[2,6]] → [1,1,2,3,4,4,5,6]
 * [] → []（k=0）
 * [[]] → []（k=1 但空链）
 * [[1]] → [1]
 * [[],[1]] → [1]
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Hard（页频 ★★★★★·字节/微软）
 * <p>【标签】链表 · 分治 · 堆 · 归并排序
 * <p>【题型】K 路归并（21 两路归并的推广）两流派：
 * <p>　　① 分治：两两归并（21 复用），递归拆半——O(N log k)
 * <p>　　② 小顶堆：k 个头入堆，弹最小接尾、补它的 next——O(N log k)
 * <p>【考点】"逐个归并"O(Nk) 的退化分析（为什么两两分治/堆才是正解）；
 * <p>　　　　堆比较器的节点字段比较（按 val）；dummy 接尾
 * <p>【关联】P21（主料）；P25（同链表 Hard）；P239（单调队列家族）；
 * <p>　　　　P295（双堆——同堆课）
 *
 * <p>LCS 签名：mergeKLists(ListNode[] lists)。
 */
import java.util.ArrayList;
import java.util.List;

public class P23MergeKSortedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /** 你的实现（分治两两归并：区间对半递归，21 两路归并收尾——O(N log k)）。 */
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;
        return mergeRange(lists, 0, lists.length - 1);
    }

    private ListNode mergeRange(ListNode[] lists, int l, int r) {
        if (l == r) return lists[l];
        int mid = (l + r) /2 ;
        return merge(mergeRange(lists, l, mid), mergeRange(lists, mid + 1, r));
    }

    private ListNode merge(ListNode l1, ListNode l2) {
        ListNode res = new ListNode(0);
        ListNode cur = res;
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                cur.next = l1;
                l1 = l1.next;
            } else {
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }
        if (l1 != null) {
            cur.next = l1;
        }
        if (l2 != null) {
            cur.next = l2;
        }
        return res.next;
    }

    public static void main(String[] args) {
        P23MergeKSortedLists solver = new P23MergeKSortedLists();

        run(solver, lists(of(1, 4, 5), of(1, 3, 4), of(2, 6)), "官方例1 → [1,1,2,3,4,4,5,6]");
        run(solver, lists(), "k=0 → []");
        run(solver, lists(of()), "k=1 空链 → []");
        run(solver, lists(of(1)), "单链单点 → [1]");
        run(solver, lists(of(), of(1)), "空链+单链 → [1]");
        run(solver, lists(of(1, 4, 5), of(1, 3, 4), of(2, 6), of(0, 7)), "四链 → [0,1,1,2,3,4,4,5,6,7]");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    private static ListNode of(int... vals) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : vals) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    private static ListNode[] lists(ListNode... ls) { return ls; }

    /** 独立暴力参考：收集全部值→排序→串新链（机制独立）。 */
    private static ListNode bruteForce(ListNode[] lists) {
        List<Integer> all = new java.util.ArrayList<>();
        for (ListNode p : lists) for (ListNode q = p; q != null; q = q.next) all.add(q.val);
        all.sort(null);
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : all) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    private static String show(ListNode n) {
        StringBuilder sb = new StringBuilder("[");
        for (; n != null; n = n.next) sb.append(n.val).append(n.next != null ? "," : "");
        return sb.append("]").toString();
    }

    private static void run(P23MergeKSortedLists solver, ListNode[] lists, String label) {
        try {
            ListNode want = bruteForce(lists);
            ListNode got = solver.mergeKLists(lists);
            boolean ok = show(want).equals(show(got));

            System.out.printf("[%s] %-28s | 参考=%s 实得=%s%n",
                    ok ? "PASS" : "FAIL", label, show(want), show(got));
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-28s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-28s | 异常: %s%n", label, e);
        }
    }
}
