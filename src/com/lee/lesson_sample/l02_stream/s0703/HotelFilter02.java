package com.lee.lesson_sample.l02_stream.s0703;

import java.io.*;
import java.util.*;

public class HotelFilter02 {
    public static void main(String[] args) throws FileNotFoundException {
        // 台中所有飯店清單
        List<String> taichungHotels = new ArrayList<String>();
        // 台中有飯店的各區清單
        Set<String> districts = new HashSet<String>();
        // 台中市所有區域飯店數量
        Map<String, Integer> districtCountMap = new HashMap<String, Integer>();

        try (
                BufferedReader reader = new BufferedReader(new FileReader("src/com/lee/lesson_sample/l02_stream/s0703/hotels.csv"))
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] lineArray = line.split(",");
                try {
                    if(Objects.equals(lineArray[6], "臺中市")) {

                        taichungHotels.add(lineArray[1]); // 收集台中所有飯店名稱
                        districts.add(lineArray[7]); // 收集台中有飯店的區域名稱
                        // 使用 merge 方法統計區域飯店數量
                        districtCountMap.merge(lineArray[7], 1, Integer::sum);
                    }
                    System.out.println(lineArray[6]);
                } catch (ArrayIndexOutOfBoundsException e) {
                    continue;
                }
            }

            System.out.println();
            System.out.println("臺中市飯店清單：" + taichungHotels);
            System.out.println("其中以下區域有飯店：" + districts);
            System.out.println("共有" + taichungHotels.size() + "家臺中市的飯店");
            System.out.println("各區域飯店數量：");
            for (Map.Entry<String, Integer> entry: districtCountMap.entrySet()) {
                System.out.println( entry.getKey() + ":" + entry.getValue() + "家飯店");
            }

            // 統整成簡單報告
            StringBuilder report = new StringBuilder();
            report.append("臺中市飯店清單：\n").append(taichungHotels).append("\n");
            report.append("其中以下區域有飯店：\n").append(districts).append("\n");
            report.append("共有").append(taichungHotels.size()).append("家臺中市的飯店\n");
            report.append("各區域飯店數量：\n");
            for (Map.Entry<String, Integer> entry: districtCountMap.entrySet()) {
                report.append(entry.getKey()).append(": ").append(entry.getValue()).append("家飯店\n");
            }
            // 將報告寫入txt檔案
            try (FileWriter fileWriter = new FileWriter("src/com/lee/lesson_sample/l02_stream/s0703/hotel_report.txt")) {
                fileWriter.write(report.toString());
                System.out.println("已寫入 hotel_report.txt");
            } catch (IOException e) {
                System.out.println("寫入檔案發生錯誤：" + e.getMessage());
            }


        } catch (IOException e) {
            e.printStackTrace();
        } catch (NullPointerException e) {
            System.out.println("找不到file");
        } catch (Exception e) {
            System.out.println("發生其他錯誤：" + e.getMessage());
        }
    }





}
