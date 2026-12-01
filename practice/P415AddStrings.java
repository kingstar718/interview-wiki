import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 415: 字符串相加 (Add Strings)
 * https://leetcode.cn/problems/add-strings/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 7/18·CodeTop 频次 246）
 *
 * <p>■ 题目描述
 *   两个非负整数字符串 num1、num2（不含前导零），计算它们的和并**以字符串形式返回**。
 *   **不得使用内置大数库**（BigInteger）或直接转 int——长度可达 10^4。
 *
 * <p>■ 输入输出（约束）
 *   输入：String num1/num2（1 ≤ len ≤ 10^4，仅数字 0-9）
 *   输出：String（和）
 *
 * <p>■ 示例逐条
 * <pre>
 * "456" + "77" → "533"
 * "0" + "0" → "0"
 * "1" + "9999" → "10000"（进位传播到最高位——结果比两者都长）
 * "999" + "1" → "1000"
 * "123" + "321" → "444"
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Easy（页频 ★★★·字节/腾讯）
 * <p>【标签】字符串 · 模拟 · 双指针
 * <p>【题型】竖式模拟（2 两数相加的字符串版——链表换双指针）：
 * <p>　　从最低位起逐位加 + 进位 carry；短串补 0；收尾 carry 残留补最高位
 * <p>【考点】末位对齐（从尾往前双指针）；进位传播（最高位再进一位的哨兵）；
 * <p>　　　　StringBuilder 倒着收集→最后 reverse
 * <p>【关联】P2（链表版竖式加法——本题换皮）；P43 字符串相乘（同族 Hard）；P67 二进制相加
 *
 * <p>LCS 签名：addStrings(String num1, String num2)。
 */
public class P415AddStrings {

    /** 你的实现（三段式竖式：主循环+两收尾+进位残留补位；sb 倒收 reverse）。 */
    public String addStrings(String num1, String num2) {
        int l1 = num1.length() - 1;
        int l2 = num2.length() - 1;
        int add = 0;
        StringBuilder sb = new StringBuilder();
        while (l1 >= 0 && l2 >= 0) {
            int a = num1.charAt(l1--) - '0';
            int b = num2.charAt(l2--) - '0';
            int sum = a + b + add;
            if (sum >= 10) {
                add = 1;
                sum %= 10;
            } else {
                add = 0;
            }
            sb.append(sum);
        }
        while (l1 >= 0) {
            int a = num1.charAt(l1--) - '0';
            int sum = a + add;
            if (sum >= 10) {
                add = 1;
                sum %= 10;
            } else {
                add = 0;
            }
            sb.append(sum);
        }
        while (l2 >= 0) {
            int a = num2.charAt(l2--) - '0';
            int sum = a + add;
            if (sum >= 10) {
                add = 1;
                sum %= 10;
            } else {
                add = 0;
            }
            sb.append(sum);
        }
        if (add == 1) {
            sb.append(add);
        }
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        P415AddStrings solver = new P415AddStrings();

        run(solver, "456", "77", "官方例1 → 533");
        run(solver, "0", "0", "全零 → 0");
        run(solver, "1", "9999", "进位传播 → 10000");
        run(solver, "999", "1", "全九进位 → 1000");
        run(solver, "123", "321", "无进位 → 444");
        run(solver, "9", "9", "双九 → 18");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 独立暴力参考：Java 内置 long 大数（测试规模内可靠，机制独立）。 */
    private static String bruteForce(String a, String b) {
        return String.valueOf(Long.parseLong(a) + Long.parseLong(b));
    }

    private static void run(P415AddStrings solver, String a, String b, String label) {
        try {
            String want = bruteForce(a, b);
            String got = solver.addStrings(a, b);
            boolean ok = got.equals(want);

            System.out.printf("[%s] %-16s | 参考=%s 实得=%s%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-16s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-16s | 异常: %s%n", label, e);
        }
    }
}
