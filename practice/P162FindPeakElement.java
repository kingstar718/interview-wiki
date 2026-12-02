/**
 * LeetCode 162: 寻找峰值 (Find Peak Element)
 * https://leetcode.cn/problems/find-peak-element/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 16/18·CodeTop 频次 137）
 *
 * <p>■ 题目描述
 *   峰值元素：**严格大于**左右相邻值的元素（相邻不相等保证）。
 *   虚拟边界：nums[-1] = nums[n] = -∞（边界永远不高于内部）。
 *   返回**任意一个**峰值的**下标**；要求 **O(log n)**。
 *
 * <p>■ 输入输出（约束）
 *   输入：int[] nums（1 ≤ len ≤ 1000；-2^31 ≤ val ≤ 2^31-1；
 *         nums[i] != nums[i+1] 保证——不会出现平台）
 *   输出：int（任一峰值下标）
 *
 * <p>■ 示例逐条（多答案：对账口径=校验实得下标是否真峰）
 * <pre>
 * [1,2,3,1] → 下标 2（3 是峰；1 也可能对？1<2 不是——只有 2）
 * [1,2,1,3,5,6,4] → 下标 1 或 5（2 和 6 都是峰）
 * [1] → 0（单元素，两边都是 -∞）
 * [1,2] → 1（右端=峰：2 > 左 1 且右是 -∞）
 * [2,1] → 0
 * [3,2,1] → 0（整体下坡——左端是峰）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★·字节/微软）
 * <p>【标签】数组 · 二分查找
 * <p>【题型】二分变体（爬坡判据）：
 * <p>　　nums[mid] &lt; nums[mid+1] → 右侧必有峰（上坡走到底必见下坡或边界）；
 * <p>　　否则左侧必有峰——**每次淘汰一半但保留"必含峰"侧**
 * <p>【考点】为什么不是找最大值（最大值 O(n)，峰值 O(log n)）；
 * <p>　　　　爬坡不变式（mid+1 更高→右半必含峰——论证靠"下坡必见/边界必见"）；
 * <p>　　　　多答案题对账口径：只验实得下标合法性
 * <p>【关联】P704（标准二分）；P85（照镜子——第一道"排除性二分"）；P4（割线二分）
 *
 * <p>LCS 签名：findPeakElement(int[] nums)。
 */
public class P162FindPeakElement {

    /** 你的实现（排除性二分：上坡 l=mid+1/下坡 r=mid；收敛点必是峰——与参考逐字同构）。 */
    public int findPeakElement(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] < nums[mid+1]) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }

    public static void main(String[] args) {
        P162FindPeakElement solver = new P162FindPeakElement();

        run(solver, new int[]{1,2,3,1}, "官方例1 → 下标2");
        run(solver, new int[]{1,2,1,3,5,6,4}, "官方例2 → 下标1或5");
        run(solver, new int[]{1}, "单元素 → 0");
        run(solver, new int[]{1,2}, "上坡双 → 1");
        run(solver, new int[]{2,1}, "下坡双 → 0");
        run(solver, new int[]{3,2,1}, "整体下坡 → 0");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：线性扫描，找第一个 nums[i] &gt; nums[i+1] 的下标（机制独立）。 */
    private static int bruteForce(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) return i;     // 第一处下坡=峰（左边界 -∞ 兜底）
        }
        return nums.length - 1;                       // 全程上坡→右端是峰
    }

    private static void run(P162FindPeakElement solver, int[] nums, String label) {
        try {
            int want = bruteForce(nums);
            int got = solver.findPeakElement(nums);
            // 多答案题对账口径：验实得下标是真峰（>= 邻居、边界外 -∞）
            boolean ok = got >= 0 && got < nums.length
                    && (got == 0 || nums[got] > nums[got - 1])
                    && (got == nums.length - 1 || nums[got] > nums[got + 1]);
            if (ok) {
                System.out.printf("[PASS] %-16s | 参考=%d 实得=%d（均为真峰）%n", label, want, got);
            } else {
                System.out.printf("[FAIL] %-16s | 参考=%d 实得=%d（实得不是真峰！）%n", label, want, got);
            }
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-16s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-16s | 异常: %s%n", label, e);
        }
    }
}
