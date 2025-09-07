package com.sun.didi;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * 改进后的解决方案
 * * 主要改进点：
 * 1. 使用 FastReader 替代 Scanner 以避免因大规模输入导致的超时 (TLE)。
 * 2. 使用 PrintWriter 替代 System.out.println 以提高输出效率。
 * 3. 简化了二分查找循环，移除了对 mid == 0 的不必要特判。
 * 4. 增加了对 canHouse(0) 的显式处理，使代码更清晰。
 */
public class Main2 {

    public static void main(String[] args) {
        // 使用快速 I/O
        FastReader sc = new FastReader();
        PrintWriter out = new PrintWriter(System.out);

        int n = sc.nextInt();     // 市民数量
        int m = sc.nextInt();     // 房子数量
        long V = sc.nextLong();   // 补贴总额

        int[] a = new int[n]; // 市民购房能力
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] b = new int[m]; // 房子价格
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        // 排序是贪心策略的基础
        Arrays.sort(a);
        Arrays.sort(b);

        int maxHoused = 0; // 记录可以帮助的最大人数
        int low = 0;
        int high = Math.min(n, m);

        // 标准的二分查找模板，寻找满足 canHouse 条件的最大值
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canHouse(mid, n, V, a, b)) {
                // 如果能帮助 mid 个人，记录下来，并尝试帮助更多人
                maxHoused = mid;
                low = mid + 1;
            } else {
                // 如果不能帮助 mid 个人，必须减少目标人数
                high = mid - 1;
            }
        }

        // 最终结果是总人数减去能帮助的最大人数
        out.println(n - maxHoused);

        // 必须关闭 PrintWriter 才能确保所有内容被写出
        out.flush();
        out.close();
    }

    /**
     * 贪心验证函数：判断用总补贴 V 是否能帮助 k 个人。
     * 策略：选择最富有的 k 个人和最便宜的 k 套房进行匹配。
     */
    private static boolean canHouse(int k, int n, long V, int[] a, int[] b) {
        // 帮助 0 个人总是不需要任何补贴，是可行的
        if (k == 0) {
            return true;
        }

        long requiredSubsidy = 0;

        // 匹配 k 个最富有的市民和 k 个最便宜的房子
        // 第 i 富有的人 (在选出的k人中) 匹配第 i 便宜的房子 (在选出的k套房中)
        // a[n - k + i] 是 k 个富人中第 i+1 富有的人
        // b[i] 是 k 个便宜房子中第 i+1 便宜的房子
        for (int i = 0; i < k; i++) {
            int citizenAffordability = a[n - k + i];
            int housePrice = b[i];

            if (housePrice > citizenAffordability) {
                // 累加所需补贴，注意类型转换为 long
                requiredSubsidy += (long)housePrice - citizenAffordability;
            }

            // 提前终止：如果所需补贴已经超出预算，直接返回 false
            if (requiredSubsidy > V) {
                return false;
            }
        }

        return true; // 总补贴在预算内
    }

    // ----------- 快速 I/O 模板 -----------
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        double nextDouble() {
            return Double.parseDouble(next());
        }

        String nextLine() {
            String str = "";
            try {
                str = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return str;
        }
    }
}