import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/**
 * LeetCode 295: 数据流的中位数 (Find Median from Data Stream)
 * https://leetcode.cn/problems/find-median-from-data-stream/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 13/18·CodeTop 频次 131·Hard）
 *
 * <p>■ 题目描述
 *   设计支持两个操作的数据结构：addNum(int) 流式加数；findMedian() 返回
 *   **当前所有数的中位数**（偶数个返回两中间数的平均，奇数个返回正中）。
 *
 * <p>■ 输入输出（约束）
 *   -50000 ≤ addNum 的数 ≤ 50000；addNum/findMedian 总调用 ≤ 50000 次
 *   findMedian 时至少已有一个数
 *
 * <p>■ 示例逐条（操作序列型）
 * <pre>
 * addNum(1); addNum(2); findMedian() → 1.5
 * addNum(3); findMedian() → 2.0
 * addNum(1); findMedian() → 1.0
 * addNum(2); addNum(3); findMedian() → 2.0
 * addNum(4); addNum(5); findMedian() → 3.0
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Hard（页频 ★★★★·字节/微软）
 * <p>【标签】设计 · 堆 · 数据流
 * <p>【题型】双堆对顶（大顶堆装较小半 + 小顶堆装较大半）：
 * <p>　　不变式：left.size() == right.size() 或 left 多 1；
 * <p>　　奇数取 left.peek()，偶数取两者平均
 * <p>【考点】两堆大小平衡怎么调（先入一边再"倒"过界——单步调整）；
 * <p>　　　　215 快速选择的姊妹课题（流式 vs 静态）；
 * <p>　　　　操作序列型（208/22 家族——lint 已适配）
 * <p>【关联】P215（快速选择——静态求中位）；P347（TopK 堆）；P239（单调队列）
 *
 * <p>LCS 签名：MedianFinder() 构造 + addNum(int num) + findMedian()。
 */
public class P295FindMedianFromDataStream {

    /** 你的实现（双堆对顶：left 大顶装较小半/right 小顶装较大半；先入位后单步调平。
     *  初版 left 比较器写成 a-b（小顶）——前三步碰巧对，第 5 步炸，已改 b-a）。 */
    static class MedianFinder {

        PriorityQueue<Integer> left;
        PriorityQueue<Integer> right;

        // 你的字段/逻辑
        public MedianFinder() {
            left = new PriorityQueue<>((a, b) -> b - a);
            right = new PriorityQueue<>();
        }

        public void addNum(int num) {
            if (left.isEmpty() || num <= left.peek()) {
                left.offer(num);
            } else {
                right.offer(num);
            }
            if (left.size() > right.size() + 1) {
                right.offer(left.poll());
            } else if (right.size() > left.size()) {
                left.offer(right.poll());
            }
        }

        public double findMedian() {
            if (left.size() > right.size()) {
                return left.peek();
            } else {
                return (double) (left.peek() + right.peek()) / 2.0;
            }
        }
    }

    public static void main(String[] args) {
        // —— 序列一：官方示例——
        MedianFinder f = new MedianFinder();
        List<Integer> mirror = new ArrayList<>();
        step(add(f, mirror, 1), mirror, "add 1 → 1.0");
        step(add(f, mirror, 2), mirror, "add 2 → 1.5");
        step(f, mirror, "add 1,2 → 1.5");
        step(add(f, mirror, 3), mirror, "add 3 → 2.0");

        // —— 序列二：单元素起家——
        mirror = new ArrayList<>();
        MedianFinder g = new MedianFinder();
        step(add(g, mirror, 1), mirror, "单元素 → 1.0");
        step(add(g, mirror, 2), mirror, "1,2 → 1.5");
        step(add(g, mirror, 3), mirror, "1,2,3 → 2.0");
        step(add(g, mirror, 4), mirror, "1,2,3,4 → 2.5");
        step(add(g, mirror, 5), mirror, "1..5 → 3.0");

        // —— 序列三：倒序灌入（极端序压力）——
        mirror = new ArrayList<>();
        MedianFinder h = new MedianFinder();
        for (int i = 9; i >= 1; i--) add(h, mirror, i);
        step(h, mirror, "9..1 倒灌 → 5.0");

        // —— 序列四：重复值 + 负数——
        mirror = new ArrayList<>();
        MedianFinder k = new MedianFinder();
        step(add(k, mirror, -5), mirror, "单负 → -5.0");
        step(add(k, mirror, -5), mirror, "双负 → -5.0");
        step(add(k, mirror, 0), mirror, "-5,-5,0 → -5.0");
        step(add(k, mirror, 7), mirror, "加 7 → -2.5");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    private static MedianFinder add(MedianFinder f, List<Integer> mirror, int num) {
        f.addNum(num);
        mirror.add(num);
        return f;
    }

    /** 独立暴力参考：全量排序取中位（机制独立于堆）。 */
    private static double bruteForce(List<Integer> xs) {
        List<Integer> ys = new ArrayList<>(xs);
        ys.sort(null);
        int n = ys.size();
        return n % 2 == 1 ? ys.get(n / 2) : (ys.get(n / 2 - 1) + ys.get(n / 2)) / 2.0;
    }

    private static void step(MedianFinder f, List<Integer> mirror, String label) {
        try {
            double want = bruteForce(mirror);
            double got = f.findMedian();
            boolean ok = Math.abs(want - got) < 1e-9;

            System.out.printf("[%s] %-18s | 参考=%.1f 实得=%.1f%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-18s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-18s | 异常: %s%n", label, e);
        }
    }
}
