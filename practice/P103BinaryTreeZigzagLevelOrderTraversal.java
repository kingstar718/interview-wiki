import java.util.ArrayDeque;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 103: 二叉树的锯齿形层序遍历 (Binary Tree Zigzag Level Order Traversal)
 * https://leetcode.cn/problems/binary-tree-zigzag-level-order-traversal/
 *
 * <p>═══════════════════════════════════════════════════════════════════
 * <p>【完整题面·自足】（三阶段·查漏 5/18·102 的锯齿变体）
 *
 * <p>■ 题目描述
 *   给二叉树根节点，返回**锯齿形层序遍历**：从根往下逐层，
 *   **偶数层（第 1、3、5…层，0 起）从左到右、奇数层（第 2、4、6…层，0 起）
 *   从右到左**——即按层收集、方向逐层交替。
 *
 * <p>■ 输入输出（约束）
 *   输入：TreeNode root（节点数 [0, 2000]；-100 ≤ val ≤ 100）
 *   输出：List&lt;List&lt;Integer&gt;&gt;（每层一个列表，方向交替）
 *
 * <p>■ 示例逐条
 * <pre>
 *     3
 *    / \
 *   9  20
 *     /  \\
 *    15   7
 * → [[3],[20,9],[15,7]]
 * [] → []
 * [1] → [[1]]
 * [1,2,3,4,null,null,5] → [[1],[3,2],[4,5]]
 * </pre>
 *
 * <p>═════════════════════════════════════════════════════════════════════
 *
 * <p>【难度】Medium（页频 ★★★·字节/微软）
 * <p>【标签】树 · 广度优先 · 二叉树
 * <p>【题型】102 层序 + 方向交替（199 分层锚 + 双端队列/反转两种实现）：
 * <p>　　A. 集合时反转：正常 BFS 收集每层，收集完偶数层 Collections.reverse
 * <p>　　B. 双端队列：偶层正常尾插、奇层头插（offerFirst）
 * <p>【考点】分层锚（size 快照——199 原样）；方向交替的两种实现取舍；
 * <p>　　　　层数计数（level 从 0 还是 1 起——判奇偶的口径）
 * <p>【关联】P102（原型）；P199（分层锚课）；P143（交替思想刚练）
 *
 * <p>LCS 签名：zigzagLevelOrder(TreeNode root)。
 */
public class P103BinaryTreeZigzagLevelOrderTraversal {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
    }

    /** 你的实现（分层锚原样：收集整层后偶数层（height 0 起）reversed——反转型实现）。 */
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int height = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            height++;
            List<Integer> l = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode poll = queue.poll();
                l.add(poll.val);
                if (poll.left != null) queue.offer(poll.left);
                if (poll.right != null) queue.offer(poll.right);
            }
            if (height % 2 == 0) {
                Collections.reverse(l);
            }
            res.add(l);
        }
        return res;
    }

    public static void main(String[] args) {
        P103BinaryTreeZigzagLevelOrderTraversal solver = new P103BinaryTreeZigzagLevelOrderTraversal();

        run(solver, of(3, 9, 20, -1, -1, 15, 7), "官方例 → [[3],[20,9],[15,7]]");
        run(solver, of(), "空树 → []");
        run(solver, of(1), "单节点 → [[1]]");
        run(solver, of(1, 2, 3, 4, -1, -1, 5), "三层交错 → [[1],[3,2],[4,5]]");
        run(solver, of(1, 2), "两层 → [[1],[2]]");
        run(solver, of(1, -1, 3, -1, 4, -1, 5), "右斜链 → [[1],[3],[4],[5]]");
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

    /** 独立暴力参考：102 正常层序→奇数层（0 起）各自反转（机制独立）。 */
    private static List<List<Integer>> bruteForce(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> layer = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode n = q.poll();
                layer.add(n.val);
                if (n.left != null) q.offer(n.left);
                if (n.right != null) q.offer(n.right);
            }
            res.add(layer);
        }
        for (int i = 0; i < res.size(); i++) {
            if (i % 2 == 1) java.util.Collections.reverse(res.get(i));
        }
        return res;
    }

    private static void run(P103BinaryTreeZigzagLevelOrderTraversal solver, TreeNode root, String label) {
        try {
            List<List<Integer>> want = bruteForce(root);
            List<List<Integer>> got = solver.zigzagLevelOrder(root);
            boolean ok = got.equals(want);

            System.out.printf("[%s] %-24s | 参考=%s 实得=%s%n",
                    ok ? "PASS" : "FAIL", label, want, got);
        } catch (UnsupportedOperationException e) {
            System.out.printf("[FAIL] %-24s | TODO 未实现%n", label);
        } catch (Exception e) {
            System.out.printf("[FAIL] %-24s | 异常: %s%n", label, e);
        }
    }
}
