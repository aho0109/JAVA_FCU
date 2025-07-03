package com.lee.lesson_sample.l02_stream.s0702;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class InputTest {
    public static void main(String[] args) {
        // 讀取同 package 下的 lyric.txt 檔案
        // 在 try 的括號 () 內宣告的任何資源（必須是實作了 java.lang.AutoCloseable 介面的物件，BufferedReader、InputStreamReader 等都實作了），
        // 無論 try 區塊是正常執行完畢，還是因為拋出異常而提前終止，Java 運行時都會保證這些資源被自動且正確地關閉。
        // 這叫做 try-with-resources 語句。
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                InputTest.class.getResourceAsStream("lyric.txt"), "UTF-8"))) {
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                // 計算某個字的出現次數
                for (char c : line.toCharArray()) {
                    if (c == 'い') {
                        count++;
                    }
                }
                System.out.println(line);
            }
            System.out.println("い出現" + count + "次");

        } catch (IOException e) {
            e.printStackTrace();
        } catch (NullPointerException e) {
            System.out.println("找不到 lyric.txt");
        }
    }
}
