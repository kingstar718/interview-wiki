import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 93: 复原 IP 地址 (Restore IP Addresses)
 * https://leetcode.cn/problems/restore-ip-addresses/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 11/18·CodeTop 频次 143）
 *
 * <p>■ 题目描述
 *   只含数字的字符串 s，还原成**所有可能的合法 IPv4 地址**：
 *   恰好 4 段、用 '.' 分隔；每段 0-255 且**除单独的 "0" 外无前导零**
 *   （"01"、"00"、"010" 都非法）。返回所有方案，顺序不限。
 *
 * <p>■ 输入输出（约束）
 *   输入：String s（1 ≤ len ≤ 20，仅数字）
 *   输出：List&lt;String&gt;（所有合法还原）
 *
 * <p>■ 示例逐条
 * <pre>
 * "25525511135" → ["255.255.11.135", "255.255.111.35"]（2 种）
 * "0000" → ["0.0.0.0"]（4 个单零段——每段单独 0 合法）
 * "010010" → ["0.10.0.10", "0.100.1.0"]（"010" 前导零非法）
 * "1111" → ["1.1.1.1"]（1 种）
 * "101023" → 5 种（["1.0.10.23","1.0.102.3","10.1.0.23","10.10.2.3","101.0.2.3"]）
 * "255255255255" → ["255.255.255.255"]（全段 255——边界值）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★·字节/微软）
 * <p>【标签】字符串 · 回溯
 * <p>【题型】回溯切割（131 分割回文串同族——切点枚举 + 有效性判据 + 收账）：
 * <p>　　选段：每段长 1-3；判段合法：≤255 + 无前导零（0 单独成段合法）；
 * <p>　　剪枝：段数=4 收账；剩余长度粗剪（剩余字符不够/太多直接断）
 * <p>【考点】前导零判据（首字符 0 且长度&gt;1 非法）；回溯撤销（path 段列表）；
 * <p>　　　　切割型与子集型（78）的区别：start 必进（切完为止）vs 可跳
 * <p>【关联】P22（括号生成——回溯计数器）；P131（分割回文串）；P39/40 组合总和
 *
 * <p>LCS 签名：restoreIpAddresses(String s)。
 */
public class P93RestoreIpAddresses {

    /** 你的实现（切割回溯：段长1-3枚举+双判据+收账双条件；初版两处待修）。 */
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        dfs(s, 0, new ArrayList<>(), res);
        return res;
    }

    private void dfs(String s, int start, List<String> paths, List<String> res) {
        if (paths.size() == 4) {
            if (start == s.length()) {
                res.add(String.join(".", paths));
            }
            return;
        }
        for (int i = 1; i <= 3; i++) {
            if ((start + i) > s.length()) break;
            String sub = s.substring(start, start + i);
            if (sub.length() > 1 && sub.charAt(0) == '0') continue;
            if (Integer.parseInt(sub) > 255) continue;
            paths.add(sub);
            dfs(s, start + i, paths, res);
            paths.remove(paths.size() - 1);
        }
    }

    public static void main(String[] args) {
        P93RestoreIpAddresses solver = new P93RestoreIpAddresses();

        run(solver, "25525511135", "官方例1 → 2 种");
        run(solver, "0000", "全零 → 1 种");
        run(solver, "010010", "前导零非法 → 2 种");
        run(solver, "1111", "全一 → 1 种");
        run(solver, "101023", "混合 → 5 种");
        run(solver, "255255255255", "全 255 边界 → 1 种");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：四重循环枚举各段长度（1-3），合法性检查后拼接（机制独立）。 */
    private static List<String> bruteForce(String s) {
        List<String> res = new ArrayList<>();
        int n = s.length();
        for (int a = 1; a <= 3 && a < n; a++)
            for (int b = 1; b <= 3 && a + b < n; b++)
                for (int c = 1; c <= 3 && a + b + c < n; c++) {
                    int d = n - a - b - c;
                    if (d < 1 || d > 3) continue;
                    String p1 = s.substring(0, a), p2 = s.substring(a, a + b),
                           p3 = s.substring(a + b, a + b + c), p4 = s.substring(a + b + c);
                    if (valid(p1) && valid(p2) && valid(p3) && valid(p4)) {
                        res.add(p1 + "." + p2 + "." + p3 + "." + p4);
                    }
                }
        return res;
    }

    private static boolean valid(String p) {
        if (p.length() > 3) return false;
        if (p.length() > 1 && p.charAt(0) == '0') return false;   // 前导零
        return Integer.parseInt(p) <= 255;
    }

    private static void run(P93RestoreIpAddresses solver, String s, String label) {
        try {
            List<String> want = bruteForce(s);
            List<String> got = solver.restoreIpAddresses(s);
            java.util.Collections.sort(want);
            java.util.Collections.sort(got);
            boolean ok = want.equals(got);       // 多答案题：排序后逐项对账

            System.out.printf("[%s] %-16s | 参考=%d 种 实得=%d 种%n",
                    ok ? "PASS" : "FAIL", label, want.size(), got.size());
            if (!ok) {
                System.out.println("    参考: " + want);
                System.out.println("    实得: " + got);
            }
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-16s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-16s | 异常: %s%n", label, e);
        }
    }
}
