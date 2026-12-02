---
topics:
  - 排序与堆
techniques:
  - 对顶堆
---

# 295. 数据流的中位数（Find Median from Data Stream）

频次 ★★★★ · 难度 🔴 · 高频：字节/阿里

## 题目

设计数据结构，支持添加整数和查询当前中位数。

## 思路

**双堆法**：一个**最大堆**存较小的一半，一个**最小堆**存较大的一半，保证两个堆的大小差距 ≤ 1。

加数时统一先加到最大堆，然后把最大堆堆顶弹出到最小堆，再平衡两个堆的大小。这样最小堆堆顶和最大堆堆顶始终是中间的两个候选。

## 代码

```java
class MedianFinder {
    private PriorityQueue<Integer> left;   // 最大堆（存小的一半）
    private PriorityQueue<Integer> right;  // 最小堆（存大的一半）

    public MedianFinder() {
        left = new PriorityQueue<>((a, b) -> b - a);
        right = new PriorityQueue<>();
    }

    public void addNum(int num) {
        left.offer(num);
        right.offer(left.poll());          // 最大堆的最大值 → 最小堆
        if (left.size() < right.size()) {
            left.offer(right.poll());      // 保持 left 长度 ≥ right
        }
    }

    public double findMedian() {
        if (left.size() > right.size())
            return left.peek();
        return (left.peek() + right.peek()) / 2.0;
    }
}
```

## 双堆对顶 + comparator 方向"碰巧掩盖"（查漏 13/18）

```
双堆对顶不变式：left 大顶装较小半（peek=这半最大）/ right 小顶装较大半；
  left.size()==right 或 left 多 1；奇取 left.peek，偶取两 peek 平均（/2.0 别丢精度）
addNum 两步：先按值入位（num<=left.peek 或 left 空→left）再单步调平
  （left 比 right+1 多→倒顶给 right；right 反超→倒回；每加一个最多挪一次）
用户实录：left 比较器写成 (a,b)->a-b（小顶）——前三步碰巧全对
  （单元素堆 peek=自己、两元素平均 peek 各自己）第 5 步 "add 3→2.0" 炸出；
  "碰巧掩盖"家族（165 min 版/88 正向）新增堆版本：**比较器方向必须用
  超过 2 元素的用例实锤**
流式 vs 静态：215 快速选择 O(n) 一次问；295 要随时问→结构必须持续维护有序
替代方案备查（面试谈资）：有序 List 二分插入 O(n) 挪位（大概率能过但不保）；
  值域 0-100 计数桶（Follow-up）；99% 小值域→双桶混合
```

## 复杂度

- **addNum**：O(log n)
- **findMedian**：O(1)
- **空间**：O(n)

## 边界条件

- 只有一个元素：返回该元素
- 已加大量数后交替奇偶：平衡逻辑保证正确

## 变式

- **[480. 滑动窗口中位数](https://leetcode.cn/problems/sliding-window-median/)**：滑动窗口 + 双堆 + 懒删除
- 用有序集合（TreeMap）也能做，但双堆是面试标准答案
- 数据流第 k 大（百分位数）：扩展双堆为 k-堆

## 易错点

- **最大堆用 `(a, b) -> b - a`**：PriorityQueue 默认最小堆，需要反转比较器
- `addNum` 中的平衡顺序：先左→右，再右→左，保证左永远≥右且差值≤1
- 中位数是 `double`，不能整除当偶数长度时丢失小数

## 面试追问

- **为什么用两个堆而不是有序列表 + 二分插入？** 有序列表插入 O(n)，双堆 O(log n)
- **数据量巨大（内存不够存放全部数据）怎么办？** 分桶统计（直方图）近似中位数，或外部排序

## 关联题

- 同套路：[215. 数组中的第 K 大](215-kth-largest-element-in-an-array.md) —— 单堆 Top K
- 进阶：[347. 前 K 个高频元素](347-top-k-frequent-elements.md) —— 堆 + 哈希
- 知识点：堆 + 平衡模板见[堆与优先队列](../排序与堆.md)

