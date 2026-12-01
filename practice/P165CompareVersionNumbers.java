import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 165: 比较版本号 (Compare Version Numbers)
 * https://leetcode.cn/problems/compare-version-numbers/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 9/18·CodeTop 频次 200）
 *
 * <p>■ 题目描述
 *   版本号由若干**修订号**用点 '.' 连接（如 "1.2.3"）。比较两版本：
 *   **从左到右逐段比较修订号的整数值**（忽略前导零）；
 *   一方段落用完视为 0（"1.0" == "1.0.0"）。
 *   version1 &lt; version2 返回 -1；&gt; 返回 1；== 返回 0。
 *
 * <p>■ 输入输出（约束）
 *   输入：String version1/version2（1 ≤ 长度 ≤ 500，仅数字和 '.'，有效版本号）
 *   输出：int（-1/0/1）
 *
 * <p>■ 示例逐条
 * <pre>
 * "1.2" vs "1.10" → -1（第 2 段 2 &lt; 10——注意整数值比较不是字典序！）
 * "1.0" vs "1.0.0" → 0（缺段补 0）
 * "1.01" vs "1.001" → 0（前导零忽略，都是 1）
 * "10.4" vs "1.4.5" → 1（第 1 段 10 &gt; 1 就定胜负）
 * "2.0" vs "1.9.9" → 1（第 1 段 2 &gt; 1 定胜负，后面不看）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★★·字节/微软）
 * <p>【标签】字符串 · 双指针 · 模拟
 * <p>【题型】字符串切分模拟（415 竖式的同族基本功）：
 * <p>　　A. split("\\.") 转数组逐段比（注意转义！）；B. 双指针逐段切不 split
 * <p>【考点】split 的正则转义（"." 是任意字符元字符）；缺段补 0；
 * <p>　　　　**整数值比较 vs 字典序**（"2" &gt; "10" 字典序反例）
 * <p>【关联】P415（字符串模拟）；P43 字符串相乘；P71 简化路径（split 同族）
 *
 * <p>LCS 签名：compareVersion(String version1, String version2)。
 */
public class P165CompareVersionNumbers {

    /** 你的实现（split 转义切分→逐段整数比；缺段补 0 用 max——min 版曾漏 "1" vs "1.0.1"）。 */
    public int compareVersion(String version1, String version2) {
        List<Integer> v1 = convert(version1.split("\\."));
        List<Integer> v2 = convert(version2.split("\\."));

        for (int i = 0; i < Math.max(v1.size(), v2.size()); i++) {
            int x = i < v1.size() ? v1.get(i) : 0;
            int y = i < v2.size() ? v2.get(i) : 0;
            if (x > y) {
                return 1;
            } else if (x < y) {
                return -1;
            }
        }
        return 0;
    }

    private List<Integer> convert(String[] strings) {
        List<Integer> res = new ArrayList<>();
        for (String s : strings) {
            int sum = 0;
            int count = 0;
            for (int i = s.length() - 1; i >= 0; i--) {
                int v = s.charAt(i) - '0';
                sum = sum + v * (int) Math.pow(10, count++);
            }
            res.add(sum);
        }
        return res;
    }

    public static void main(String[] args) {
        P165CompareVersionNumbers solver = new P165CompareVersionNumbers();

        run(solver, "1.2", "1.10", "整数值比较 → -1");
        run(solver, "1.0", "1.0.0", "缺段补0 → 0");
        run(solver, "1.01", "1.001", "前导零 → 0");
        run(solver, "10.4", "1.4.5", "首段定胜负 → 1");
        run(solver, "2.0", "1.9.9", "首段大 → 1");
        run(solver, "1.0.0.0", "1", "多零段 → 0");
        run(solver, "1", "1.0.1", "短版缺段但有值 → -1");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：手写切分（不 split）+ Long 比较段值。 */
    private static int bruteForce(String a, String b) {
        List<Long> xs = new ArrayList<>(), ys = new ArrayList<>();
        for (String seg : segs(a)) xs.add(Long.parseLong(seg));
        for (String seg : segs(b)) ys.add(Long.parseLong(seg));
        int n = Math.max(xs.size(), ys.size());
        for (int i = 0; i < n; i++) {
            long x = i < xs.size() ? xs.get(i) : 0;
            long y = i < ys.size() ? ys.get(i) : 0;
            if (x != y) return x < y ? -1 : 1;
        }
        return 0;
    }

    private static List<String> segs(String v) {
        List<String> res = new ArrayList<>();
        int start = 0;
        for (int i = 0; i <= v.length(); i++) {
            if (i == v.length() || v.charAt(i) == '.') {
                res.add(v.substring(start, i));
                start = i + 1;
            }
        }
        return res;
    }

    private static void run(P165CompareVersionNumbers solver, String a, String b, String label) {
        try {
            int want = bruteForce(a, b);
            int got = solver.compareVersion(a, b);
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
