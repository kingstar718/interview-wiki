/**
 * LeetCode 50: Pow(x, n) (实现 pow(x, n))
 * https://leetcode.cn/problems/powx-n/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 14/18·CodeTop 频次 89）
 *
 * <p>■ 题目描述
 *   实现 pow(x, n)：计算 x 的 n 次幂（不许用库函数 Math.pow）。
 *   n 可为**负数**（结果 = 1/pow(x,-n)）。
 *
 * <p>■ 输入输出（约束）
 *   输入：double x（-100.0 ≤ x ≤ 100.0）、int n（-2^31 ≤ n ≤ 2^31-1）
 *   输出：double（误差 1e-4 内）
 *   **陷阱：n = -2^31 时 -n 溢出 int**（INT_MIN 取负还是 INT_MIN）——必须换 long 处理
 *
 * <p>■ 示例逐条
 * <pre>
 * x=2.0, n=10 → 1024.0
 * x=2.1, n=3 → 9.261
 * x=2.0, n=-2 → 0.25
 * x=1.0, n=-2^31 → 1.0（long 溢出陷阱：-n 直接写会爆）
 * x=0.00001, n=2^31-1 → 0.0（下溢——double 存得住）
 * x=-1.0, n=3 → -1.0（负底数奇次幂）
 * x=-1.0, n=-2^31 → 1.0（负底数偶次幂 = 1；-2^31 是偶数）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★·字节/微软）
 * <p>【标签】数学 · 递归 · 分治
 * <p>【题型】快速幂（分治/迭代两形态）：
 * <p>　　x^n = (x^(n/2))^2 或 x*(x^(n/2))^2（奇次幂多乘一个 x）
 * <p>【考点】**INT_MIN 取负溢出**（必须先转 long）；递归减半 vs 二进制位迭代；
 * <p>　　　　n=0 边界；负指数 = 1/正指数幂
 * <p>【关联】P69（整数平方根——同族数学）；P415（竖式）；P295（刚练的 Hard）
 *
 * <p>LCS 签名：myPow(double x, int n)。
 */
public class P50Pow {

    /** 你的实现（递归形态：负指数不取负直接带负 n 进 quickPow——截断除法保终止，
     *  quickPow 返回 x^|n|，入口取倒数；规避 INT_MIN 取负溢出的另一条路）。 */
    public double myPow(double x, int n) {
        long e = n;
        if (e < 0) {
            return 1.0 / quickPow(x, e);
        }
        return quickPow(x, e);
    }

    private double quickPow(double x, long n) {
        if (n == 0) return 1.0;
        double half = quickPow(x, n /2);
        if (n % 2 == 0) {
            return half * half;
        } else {
            return half * half * x;
        }
    }

    public static void main(String[] args) {
        P50Pow solver = new P50Pow();

        run(solver, 2.0, 10, "官方例1 → 1024");
        run(solver, 2.1, 3, "官方例2 → 9.261");
        run(solver, 2.0, -2, "负指数 → 0.25");
        run(solver, 1.0, Integer.MIN_VALUE, "INT_MIN 溢出陷阱 → 1.0");
        run(solver, -1.0, 3, "负底奇幂 → -1.0");
        run(solver, -1.0, Integer.MIN_VALUE, "负底偶幂 → 1.0");
        run(solver, 2.0, 0, "零次幂 → 1.0");
        run(solver, 0.00001, Integer.MAX_VALUE, "微小底大幂 → ≈0");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：循环连乘 O(n)（小指数用例可靠；INT_MIN 跳过暴力用 1.0 口径）。 */
    private static double bruteForce(double x, int n) {
        if (n == 0) return 1.0;
        long e = n;
        boolean neg = e < 0;
        if (neg) e = -e;
        double r = 1.0;
        for (long i = 0; i < e; i++) r *= x;
        return neg ? 1.0 / r : r;
    }

    private static void run(P50Pow solver, double x, int n, String label) {
        try {
            double want, got;
            if (Math.abs(n) > 1000) {
                // 大指数跳过 O(n) 暴力（等太久），用解析口径核对
                want = label.contains("1.0") ? 1.0 : 0.0;
                got = solver.myPow(x, n);
            } else {
                want = bruteForce(x, n);
                got = solver.myPow(x, n);
            }
            boolean ok = Math.abs(want - got) < 1e-4;

            System.out.printf("[%s] %-24s | 参考=%.6f 实得=%.6f%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-24s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-24s | 异常: %s%n", label, e);
        }
    }
}
