import java.util.Arrays;

/**
 * LeetCode 26: 删除有序数组中的重复项 (Remove Duplicates from Sorted Array)
 * https://leetcode.cn/problems/remove-duplicates-from-sorted-array/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（二刷大盘筛·数组与字符串 2/8）
 *
 * <p>■ 题目描述
 *   给**非严格递增**数组 nums，**原地**删除重复元素，使每个元素只出现一次，
 *   返回新长度 k。需把前 k 个位置填成去重后的结果（相对顺序保持一致）；
 *   要求 O(1) 额外空间，不得使用额外数组。
 *
 * <p>■ 输入输出（约束）
 *   输入：int[] nums（0 ≤ len ≤ 3*10^4；-10^4 ≤ val ≤ 10^4，非递减）
 *   输出：int k（新长度）—— 判定时只校验 nums[0..k-1] 与前 k 个内容
 *
 * <p>■ 示例逐条
 * <pre>
 * [1,1,2] → k=2，前 2 个为 [1,2]
 * [0,0,1,1,1,2,2,3,3,4] → k=5，前 5 个为 [0,1,2,3,4]
 * [] → k=0
 * [1] → k=1（单元素）
 * [1,1,1] → k=1（全同）
 * [1,2,3] → k=3（无重复，原样）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Easy（页频 ★★★·热身）
 * <p>【标签】数组 · 双指针 · 原地读写
 * <p>【关联】P27（移除元素——同一套读写指针）；P283（移动零）
 *
 * <p>LCS 签名：removeDuplicates(int[] nums)。
 */
public class P26RemoveDuplicatesFromSortedArray {

    // TODO: 实现 26（二刷重做位——原实现见 git 历史）
    public int removeDuplicates(int[] nums) {
        throw new UnsupportedOperationException("TODO: 待实现");
    }

    public static void main(String[] args) {
        P26RemoveDuplicatesFromSortedArray solver = new P26RemoveDuplicatesFromSortedArray();

        run(solver, new int[]{1, 1, 2}, "官方例1 → k=2 [1,2]");
        run(solver, new int[]{0,0,1,1,1,2,2,3,3,4}, "官方例2 → k=5");
        run(solver, new int[]{}, "空数组 → k=0");
        run(solver, new int[]{1}, "单元素 → k=1");
        run(solver, new int[]{1, 1, 1}, "全同 → k=1");
        run(solver, new int[]{1, 2, 3}, "无重复 → k=3");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：TreeSet 去重后写回前段（机制独立，O(n log n) 但答案口径一致）。 */
    private static int bruteForce(int[] nums) {
        if (nums.length == 0) return 0;
        java.util.TreeSet<Integer> set = new java.util.TreeSet<>();
        for (int v : nums) set.add(v);
        int k = 0;
        for (int v : set) nums[k++] = v;
        return k;
    }

    private static void run(P26RemoveDuplicatesFromSortedArray solver, int[] nums, String label) {
        try {
            int[] wantArr = nums.clone();
            int want = bruteForce(wantArr);                     // 参考先算
            int[] got = nums.clone();
            int k = solver.removeDuplicates(got);

            boolean ok = k == want
                    && Arrays.equals(Arrays.copyOf(got, k), Arrays.copyOf(wantArr, want));

            System.out.printf("[%s] %-24s | 参考 k=%d 实得 k=%d%n",
                    ok ? "PASS" : "FAIL", label, want, k);
            if (!ok) {
                System.out.printf("       参考前k=%s 实得前k=%s%n",
                        Arrays.toString(Arrays.copyOf(wantArr, want)),
                        Arrays.toString(Arrays.copyOf(got, Math.min(k, got.length))));
            }
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-24s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-24s | 异常: %s%n", label, e);
        }
    }
}
