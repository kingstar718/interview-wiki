import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 120: 三角形最小路径和 (Triangle)
 * https://leetcode.cn/problems/triangle/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 18/18 收官·CodeTop 频次 110·Hot100）
 *
 * <p>■ 题目描述
 *   三角形（第 i 行 i+1 个数），从**顶到底**走一条路径，
 *   每步只能走**下一行的相邻位置**（第 i 行第 j 个 → 下一行第 j 或 j+1 个）。
 *   求**最小路径和**。
 *   **进阶要求：O(n) 空间**（n=行数）——只开一行 DP 数组
 *
 * <p>■ 输入输出（约束）
 *   输入：List&lt;List&lt;Integer&gt;&gt; triangle（1 ≤ 行数 ≤ 200；-10^4 ≤ val ≤ 10^4）
 *   输出：int（最小路径和）
 *
 * <p>■ 示例逐条
 * <pre>
 * [[2],[3,4],[6,5,7],[4,1,8,3]] → **11**（2+3+5+1）
 * [[-10]] → **-10**（单行）
 * [[1],[2,3]] → **3**（1+2）
 * [[2],[3,4],[6,5,7]] → **10**（2+3+5）
 * [[1],[-2,-5],[3,6,1],[-1,2,4,-3]] → **-8**（1-5+6-3... 自查：路径 1,-5,6,-3 = -1? 推一遍）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★·字节/微软）
 * <p>【标签】数组 · 动态规划
 * <p>【题型】自底向上 DP（64 最小路径和的三角形版）：
 * <p>　　dp[j] = 三角形[row][j] + min(dp[j], dp[j+1])——从底往上滚动，
 * <p>　　dp 初值=最底行，滚动时从左往右无覆盖问题（j 只依赖 j/j+1 的"旧值"）
 * <p>【考点】为什么自底向上（顶依赖下一行，滚动方向自然）；
 * <p>　　　　O(n) 空间滚动（覆盖方向自查：从左到右扫，dp[j] 旧值=同层左无依赖）；
 * <p>　　　　负数路径照样成立（DP 不剪枝，全路径枚举语义）
 * <p>【关联】P64（网格版直迁）；P53（最大子数组——一维滚动同族）；P931 下降路径
 *
 * <p>LCS 签名：minimumTotal(List&lt;List&lt;Integer&gt;&gt; triangle)。
 */
public class P120Triangle {

    /** 你的实现（自底向上滚动：dp 长度=列数、初值抄底行、从底往顶滚；
     *  初版 dp 压扁成行标量丢列身份——列阻断杀手哨兵实锤后重写）。 */
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.get(triangle.size() - 1).size();
        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = triangle.get(triangle.size() - 1).get(i);
        }

        for (int i = n - 2; i >= 0 ; i--) {
            List<Integer> cur = triangle.get(i);
            for (int j = 0; j < cur.size(); j++) {
                dp[j] = cur.get(j) + Math.min(dp[j], dp[j + 1]);
            }
        }
        return dp[0];
    }

    public static void main(String[] args) {
        P120Triangle solver = new P120Triangle();

        run(solver, List.of(List.of(2), List.of(3,4), List.of(6,5,7), List.of(4,1,8,3)),
                "官方例1 → 11");
        run(solver, List.of(List.of(-10)), "单行 → -10");
        run(solver, List.of(List.of(1), List.of(2,3)), "两层 → 3");
        run(solver, List.of(List.of(2), List.of(3,4), List.of(6,5,7)), "三层 → 10");
        run(solver, List.of(List.of(1), List.of(-2,-5), List.of(3,6,1), List.of(-1,2,4,-3)),
                "含负 → -6");
        run(solver, List.of(List.of(0), List.of(0,0), List.of(0,0,0)), "全零 → 0");
        run(solver, List.of(List.of(1), List.of(2,3), List.of(50,50,1)),
                "列阻断杀手 → 53");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：自顶向下 DFS 枚举全部路径取最小（机制独立，行数小可靠）。 */
    private static int bruteForce(List<List<Integer>> t) {
        return dfs(t, 0, 0);
    }

    private static int dfs(List<List<Integer>> t, int row, int col) {
        if (row == t.size()) return 0;
        return t.get(row).get(col) + Math.min(dfs(t, row + 1, col), dfs(t, row + 1, col + 1));
    }

    private static void run(P120Triangle solver, List<List<Integer>> t, String label) {
        try {
            int want = bruteForce(t);
            int got = solver.minimumTotal(t);
            boolean ok = got == want;

            System.out.printf("[%s] %-12s | 参考=%d 实得=%d%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-12s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-12s | 异常: %s%n", label, e);
        }
    }
}
