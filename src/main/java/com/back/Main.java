package com.back;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int i = 0;
        int del = 0;
        int[] num = new int[10];
        boolean start = true;
        String str = "";
        String[] famous = new String[10];
        String[] name = new String[10];

        System.out.println("== 명언 앱 ==");


        while (start) {
            System.out.print("명령) ");

            str = sc.nextLine();

            switch (str) {
                case "등록":
                    System.out.print("명언 : ");
                    famous[i] = sc.nextLine();
                    System.out.print("작가 : ");
                    name[i] = sc.nextLine();
                    System.out.println(i + 1 + "번 명언이 등록되었습니다.");
                    num[i] = i += 1;
                    break;
                case "목록":
                    System.out.println("번호 / 작가 / 명언");
                    System.out.println("----------------------");
                    for(int j = 0; j < 2; j++){
                        System.out.println(num[j] + " / " + name[j] + " / " + famous[j]);
                    }
                    break;
                case "삭제?id=":
                    del = sc.nextInt();
                    if(num[del] == 0){
                        System.out.println(del + "번 명언은 존재하지 않습니다.");
                    }
                    num[del] = 0;
                    name[del] = null;
                    famous[del] = null;
                    System.out.println(del + "번 명언이 삭제되었습니다.");

                    break;
                case "종료":
                    start = false;
                    break;
            }
        }
    }
}