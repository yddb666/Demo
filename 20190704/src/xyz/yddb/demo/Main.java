package xyz.yddb.demo;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    //测试，你也可以任意测试
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入文件路径:");
        String path=scanner.next();
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(path));
            Tree<Integer> tree = new Tree<Integer>();
            String len = null;
            while ((len = br.readLine()) != null) {
                String[] split = len.split(":");
                if (split.length!=2){
                    System.out.println("文件内容有误,请更正后再运行!");
                    throw new RuntimeException("文件内容有误,请更正后再运行!");
                }
                tree.add(Integer.parseInt(split[1]));

            }
            System.out.println("中序遍历:");
            tree.midOrder(tree.getRoot());
            System.out.println();
            System.out.println("前序遍历");
            tree.preOrder(tree.getRoot());
            System.out.println();
            System.out.println("后序遍历");
            tree.posOrder(tree.getRoot());
        } catch (FileNotFoundException e) {
            System.out.println("文件不存在,请检查输入的路径是否正确!");
            e.printStackTrace();
        }catch (NumberFormatException e){
            System.out.println("文件内容有误,请更正后再运行!");
            e.printStackTrace();
        }
        finally {
            if (br!=null){
                br.close();
            }
        }

    }
}
