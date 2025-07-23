package com.lee.lesson_sample.l02_stream.s0703;

import com.lee.lesson_sample.l02_stream.s0702.InputTest;

import java.io.*;
import java.util.*;
// 測試
public class HotelFilter {
    public static void main(String[] args) throws FileNotFoundException {
        List<String> taichungHotels = new ArrayList<String>();
        List<String> westernHotels = new ArrayList<String>();
        List<String> easternHotels = new ArrayList<String>();
        List<String> northernHotels = new ArrayList<String>();
        List<String> southernHotels = new ArrayList<String>();

        Set<String> districts = new HashSet<String>();

        try (
                BufferedReader reader = new BufferedReader(new FileReader("src/com/lee/lesson_sample/l02_stream/s0703/hotels.csv"))
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] lineArray = line.split(",");
                try {
                    if(Objects.equals(lineArray[6], "臺中市")) {

                        taichungHotels.add(lineArray[1]);
                        districts.add(lineArray[7]); // 收集區域名稱

                        switch (lineArray[7]) {
                            case "西區":
                                westernHotels.add(lineArray[1]);
                                break;
                            case "東區":
                                easternHotels.add(lineArray[1]);
                                break;
                            case "北區":
                                northernHotels.add(lineArray[1]);
                                break;
                            case "南區":
                                southernHotels.add(lineArray[1]);
                                break;
                        }
                    }
                    System.out.println(lineArray[6]);
                } catch (ArrayIndexOutOfBoundsException e) {
                    continue;
                }
            }

            System.out.println();
            System.out.println("全部台中市飯店：" + taichungHotels);
            System.out.println("其中以下區域有飯店：" + districts);
            System.out.println("共有" + taichungHotels.size() + "家台中市的飯店");
            System.out.println("西區飯店：" + westernHotels);
            System.out.println("東區飯店：" + easternHotels);
            System.out.println("北區飯店：" + northernHotels);
            System.out.println("南區飯店：" + southernHotels);

        } catch (IOException e) {
            e.printStackTrace();
        } catch (NullPointerException e) {
            System.out.println("找不到file");
        } catch (Exception e) {
            System.out.println("發生其他錯誤：" + e.getMessage());
        }
    }





}
