import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 32: 最长有效括号 (Longest Valid Parentheses)
 * https://leetcode.cn/problems/longest-valid-parentheses/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 10/18·CodeTop 频次 152·Hard）
 *
 * <p>■ 题目描述
 *   只含 '(' 和 ')' 的字符串，找出**最长连续有效（格式正确且连续）**括号子串的长度。
 *   注意：有效子串必须**连续**——"()()()" 整体有效长 6；"(()" 最长 2。
 *
 * <p>■ 输入输出（约束）
 *   输入：String s（0 ≤ len ≤ 3*10^4）
 *   输出：int（最长有效括号子串长度）
 *
 * <p>■ 示例逐条
 * <pre>
 * ")()())" → 4（"()()"）
 * "(()" → 2（"()"）
 * "" → 0
 * "()()" → 4（整体）
 * "()(())" → 6（嵌套+拼接都算有效）
 * "(()()" → 4（"()()"——开头的 ( 用不上）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Hard（页频 ★★★★·字节/微软）
 * <p>【标签】字符串 · 栈 · 动态规划 · 双指针
 * <p>【题型】栈存下标（20 有效括号进阶）或 DP 或正反两遍计数：
 * <p>　　A. 栈底放"最后无效位"哨兵下标，'(' 压下标，')' 弹后用
 * <p>　　　"当前下标 - 弹后栈顶" 量长度（弹空说明当前 ) 是新无效位）
 * <p>　　B. 正反两遍计数（左减右，归零记长，反向防漏左括号富余）
 * <p>【考点】栈底下标哨兵 = "最后一个不匹配位置"；连续性由"无效位切断"保证；
 * <p>　　　　与 20 的区别：不是判整体有效而是量最长——需要下标不只是计数
 * <p>【关联】P20（有效括号原型）；P22（括号生成）；P84 柱状图（同 Hard 栈族）
 *
 * <p>LCS 签名：longestValidParentheses(String s)。
 */
public class P32LongestValidParentheses {

    /** 你的实现（下标栈：栈底-1 哨兵=最后无效位；) 先弹后判，空则压自己当新哨兵）。 */
    public int longestValidParentheses(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        int length = s.length();
        int ans = 0;
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            if ('(' == c) {
                stack.push(i);
            } else {
                Integer pop = stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    ans = Math.max(ans, i - stack.peek());
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        P32LongestValidParentheses solver = new P32LongestValidParentheses();

        run(solver, ")()())", "官方例1 → 4");
        run(solver, "(()", "不闭合 → 2");
        run(solver, "", "空串 → 0");
        run(solver, "()()", "整体有效 → 4");
        run(solver, "()(())", "嵌套拼接 → 6");
        run(solver, "(()()", "前缀废弃 → 4");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：枚举起点 O(n^2) 扫描平衡度（机制独立于栈/DP）。 */
    private static int bruteForce(String s) {
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            int bal = 0;
            for (int j = i; j < s.length(); j++) {
                if (s.charAt(j) == '(') bal++;
                else bal--;
                if (bal < 0) break;               // 已废，更长的也废
                if (bal == 0 && j - i + 1 > best) best = j - i + 1;
            }
        }
        return best;
    }

    private static void run(P32LongestValidParentheses solver, String s, String label) {
        try {
            int want = bruteForce(s);
            int got = solver.longestValidParentheses(s);
            boolean ok = got == want;

            System.out.printf("[%s] %-14s | 参考=%d 实得=%d%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-14s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-14s | 异常: %s%n", label, e);
        }
    }
}
