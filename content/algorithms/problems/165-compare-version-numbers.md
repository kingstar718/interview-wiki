---
topics:
  - 数组与字符串
techniques:
  - 字符串模拟
---

# 165. 比较版本号（Compare Version Numbers）

频次 ★★★★ · 难度 🟡 · 高频：字节/微软

## 题目

版本号由若干修订号用点 `.` 连接（如 `1.2.3`）。从左到右逐段比较修订号的**整数值**（忽略前导零）；一方段落用完视为 0。v1 < v2 返回 -1，> 返回 1，== 返回 0。

**示例**：
```
输入: version1 = "1.2", version2 = "1.10"
输出: -1（第 2 段 2 < 10——整数值比较不是字典序！）
输入: version1 = "1.0", version2 = "1.0.0"
输出: 0（缺段补 0）
```

## 思路

- `split("\\.")` 切段（**正则转义**：`.` 是元字符，裸 `split(".")` 返回空数组）
- 循环到 `Math.max(len1, len2)`，**越界侧补 0**
- 段值比大小即返回；全平返回 0

**陷阱实录**：主循环只比 `Math.min` 公共段——`"1" vs "1.0.1"` 返回 0（错，应 -1）；`"1.0" vs "1.0.0"` 碰巧对（缺的段恰好全 0 时无症状——弱哨兵漏检典型，补 `"1" vs "1.0.1"` 哨兵才实锤）。

## 代码

```java
public int compareVersion(String version1, String version2) {
    List<Integer> v1 = convert(version1.split("\\."));
    List<Integer> v2 = convert(version2.split("\\."));
    for (int i = 0; i < Math.max(v1.size(), v2.size()); i++) {
        int x = i < v1.size() ? v1.get(i) : 0;
        int y = i < v2.size() ? v2.get(i) : 0;
        if (x > y) return 1;
        else if (x < y) return -1;
    }
    return 0;
}

private List<Integer> convert(String[] strings) {
    List<Integer> res = new ArrayList<>();
    for (String s : strings) res.add(Integer.parseInt(s));  // 前导零自动忽略
    return res;
}
```

## 复杂度

- 时间：O(n + m)（n、m 为两版本号长度）
- 空间：O(n + m)（切分数组；双指针逐段切可 O(1)）

## 关联

- 415 字符串相加（字符串模拟同族）
- 43 字符串相乘 / 71 简化路径（split 基本功）

## 查漏记注

- min/max 缺段补 0 陷阱（上文）；手写 atoi（低位 pow 累加）对但绕，单段 `Integer.parseInt` 即可（题面禁的是整体转 int/大数库）
- 整数值 vs 字典序："1.2" < "1.10" 因 2 < 10
