package backjoon.Stack2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {

    // 개인 스택 클래스 구현
    static class MyStack {
        private int[] stack;
        private int top;

        public MyStack(int capacity) {
            stack = new int[capacity];
            top = -1; // 스택이 비어있음을 의미
        }

        // 1 X: 정수 X를 스택에 넣는다.
        public void push(int x) {
            stack[++top] = x;
        }

        // 2: 맨 위의 정수를 빼고 출력, 비었으면 -1
        public int pop() {
            if (isEmpty() == 1) {
                return -1;
            }
            return stack[top--];
        }

        // 3: 스택에 들어있는 정수의 개수 출력
        public int size() {
            return top + 1;
        }

        // 4: 스택이 비어있으면 1, 아니면 0 출력
        public int isEmpty() {
            return (top == -1) ? 1 : 0;
        }

        // 5: 맨 위의 정수를 출력, 비었으면 -1
        public int peek() {
            if (isEmpty() == 1) {
                return -1;
            }
            return stack[top];
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        // 최대 N번의 push가 일어날 수 있으므로 크기를 N으로 설정
        MyStack myStack = new MyStack(N);

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int command = Integer.parseInt(st.nextToken());

            switch (command) {
                case 1:
                    int x = Integer.parseInt(st.nextToken());
                    myStack.push(x);
                    break;
                case 2:
                    sb.append(myStack.pop()).append('\n');
                    break;
                case 3:
                    sb.append(myStack.size()).append('\n');
                    break;
                case 4:
                    sb.append(myStack.isEmpty()).append('\n');
                    break;
                case 5:
                    sb.append(myStack.peek()).append('\n');
                    break;
            }
        }

        System.out.print(sb);
    }
}