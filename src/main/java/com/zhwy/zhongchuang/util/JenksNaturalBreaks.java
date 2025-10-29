package com.zhwy.zhongchuang.util;

import java.util.Arrays;

/**
 * 简单的 Jenks (Natural Breaks) 分级实现
 */
public class JenksNaturalBreaks {
    private double[] breaks;

    public JenksNaturalBreaks(double[] values, int k) {
        if (values == null || values.length == 0) {
            breaks = new double[]{0, 1};
            return;
        }
        
        // 过滤 NaN 值并排序
        double[] sorted = Arrays.stream(values).filter(d -> !Double.isNaN(d)).toArray();
        Arrays.sort(sorted);
        
        // 添加保护：确保分类数不超过数据量
        int actualK = Math.min(k, sorted.length);
        if (actualK < 2) {
            // 如果数据太少，使用最小值和最大值作为断点
            breaks = new double[]{sorted[0], sorted[sorted.length - 1]};
            return;
        }
        
        breaks = jenks(sorted, actualK);
    }

    public double[] getBreaks() {
        return breaks;
    }

    // Jenks 自然断点算法
    private double[] jenks(double[] data, int classes) {
        int n = data.length;
        
        // 添加边界检查
        if (n < classes) {
            classes = n;
        }
        if (classes < 2) {
            return new double[]{data[0], data[n-1]};
        }

        double[][] mat1 = new double[n + 1][classes + 1];
        double[][] mat2 = new double[n + 1][classes + 1];

        // 初始化矩阵
        for (int i = 1; i <= classes; i++) {
            mat1[0][i] = 1.0;
            mat2[0][i] = 0.0;
            for (int j = 1; j <= n; j++) {
                mat2[j][i] = Double.POSITIVE_INFINITY;
            }
        }

        // 计算前缀和
        double[] prefixSum = new double[n + 1];
        double[] prefixSumSq = new double[n + 1];
        for (int i = 1; i <= n; i++) {
            double val = data[i - 1];
            prefixSum[i] = prefixSum[i - 1] + val;
            prefixSumSq[i] = prefixSumSq[i - 1] + val * val;
        }

        // 动态规划计算最优分割
        for (int l = 2; l <= n; l++) {
            for (int m = 1; m <= l; m++) {
                double s1 = prefixSum[l] - prefixSum[m - 1];
                double s2 = prefixSumSq[l] - prefixSumSq[m - 1];
                int w = l - m + 1;
                double variance = s2 - (s1 * s1) / w;
                int i4 = m - 1;
                
                // 添加边界检查
                if (i4 < 0) continue;
                
                for (int j = 2; j <= classes; j++) {
                    if (mat2[l][j] >= (variance + mat2[i4][j - 1])) {
                        mat1[l][j] = m;
                        mat2[l][j] = variance + mat2[i4][j - 1];
                    }
                }
            }
        }

        // 回溯获取分类断点
        double[] kclass = new double[classes + 1];
        int k = n;
        
        // 添加边界检查
        if (k < 1) k = 1;
        
        for (int j = classes; j >= 1; j--) {
            int id = (int) mat1[k][j] - 1;
            
            // 添加边界检查
            if (id < 0 || id >= data.length) {
                // 如果索引越界，使用合理值
                id = Math.max(0, Math.min(data.length - 1, (j * data.length) / classes));
            }
            
            kclass[j] = data[id];
            k = id;
            
            // 添加保护，防止 k 变成负数
            if (k < 0) break;
        }
        
        kclass[0] = data[0];
        return kclass;
    }
}