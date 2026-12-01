/**
 * LeetCode 88: 合并两个有序数组 (Merge Sorted Array)
 * https://leetcode.cn/problems/merge-sorted-array/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 6/18·CodeTop 频次 306）
 *
 * <p>■ 题目描述
 *   两个非递减数组：nums1 长 m+n（**尾部预留了 n 个 0 作空位**，有效部分前 m 个）、
 *   nums2 长 n。把 nums2 合并进 nums1，使其成为**一个非递减数组**。
 *   **不得返回新数组，原地写进 nums1**。
 *
 * <p>■ 输入输出（约束）
 *   输入：int[] nums1（m+n 长，[m, m+n) 是占位 0）、int m；
 *        int[] nums2（n 长）、int n（0 ≤ m,n ≤ 200）
 *   输出：无（原地改 nums1）
 *
 * <p>■ 示例逐条
 * <pre>
 * [1,2,3,0,0,0] m=3, [2,5,6] n=3 → [1,2,2,3,5,6]
 * [1] m=1, [] n=0 → [1]
 * [0] m=0, [1] n=1 → [1]（nums1 全是空位）
 * [4,5,6,0,0,0] m=3, [1,2,3] n=3 → [1,2,3,4,5,6]（nums2 全更小——正向会覆盖！）
 * [2,0] m=1, [1] n=1 → [1,2]
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Easy（页频 ★★★★·字节/微软）
 * <p>【标签】数组 · 双指针 · 排序
 * <p>【题型】逆向双指针（原地归并——正向会覆盖的经典陷阱）：
 * <p>　　从两数组**尾部**往前比，大的放 nums1 尾部空位——不会覆盖未处理元素
 * <p>【考点】为什么必须从后往前（空位在尾部！）；一方耗尽的收尾；
 * <p>　　　　m=0 的边界（nums1 全空位）
 * <p>【关联】P21（归并原型——链表版无占位限制）；P25/92（区间接缝课）
 *
 * <p>LCS 签名：merge(int[] nums1, int m, int[] nums2, int n)。
 */
public class P88MergeSortedArray {

    /** 你的实现（逆向三指针：读1/读2/写尾，正向会覆盖的反向解法；收尾双 while）。 */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int l1 = m - 1;
        int l2 = n - 1;
        int e = nums1.length - 1;
        while (l1 >= 0 && l2 >= 0) {
            if (nums1[l1] > nums2[l2]) {
                nums1[e--] = nums1[l1--];
            } else {
                nums1[e--] = nums2[l2--];
            }
        }
        while (l1 >= 0) {
            nums1[e--] = nums1[l1--];
        }
        while (l2 >= 0) {
            nums1[e--] = nums2[l2--];
        }
    }

    public static void main(String[] args) {
        P88MergeSortedArray solver = new P88MergeSortedArray();

        run(solver, new int[]{1,2,3,0,0,0}, 3, new int[]{2,5,6}, 3, "官方例1 → [1,2,2,3,5,6]");
        run(solver, new int[]{1}, 1, new int[]{}, 0, "n=0 → [1]");
        run(solver, new int[]{0}, 0, new int[]{1}, 1, "m=0 → [1]");
        run(solver, new int[]{4,5,6,0,0,0}, 3, new int[]{1,2,3}, 3, "全小覆盖陷阱 → [1,2,3,4,5,6]");
        run(solver, new int[]{2,0}, 1, new int[]{1}, 1, "两元素 → [1,2]");
        run(solver, new int[]{1,2,4,5,0,0,0}, 4, new int[]{3,3,6}, 3, "混合重复 → [1,2,3,3,4,5,6]");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：复制有效部分→排序→写回（机制独立）。 */
    private static void bruteForce(int[] nums1, int m, int[] nums2, int n) {
        int[] tmp = new int[m + n];
        for (int i = 0; i < m; i++) tmp[i] = nums1[i];
        for (int i = 0; i < n; i++) tmp[m + i] = nums2[i];
        java.util.Arrays.sort(tmp);
        for (int i = 0; i < m + n; i++) nums1[i] = tmp[i];
    }

    private static void run(P88MergeSortedArray solver, int[] nums1, int m, int[] nums2, int n, String label) {
        try {
            int[] want = nums1.clone();
            bruteForce(want, m, nums2, n);          // 参考先算
            int[] got = nums1.clone();
            solver.merge(got, m, nums2, n);
            boolean ok = java.util.Arrays.equals(want, got);

            System.out.printf("[%s] %-22s | 参考=%s 实得=%s%n",
                    ok ? "PASS" : "FAIL", label, java.util.Arrays.toString(want), java.util.Arrays.toString(got));
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-22s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-22s | 异常: %s%n", label, e);
        }
    }
}
