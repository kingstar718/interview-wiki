/**
 * LeetCode 136: 只出现一次的数字 (Single Number)
 * https://leetcode.cn/problems/single-number/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 15/18·CodeTop 频次 45）
 *
 * <p>■ 题目描述
 *   非空数组，除某个元素只出现**一次**外，其余都出现**两次**。
 *   找出那个只出现一次的元素。
 *   **要求：线性时间 O(n)，常数空间 O(1)**（不许额外哈希表/排序）。
 *
 * <p>■ 输入输出（约束）
 *   输入：int[] nums（1 ≤ len ≤ 3*10^4；-3*10^4 ≤ val ≤ 3*10^4）
 *   输出：int
 *
 * <p>■ 示例逐条
 * <pre>
 * [2,2,1] → 1
 * [4,1,2,1,2] → 4
 * [1] → 1（单元素）
 * [0,0,7] → 7（含 0）
 * [-3,-3,-9] → -9（负数）
 * [5,5,3,3,8,8,9,9,-1] → -1（多对+尾部）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Easy（页频 ★★★★·全厂）
 * <p>【标签】位运算 · 异或
 * <p>【题型】异或消灭律：a^a=0、a^0=a、异或满足交换/结合——
 * <p>　　全数组异或一遍：成对的互相消灭，剩独苗
 * <p>【考点】为什么不能用哈希/排序（题面 O(1) 空间红线）；
 * <p>　　　　异或三律；负数在异或下的正确性（补码按位，天然无符号化）
 * <p>【关联】P137（只出现一次 II——其余三次）；P260（只出现一次 III——两个独苗）
 *
 * <p>LCS 签名：singleNumber(int[] nums)。
 */
public class P136SingleNumber {

    /** 你的实现（异或消灭律：v^=v 归零、成对相消、独苗保留；初值 0 是恒等元）。 */
    public int singleNumber(int[] nums) {
        int v = 0;
        for (int i : nums) {
            v = i ^ v;
        }
        return v;
    }

    public static void main(String[] args) {
        P136SingleNumber solver = new P136SingleNumber();

        run(solver, new int[]{2,2,1}, "官方例1 → 1");
        run(solver, new int[]{4,1,2,1,2}, "官方例2 → 4");
        run(solver, new int[]{1}, "单元素 → 1");
        run(solver, new int[]{0,0,7}, "含零 → 7");
        run(solver, new int[]{-3,-3,-9}, "负数 → -9");
        run(solver, new int[]{5,5,3,3,8,8,9,9,-1}, "多对+尾部 → -1");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：统计每个值出现次数（HashMap，机制独立）。 */
    private static int bruteForce(int[] nums) {
        java.util.Map<Integer, Integer> cnt = new java.util.HashMap<>();
        for (int v : nums) cnt.merge(v, 1, Integer::sum);
        for (java.util.Map.Entry<Integer, Integer> e : cnt.entrySet()) {
            if (e.getValue() == 1) return e.getKey();
        }
        throw new IllegalStateException("无独苗");
    }

    private static void run(P136SingleNumber solver, int[] nums, String label) {
        try {
            int want = bruteForce(nums);
            int got = solver.singleNumber(nums);
            boolean ok = got == want;

            System.out.printf("[%s] %-16s | 参考=%d 实得=%d%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-16s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-16s | 异常: %s%n", label, e);
        }
    }
}
