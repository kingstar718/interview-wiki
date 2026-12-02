import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 129: 求根节点到叶节点数字之和 (Sum Root to Leaf Numbers)
 * https://leetcode.cn/problems/sum-root-to-leaf-numbers/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 12/18·CodeTop 频次 90）
 *
 * <p>■ 题目描述
 *   每个节点存 0-9 的数字。每条**根到叶**路径代表一个数：
 *   路径上数字**依次拼接**（如 1→2→3 表示 123）。求所有路径表示的数**之和**。
 *
 * <p>■ 输入输出（约束）
 *   输入：TreeNode root（节点数 [1, 1000]；0 ≤ val ≤ 9）
 *   输出：int（所有根到叶路径数之和；保证在 int 范围内）
 *
 * <p>■ 示例逐条
 * <pre>
 *     1
 *    / \
 *   2   3
 * → 12 + 13 = **25**
 *     4
 *    / \
 *   9   0
 *  / \
 * 5   1
 * → 495 + 491 + 40 = **1026**
 * [0] → **0**（单叶=值 0）
 * [1,2] → **12**（1→2 拼接）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★·字节/腾讯）
 * <p>【标签】树 · 深度优先 · 二叉树
 * <p>【题型】DFS 返回值/路径拼接（113 路径总和 II 近亲——但不收集路径只求和）：
 * <p>　　递归携带"当前拼接值"：val = cur*10 + node.val，叶子上抛
 * <p>　　或成员变量累加（字段复位纪律——骨架参考已复位）
 * <p>【考点】拼接公式 cur*10+v（415 竖式的反向——这里是从头拼）；
 * <p>　　　　叶子判定（左右都空才收账——只查一边会重复/漏）；
 * <p>　　　　返回值上抛 vs 成员累加两形态
 * <p>【关联】P113（路径总和 II——收集路径列表版）；P257 二叉树所有路径；P112/113
 *
 * <p>LCS 签名：sumNumbers(TreeNode root)。
 */
public class P129SumRootToLeafNumbers {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
    }

    /** 你的实现（返回值上抛：拼接 cur*10+val；叶子=左右都空才收账；与参考逐字同构）。 */
    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }


    private int dfs(TreeNode root, int cur) {
        if (root == null) {
            return 0;
        }

        cur = cur * 10 + root.val;
        if (root.left == null && root.right == null) {
            return cur;
        }
        return dfs(root.left, cur) + dfs(root.right, cur);
    }

    public static void main(String[] args) {
        P129SumRootToLeafNumbers solver = new P129SumRootToLeafNumbers();

        run(solver, of(1, 2, 3), "官方例1 → 25");
        run(solver, of(4, 9, 0, 5, 1), "官方例2 → 1026");
        run(solver, of(0), "单零叶 → 0");
        run(solver, of(1, 2), "两节点 → 12");
        run(solver, of(1, 2, 3, 4, 5, 6, 7), "满二叉三层 → 124+125+136+137=522");
        run(solver, of(9, 9, 9, 9, 9), "全九 → 999+999+99=2097");
    }

    // ---------- 测试辅助（提交 LeetCode 时删除） ----------

    /** 按 [val, l, r, ...] 层序构造（-1 = null 子树）。 */
    private static TreeNode of(int... seq) {
        if (seq.length == 0) return null;
        java.util.Queue<TreeNode> q = new java.util.ArrayDeque<>();
        TreeNode root = new TreeNode(seq[0]);
        q.offer(root);
        int i = 1;
        while (!q.isEmpty() && i < seq.length) {
            TreeNode n = q.poll();
            if (i < seq.length && seq[i] != -1) { n.left = new TreeNode(seq[i]); q.offer(n.left); }
            i++;
            if (i < seq.length && seq[i] != -1) { n.right = new TreeNode(seq[i]); q.offer(n.right); }
            i++;
        }
        return root;
    }

    /** 独立暴力参考：收集全部路径→逐条拼接求和（机制独立）。 */
    private static int bruteForce(TreeNode root) {
        List<List<Integer>> paths = new ArrayList<>();
        collect(root, new ArrayList<>(), paths);
        int sum = 0;
        for (List<Integer> p : paths) {
            int v = 0;
            for (int d : p) v = v * 10 + d;
            sum += v;
        }
        return sum;
    }

    private static void collect(TreeNode n, List<Integer> path, List<List<Integer>> out) {
        if (n == null) return;
        path.add(n.val);
        if (n.left == null && n.right == null) {
            out.add(new ArrayList<>(path));
        } else {
            collect(n.left, path, out);
            collect(n.right, path, out);
        }
        path.remove(path.size() - 1);
    }

    private static void run(P129SumRootToLeafNumbers solver, TreeNode root, String label) {
        try {
            int want = bruteForce(root);
            int got = solver.sumNumbers(root);
            boolean ok = got == want;

            System.out.printf("[%s] %-28s | 参考=%d 实得=%d%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-28s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-28s | 异常: %s%n", label, e);
        }
    }
}
