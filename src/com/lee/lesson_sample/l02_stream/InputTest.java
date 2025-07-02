package com.lee.lesson_sample.l02_stream;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class InputTest {
    public static void main(String[] args) {
        // 讀取同 package 下的 lyric.txt 檔案
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                InputTest.class.getResourceAsStream("lyric.txt"), "UTF-8"))) {
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                // 計算某個字的出現次數
                for (char c : line.toCharArray()) {
                    if (c == 'た') {
                        count++;
                    }
                }
                System.out.println(line);
            }
            System.out.println("た出現" + count + "次");

        } catch (IOException e) {
            e.printStackTrace();
        } catch (NullPointerException e) {
            System.out.println("找不到 lyric.txt");
        }
    }
}
