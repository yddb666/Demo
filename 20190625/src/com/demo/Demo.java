package com.demo;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Demo {
    public static void main(String[] args) throws Exception {
        //读取文件路径
        String readerFilePath = "D:\\IdeaProject\\Demo\\20190625\\score.csv";
        //写入文件路径
        String writerFilePath = "D:\\IdeaProject\\Demo\\20190625\\aaa.txt";
        //创建流读取文件
        BufferedReader bufferedReader = new BufferedReader(new FileReader(readerFilePath));
        //每行的数据
        String line = null;
        // 最高成绩
        Integer max = null;
        // 最低成绩
        Integer min = null;
        //总分
        Integer total = 0;
        //学生个数
        Integer num = 0;
        //各分段个数
        Map<String, Integer> map = new HashMap<String, Integer>();
        map.put("$60$-$69$", 0);
        map.put("$70$-$79$", 0);
        map.put("$80$-$89$", 0);
        map.put("$90$-$100$", 0);
        //读取数据
        while ((line = bufferedReader.readLine()) != null) {
            //切割读取到的数据
            String[] split = line.split(";");
            //获取分数
            Integer score = Integer.parseInt(split[1]);
            if (max == null) {
                //第一次直接赋值
                max = score;
            } else {
                //比较求出最大值
                max = score > max ? score : max;
            }
            if (min == null) {
                //第一次直接赋值
                min = score;
            } else {
                //比较求出最小值
                min = score < min ? score : min;
            }
            // 总分
            total += score;
            // 人数
            num++;
            if (score >= 60 && score <= 69) {
                map.put("$60$-$69$", map.get("$60$-$69$") + 1);
            }
            if (score >= 70 && score <= 79) {
                map.put("$70$-$79$", map.get("$70$-$79$") + 1);
            }
            if (score >= 80 && score <= 89) {
                map.put("$80$-$89$", map.get("$80$-$89$") + 1);
            }
            if (score >= 90 && score <= 100) {
                map.put("$90$-$100$", map.get("$90$-$100$") + 1);
            }
        }

        //测试输出 不喜欢可以删了
        System.out.println("最高分:" + max + "分");
        System.out.println("最低分:" + min + "分");
        System.out.println("平均分:" + (double) (total / num) + "分");
        System.out.println("$60$-$69$:" + map.get("$60$-$69$") + "人");
        System.out.println("$70$-$79$:" + map.get("$70$-$79$") + "人");
        System.out.println("$80$-$89$:" + map.get("$80$-$89$") + "人");
        System.out.println("$90$-$100$:" + map.get("$90$-$100$") + "人");

        //输出到文本文件
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(writerFilePath));
        bufferedWriter.write("最高分:" + max + "分");
        bufferedWriter.newLine();
        bufferedWriter.write("最低分:" + min + "分");
        bufferedWriter.newLine();
        bufferedWriter.write("平均分:" + (double) (total / num) + "分");
        bufferedWriter.newLine();
        bufferedWriter.write("$60$-$69$:" + map.get("$60$-$69$") + "人");
        bufferedWriter.newLine();
        bufferedWriter.write("$70$-$79$:" + map.get("$70$-$79$") + "人");
        bufferedWriter.newLine();
        bufferedWriter.write("$80$-$89$:" + map.get("$80$-$89$") + "人");
        bufferedWriter.newLine();
        bufferedWriter.write("$90$-$100$:" + map.get("$90$-$100$") + "人");
        bufferedWriter.newLine();

        bufferedWriter.flush();
        bufferedWriter.close();
        bufferedReader.close();
    }
}
