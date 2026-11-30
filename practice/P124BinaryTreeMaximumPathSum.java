import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 124: 二叉树中的最大路径和 (Binary Tree Maximum Path Sum)
 * https://leetcode.cn/problems/binary-tree-maximum-path-sum/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 3/18·Hard·543 家族压轴）
 *
 * <p>■ 题目描述
 *   二叉树，节点值**有正有负**。路径 = 树中任意节点序列（相邻父子相连），
 *   每个节点**至多出现一次**，不必经过根，可以不包含任何子节点。
 *   路径和 = 路径上节点值之和。返回**最大路径和**。
 *
 * <p>■ 输入输出（约束）
 *   输入：TreeNode root（节点数 [1, 3*10^4]；-1000 ≤ val ≤ 1000）
 *   输出：int
 *
 * <p>■ 示例逐条
 * <pre>
 * [1,2,3] → 6（2→1→3 拐点 1）
 * [-10,9,20,null,null,15,7] → 42（15→20→7 拐点 20——负根不参与！）
 * [-3] → -3（单负节点，路径至少含一个节点）
 * [2,-1] → 2（-1 是累赘，不带上）
 * [-2,6,null,8] → 12（8→6，负根不参与）
 * [1,-2,-3] → 1（单点兜底）
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Hard（页频 ★★★★★·字节/微软）
 * <p>【标签】树 · 深度优先 · 动态规划
 * <p>【题型】543 直系 Hard（后序+全局变量家族）+ 负数截断：
 * <p>　　返回值 = 单边链最大（给父亲）——负贡献要**截断为 0**
 * <p>　　答案   = 拐点候选 left+right+val 沿途 max——543 的 l+r 换成 max(l,0)+max(r,0)+val
 * <p>【考点】负数截断（max(子, 0)——不把负的带回家）；单负全树（ans 初值=根值不是 0）；
 * <p>　　　　"路径至少一个节点"的边界语义
 * <p>【关联】P543（直径——本题去负化=直径）；P112/113（路径总和）；P152（152 的"负数截断"同思想）
 *
 * <p>LCS 签名：maxPathSum(TreeNode root)。
 */
public class P124BinaryTreeMaximumPathSum {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
    }

    /** 你的实现（543 骨架直迁：拐点候选/返回值双截断 max(...,0)；ans 初值=根值）。 */
    private int ans;
    public int maxPathSum(TreeNode root) {
        ans = root.val;
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) return 0;
        int l = dfs(root.left);
        int r = dfs(root.right);
        ans = Math.max(ans, Math.max(l, 0) + Math.max(r, 0) + root.val);
        return Math.max(Math.max(l, r), 0) + root.val;
    }

    public static void main(String[] args) {
        P124BinaryTreeMaximumPathSum solver = new P124BinaryTreeMaximumPathSum();

        run(solver, of(1, 2, 3), "官方例1 → 6");
        run(solver, of(-10, 9, 20, -1, -1, 15, 7), "官方例2 负根 → 42");
        run(solver, of(-3), "单负 → -3");
        run(solver, of(2, -1), "负子截断 → 2");
        run(solver, of(-2, 6, -1, -1, 8), "负根正子 → 14（8→6）");
        run(solver, of(1, -2, -3), "双负子 → 1");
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

    /** 独立暴力参考：枚举全部节点对路径（O(n²) 树上 LCA 求和，机制独立）。 */
    private static int bruteForce(TreeNode root) {
        List<TreeNode> nodes = new ArrayList<>();
        collect(root, nodes);
        int best = Integer.MIN_VALUE;
        for (TreeNode a : nodes)
            for (TreeNode b : nodes)
                best = Math.max(best, pathSum(a, b, root));
        return best;
    }

    private static void collect(TreeNode n, List<TreeNode> out) {
        if (n == null) return;
        out.add(n);
        collect(n.left, out);
        collect(n.right, out);
    }

    /** a 到 b 的路径和（树上唯一路径，经由 LCA——逐边模拟）。 */
    private static int pathSum(TreeNode a, TreeNode b, TreeNode root) {
        List<TreeNode> pa = pathTo(root, a), pb = pathTo(root, b);
        int i = 0;
        while (i + 1 < pa.size() && i + 1 < pb.size() && pa.get(i + 1) == pb.get(i + 1)) i++;
        // 公共前缀长 i+1（含 LCA）
        int sum = 0;
        for (int j = pa.size() - 1; j >= i; j--) sum += pa.get(j).val;   // a 爬到 LCA
        for (int j = i + 1; j < pb.size(); j++) sum += pb.get(j).val;    // LCA 下到 b
        return sum;
    }

    private static List<TreeNode> pathTo(TreeNode from, TreeNode target) {
        List<TreeNode> path = new ArrayList<>();
        find(from, target, path);
        return path;
    }

    private static boolean find(TreeNode n, TreeNode t, List<TreeNode> path) {
        if (n == null) return false;
        path.add(n);
        if (n == t) return true;
        if (find(n.left, t, path) || find(n.right, t, path)) return true;
        path.remove(path.size() - 1);
        return false;
    }

    private static void run(P124BinaryTreeMaximumPathSum solver, TreeNode root, String label) {
        try {
            int want = bruteForce(root);
            int got = solver.maxPathSum(root);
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
