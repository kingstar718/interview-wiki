import java.util.Arrays;

/**
 * LeetCode 27: 移除元素 (Remove Element)
 * https://leetcode.cn/problems/remove-element/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（二刷大盘筛·数组与字符串 3/8）
 *
 * <p>■ 题目描述
 *   给数组 nums 和值 val，**原地**移除所有等于 val 的元素，返回新长度 k。
 *   元素顺序**可以改变**，只需保证前 k 个元素都不等于 val（多余位置无所谓）。
 *   要求 O(1) 额外空间。
 *
 * <p>■ 输入输出（约束）
 *   输入：int[] nums（0 ≤ len ≤ 100）、int val（0 ≤ val ≤ 100）
 *   输出：int k（新长度）—— 判定只看前 k 个元素的多重集
 *
 * <p>■ 示例逐条
 * <pre>
 * nums=[3,2,2,3], val=3 → k=2，前 2 个是 [2,2]
 * nums=[0,1,2,2,3,0,4,2], val=2 → k=5，前 5 个为 {0,0,1,3,4}
 * nums=[1,2,3], val=9 → k=3（无等于 val 的）
 * nums=[4,4,4], val=4 → k=0（全部等于 val）
 * nums=[], val=1 → k=0
 * nums=[1,2,3,1], val=1 → k=2（val 在首尾）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Easy（页频 ★★★·热身）
 * <p>【标签】数组 · 双指针 · 原地读写
 * <p>【关联】P26（原地读写指针——只换判据）；P283（移动零）；P977
 *
 * <p>LCS 签名：removeElement(int[] nums, int val)。
 */
public class P27RemoveElement {

    /** 你的实现（原地读写指针：fast 起点 0、判据 !=val——26 模板换判据直迁；
     *  "怎么这么简单"= 模板已入手的正常体感）。 */
    public int removeElement(int[] nums, int val) {
        int l = nums.length;
        if (l == 0) return 0;
        int slow = 0;
        int fast = 0;
        while (fast < l) {
            if (nums[fast] != val) {
                nums[slow] = nums[fast];
                slow++;
            }
            fast++;
        }
        return slow;
    }

    public static void main(String[] args) {
        P27RemoveElement solver = new P27RemoveElement();

        run(solver, new int[]{3, 2, 2, 3}, 3, "官方例1 → k=2 [2,2]");
        run(solver, new int[]{0, 1, 2, 2, 3, 0, 4, 2}, 2, "官方例2 → k=5 {0,0,1,3,4}");
        run(solver, new int[]{1, 2, 3}, 9, "无等于 val → k=3");
        run(solver, new int[]{4, 4, 4}, 4, "全等于 val → k=0");
        run(solver, new int[]{}, 1, "空数组 → k=0");
        run(solver, new int[]{1, 2, 3, 1}, 1, "val 在首尾 → k=2");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：过滤出所有 ≠val 的值（机制独立）。 */
    private static int[] bruteForce(int[] nums, int val) {
        int cnt = 0;
        for (int v : nums) if (v != val) cnt++;
        int[] out = new int[cnt];
        int i = 0;
        for (int v : nums) if (v != val) out[i++] = v;
        return out;
    }

    private static void run(P27RemoveElement solver, int[] nums, int val, String label) {
        try {
            int[] wantVals = bruteForce(nums, val);              // 参考先算
            int[] got = nums.clone();
            int k = solver.removeElement(got, val);

            // 顺序可改变：比较前 k 个元素的多重集
            int[] gotPrefix = Arrays.copyOf(got, Math.min(k, got.length));
            int[] wantSorted = wantVals.clone();
            int[] gotSorted = gotPrefix.clone();
            Arrays.sort(wantSorted);
            Arrays.sort(gotSorted);
            boolean ok = k == wantVals.length && Arrays.equals(wantSorted, gotSorted);

            System.out.printf("[%s] %-30s | 参考=%d 实得=%d（k）%n",
                    ok ? "PASS" : "FAIL", label, wantVals.length, k);
            if (!ok) {
                System.out.printf("       参考集=%s 实得集=%s%n",
                        Arrays.toString(wantSorted), Arrays.toString(gotSorted));
            }
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-30s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-30s | 异常: %s%n", label, e);
        }
    }
}
