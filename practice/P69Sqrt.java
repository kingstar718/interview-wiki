/**
 * LeetCode 69: x 的平方根 (Sqrt(x))
 * https://leetcode.cn/problems/sqrtx/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 17/18·CodeTop 频次 85）
 *
 * <p>■ 题目描述
 *   非负整数 x，返回**平方根向下取整**的整数部分。
 *   **不许用内置函数**（Math.pow/pow/sqrt）。
 *
 * <p>■ 输入输出（约束）
 *   输入：int x（0 ≤ x ≤ 2^31-1）
 *   输出：int（floor(sqrt(x))）
 *
 * <p>■ 示例逐条
 * <pre>
 * x=4 → 2
 * x=8 → 2（2.828… 截断 2）
 * x=0 → 0
 * x=1 → 1
 * x=2147483647 → 46340（最大 int——sqrt² 又不溢出的极限：46340²=2147395600 ≤ INT_MAX）
 * x=2147395600 → 46340（恰为完全平方数的极限）
 * x=2 → 1
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Easy（页频 ★★★·字节/微软）
 * <p>【标签】数学 · 二分查找
 * <p>【题型】二分找"最后一个满足 mid*mid ≤ x 的 mid"（答案型二分）：
 * <p>　　long 防 mid*mid 溢出；牛顿迭代（Newton's method）为可选第二实现
 * <p>【考点】mid*mid 溢出（升 long）；下取整口径（最后一格）；
 * <p>　　　　46340 的溢出红线（46341² &gt; INT_MAX）
 * <p>【关联】P50（快速幂——幂与根互逆）；P35（插入位置——搜索区间）；P74（矩阵二分）
 *
 * <p>LCS 签名：mySqrt(int x)。
 */
public class P69Sqrt {

    /** 你的实现（答案型二分：l/r 夹区间、mid 现算探针、ans 记"最后一个满足"；
     *  (long)mid*mid 先升再乘——溢出后才升为时已晚，实测踩坑一次）。 */
    public int mySqrt(int x) {
        int l = 1, r = x;
        int ans = 0;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            long v = (long)mid * mid;
            if (v <= x) {
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        P69Sqrt solver = new P69Sqrt();

        run(solver, 4, "完全平方 → 2");
        run(solver, 8, "非平方截断 → 2");
        run(solver, 0, "零 → 0");
        run(solver, 1, "一 → 1");
        run(solver, 2, "二 → 1");
        run(solver, 2147483647, "INT_MAX → 46340");
        run(solver, 2147395600, "极限完全平方 → 46340");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：从 0 起线性找最后一个 sq ≤ x 的（x 小才可靠，大数用解析口径）。 */
    private static int bruteForce(int x) {
        if (x > 100000) return -1;        // 大数标记：run 里走解析口径
        int i = 0;
        while ((long)(i + 1) * (i + 1) <= x) i++;
        return i;
    }

    private static void run(P69Sqrt solver, int x, String label) {
        try {
            int want, got = solver.mySqrt(x);
            if (x > 100000) {
                // 大数：用（long 升级）双重校验 w*w<=x<(w+1)^2
                long g = got;
                boolean ok = g * g <= x && (g + 1) * (g + 1) > x;
                System.out.printf("[%s] %-20s | 参考口径=平方校验 实得=%d（校验%s）%n",
                        ok ? "PASS" : "FAIL", label, got, ok ? "过" : "炸");
                return;
            }
            want = bruteForce(x);
            boolean ok = got == want;
            System.out.printf("[%s] %-20s | 参考=%d 实得=%d%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-20s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-20s | 异常: %s%n", label, e);
        }
    }
}
