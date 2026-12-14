package Chapter4.p65;

import Chapter3.p5.A;

import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class BaseballGame {
    public static void main(String[] args){
        //변수 생성을 위한 삽입
        Scanner sc = new Scanner(System.in);
        Random rn = new Random();

        //변수의 갯수
        int[] strike = new int[3];
        for (int i = 0; i < 3; i++) {
            strike[i] = rn.nextInt(9) + 1;

            //변수의 수가 중복 불가능하게 만들기
            for (int j = 0; j < i; j++) {
                if (strike[i] == strike[j]) {
                    i--;
                    break;
                }
            }
        }

        //스트라이크 카운트와 볼 카운트 세기
        while(true) {
            int[] input = new int[3];
            int strikeCount = 0;
            int ballCount = 0;

            System.out.println("Input Number ... ");

            //수 입력하기
            for (int i = 0; i < 3; i++) {
                input[i] = sc.nextInt();
            }

            //입력한 수 확인하고 스트라이크, 볼 카운트 올리기
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    //숫자를 하나씩 대입하면서 숫자가 존재하는지 확인 후 위치가 맞으면 스트라이크 카운트
                    //위치가 맞지 않으면 볼 카운트 올림, 총 9번의 비교가 진행됨
                    if (input[i] == strike[j]) {
                        if (i == j){
                            strikeCount++;
                        } else {
                            ballCount++;
                        }
                    }
                    //숫자가 위치하지 않으면 for문을 빠져나오며 노카운트
                }
            }
            System.out.println("strike : " + strikeCount + ", ball : " + ballCount);

            //게임 종료
            if (strikeCount == 3) {
                System.out.print("Game Over!!!");
                break;
            }
        }
    }
}
