import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 3: 无重复字符的最长子串 (Longest Substring Without Repeating Characters)
 * https://leetcode.cn/problems/longest-substring-without-repeating-characters/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（二刷重做位·错题本：收缩必用 while）
 *
 * <p>■ 题目描述
 *   给定字符串 s，找出**不含重复字符**的最长**子串**（连续）长度。
 *
 * <p>■ 输入输出（约束）
 *   输入：String s（0 ≤ len ≤ 5*10^4，可含符号/空格/数字）
 *   输出：int（最长无重复子串长度）
 *
 * <p>■ 示例逐条
 * <pre>
 * "abcabcbb" → 3（"abc"）
 * "bbbbb" → 1（"b"）
 * "pwwkew" → 3（"wke"——"pwke" 是子序列不是子串）
 * "" → 0
 * "abba" → 2（"ab"——左指针不能回退的杀手例）
 * "dvdf" → 3（"vdf"）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★★★）
 * <p>【标签】哈希表 · 滑动窗口 · 字符串
 * <p>【关联】P76（最小覆盖——不定长滑窗姊妹）；P560（含负数滑窗失效用前缀和）
 *
 * <p>LCS 签名：lengthOfLongestSubstring(String s)。
 */
public class P3LongestSubstringWithoutRepeating {

    /** 你的实现（Set 存在性 + while 收缩；二刷一次成型——错题本卡点已内化，
     *  复习时卡在"为什么移除 left 的字符"——窗口语义问答已补）。 */
    public int lengthOfLongestSubstring(String s) {
        Set<Character> has = new HashSet<>();
        int left = 0;
        int ans = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            while (has.contains(c)) {
                has.remove(s.charAt(left));
                left++;
            }
            has.add(c);
            ans = Math.max(ans, i - left + 1);
        }
        return ans;
    }

    public static void main(String[] args) {
        P3LongestSubstringWithoutRepeating solver = new P3LongestSubstringWithoutRepeating();

        run(solver, "abcabcbb", "官方例1 → 3");
        run(solver, "bbbbb", "全同 → 1");
        run(solver, "pwwkew", "子序列陷阱 → 3");
        run(solver, "", "空串 → 0");
        run(solver, "abba", "左指针回退杀手 → 2");
        run(solver, "dvdf", "晚到旧记录 → 3");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：枚举全部子串逐个查重 O(n^3)（机制独立）。 */
    private static int bruteForce(String s) {
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                java.util.Set<Character> seen = new java.util.HashSet<>();
                boolean ok = true;
                for (int k = i; k <= j; k++) {
                    if (!seen.add(s.charAt(k))) { ok = false; break; }
                }
                if (ok) best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }

    private static void run(P3LongestSubstringWithoutRepeating solver, String s, String label) {
        try {
            int want = bruteForce(s);
            int got = solver.lengthOfLongestSubstring(s);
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
