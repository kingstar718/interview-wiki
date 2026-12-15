/**
 * LeetCode 14: 最长公共前缀 (Longest Common Prefix)
 * https://leetcode.cn/problems/longest-common-prefix/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（二刷大盘筛·数组与字符串 1/8）
 *
 * <p>■ 题目描述
 *   给字符串数组 strs，找出这些字符串的**最长公共前缀**；没有公共前缀返回空串 ""。
 *
 * <p>■ 输入输出（约束）
 *   输入：String[] strs（1 ≤ strs.length ≤ 200；0 ≤ strs[i].length ≤ 200；小写英文）
 *   输出：String（最长公共前缀）
 *
 * <p>■ 示例逐条
 * <pre>
 * ["flower","flow","flight"] → "fl"
 * ["dog","racecar","car"] → ""（无公共前缀）
 * ["a"] → "a"（单串）
 * ["","abc"] → ""（含空串）
 * ["abc","abc","abc"] → "abc"（全同）
 * ["ab","abc"] → "ab"（一串是另一串的前缀）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Easy（页频 ★★★·热身题）
 * <p>【标签】字符串 · 模拟
 * <p>【关联】P415（按列逐字符模拟同族）；P208（字典树进阶）
 *
 * <p>LCS 签名：longestCommonPrefix(String[] strs)。
 */
public class P14LongestCommonPrefix {

    // TODO: 实现 14（二刷重做位——原实现见 git 历史）
    public String longestCommonPrefix(String[] strs) {
        throw new UnsupportedOperationException("TODO: 待实现");
    }

    public static void main(String[] args) {
        P14LongestCommonPrefix solver = new P14LongestCommonPrefix();

        run(solver, new String[]{"flower", "flow", "flight"}, "官方例1 → fl");
        run(solver, new String[]{"dog", "racecar", "car"}, "无公共 → 空");
        run(solver, new String[]{"a"}, "单串 → a");
        run(solver, new String[]{"", "abc"}, "含空串 → 空");
        run(solver, new String[]{"abc", "abc", "abc"}, "全同 → abc");
        run(solver, new String[]{"ab", "abc"}, "前缀关系 → ab");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：取最短串的每个前缀，逐一验证是否所有串都以它开头（机制独立）。 */
    private static String bruteForce(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        String shortest = strs[0];
        for (String s : strs) if (s.length() < shortest.length()) shortest = s;
        for (int len = shortest.length(); len >= 0; len--) {
            String cand = shortest.substring(0, len);
            boolean all = true;
            for (String s : strs) if (!s.startsWith(cand)) { all = false; break; }
            if (all) return cand;
        }
        return "";
    }

    private static void run(P14LongestCommonPrefix solver, String[] strs, String label) {
        try {
            String want = bruteForce(strs);
            String got = solver.longestCommonPrefix(strs.clone());
            boolean ok = want.equals(got);

            System.out.printf("[%s] %-18s | 参考=\"%s\" 实得=\"%s\"%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-18s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-18s | 异常: %s%n", label, e);
        }
    }
}
