/**
 * LeetCode 28: 找出字符串中第一个匹配项的下标 (Implement strStr())
 * https://leetcode.cn/problems/implement-strstr/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（二刷大盘筛·数组与字符串 4/8）
 *
 * <p>■ 题目描述
 *   给 haystack 和 needle 两个字符串，返回 needle 在 haystack 中**第一次出现**的下标；
 *   不存在返回 -1。约定 needle 为空串时返回 0。
 *
 * <p>■ 输入输出（约束）
 *   输入：String haystack（1 ≤ len ≤ 10^4）、String needle（1 ≤ len ≤ 10^4，小写英文）
 *   输出：int（起始下标 或 -1）
 *
 * <p>■ 示例逐条
 * <pre>
 * haystack="sadbutsad", needle="sad" → 0
 * haystack="leetcode", needle="leeto" → -1
 * haystack="hello", needle="" → 0（空串约定返回 0）
 * haystack="a", needle="a" → 0
 * haystack="abc", needle="abc" → 0（恰好全等）
 * haystack="mississippi", needle="issip" → 4
 * </pre>
 *
 * <p>═══════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Easy（页频 ★★★·字符串基本功；KMP 是进阶追问）
 * <p>【标签】字符串 · 双指针 · 字符串匹配
 * <p>【关联】P3（字符串扫描）；P459（重复子串——同用 KMP 的 next 数组）
 *
 * <p>LCS 签名：strStr(String haystack, String needle)。
 */
public class P28ImplementStrStr {

    // TODO: 实现 28（二刷重做位——原实现见 git 历史）
    public int strStr(String haystack, String needle) {
        throw new UnsupportedOperationException("TODO: 待实现");
    }

    public static void main(String[] args) {
        P28ImplementStrStr solver = new P28ImplementStrStr();

        run(solver, "sadbutsad", "sad", "官方例1 → 0");
        run(solver, "leetcode", "leeto", "官方例2 → -1");
        run(solver, "hello", "", "空 needle → 0");
        run(solver, "a", "a", "单字符 → 0");
        run(solver, "abc", "abc", "全等 → 0");
        run(solver, "mississippi", "issip", "多次出现 → 4");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：JDK 内置 String.indexOf（机制独立）。 */
    private static int bruteForce(String haystack, String needle) {
        return haystack.indexOf(needle);
    }

    private static void run(P28ImplementStrStr solver, String haystack, String needle, String label) {
        try {
            int want = bruteForce(haystack, needle);
            int got = solver.strStr(haystack, needle);
            boolean ok = got == want;

            System.out.printf("[%s] %-22s | 参考=%d 实得=%d%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-22s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-22s | 异常: %s%n", label, e);
        }
    }
}
