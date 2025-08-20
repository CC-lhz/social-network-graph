package com.example.bigwork3_back.Service.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class CSVReader {
    public String[][] getData() {
        // CSV文件路径
        String csvFilePath = "C:\\Users\\godhurt\\IdeaProjects\\BigWork3\\stackoverflow_edges.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            int numRows = 490; // 数据行数
            int numCols = 3; // 数据列数
            String[][] data = new String[numRows][numCols]; // 存储数据的二维数组
            String line; // 存储每行数据的字符串
            int row = 0; // 当前行数
            // 逐行读取CSV文件
            while ((line = br.readLine()) != null && row < numRows) {
                String[] rowValues = line.split(","); // 将每行数据按逗号分隔成字符串数组
                // 将每行数据存入二维数组
                for (int col = 0; col < Math.min(numCols, rowValues.length); col++) {
                    data[row][col] = rowValues[col];
                }
                row++; // 行数加1
            }
            return data; // 返回读取到的数据
        } catch (IOException e) {
            e.printStackTrace(); // 打印异常信息
        }
        return null; // 返回空值表示读取失败
    }

    public String[] getName(String[][] data) {
        if (data != null) {
            Set<String> uniqueElementsInColumn1 = new HashSet<>(); // 存储第一列的唯一元素
            Set<String> uniqueElementsInColumn2 = new HashSet<>(); // 存储第二列的唯一元素
            // 遍历二维数组，提取第一列和第二列的唯一元素
            for (int i = 0; i < data.length; i++) {
                uniqueElementsInColumn1.add(data[i][0]);
                uniqueElementsInColumn2.add(data[i][1]);
            }

            Set<String> mergedUniqueElements = new HashSet<>(); // 存储合并后的唯一元素
            mergedUniqueElements.addAll(uniqueElementsInColumn1); // 将第一列的唯一元素添加到合并集合中
            mergedUniqueElements.addAll(uniqueElementsInColumn2); // 将第二列的唯一元素添加到合并集合中

            String[] mergedArray = mergedUniqueElements.toArray(new String[0]); // 将合并集合转换为字符串数组
            return mergedArray; // 返回包含所有唯一元素的字符串数组
        }
        return null; // 返回空值表示输入数据为空
    }

    public Double[] getValue(String[][] data){
        Double weights[] = new Double[data.length];
        for (int i = 0; i < data.length; i++){
            weights[i] = Double.parseDouble(data[i][2]);
        }
        return weights;
    }
}

