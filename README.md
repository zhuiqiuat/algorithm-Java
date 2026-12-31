# algorithm-Java

算法题解代码仓库（Java 版），按题源分目录管理。

## 我的个人主页

- [力扣](https://leetcode.com/u/zhuiqiuat/)
- [洛谷](https://www.luogu.com.cn/user/1617122)

## 题解统计

> 统计口径：`main` 分支已提交的 `.java` 源码，共 **129** 题，另有 **7** 份模板。

| 平台 | 题数 | 构成 |
| --- | ---: | --- |
| [力扣](https://leetcode.com/u/zhuiqiuat/) | 126 | 日常练习 + 近期周赛题 |
| [洛谷](https://www.luogu.com.cn/user/1617122) | 3 | 散题 |
| 模板（`Temple/`） | 7 | 数据结构 / 图论 / 数学 / 字符串 / FastIO |
| **合计** | **129 + 7** | |

## 目录结构

```
algorithm-Java/
├── LeetCode/    # 力扣题解（src/P<题号>.java）
├── Luogu/       # 洛谷题解（src/P<题号>.java）
└── Temple/      # 模板（src/<分类>/<名称>.java，目录名沿用现状）
```

## 命名约定

- 题解统一按题号命名，例如 `P862.java`、`P3379.java`
- 力扣题解为**无 `main` 的解法类**（类名即 `P<题号>`，方法签名与在线判题一致，可直接粘贴提交）
- 洛谷题解为**含 `main` 的完整程序**，从标准输入读数据
- 模板按分类存放，例如 `Temple/src/Graph/LCA.java`
- 只提交源码 `.java`，编译产物（`out/`）、IDE 配置（`.idea/`、`*.iml`）与 `.DS_Store` 由 `.gitignore` 排除

## 编译运行

```bash
# 洛谷类（带 main 的完整程序）
javac Luogu/src/P1564.java -d out && java -cp out P1564 < 输入.txt

# 力扣类为解法片段，本地核验时另配 harness 对拍，产物不入库
```

## 环境

- macOS / Apple Silicon
- JDK 25 + IntelliJ IDEA
- 提交门槛：本地编译 + 官方样例 + 独立暴力对拍通过后才入库
