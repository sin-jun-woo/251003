// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/MultiThreadingExample.java
package exercise;

// 여러 스레드를 동시에 실행하는 예제 클래스
public class MultiThreadingExample {

    // 프로그램의 시작점인 main 메서드
    public static void main(String[] args) {

        // 목표: 1부터 100까지의 숫자를 여러 스레드를 사용해 나누어 출력합니다.

        // 1. 세 개의 스레드를 생성합니다.
        // 각 스레드는 PrintNumberRunnable 작업을 수행하도록 설정됩니다.
        // PrintNumberRunnable은 생성자에서 받은 숫자 범위(시작, 끝)를 출력하는 역할을 합니다.

        // 첫 번째 스레드: 1부터 33까지 출력하는 작업을 맡습니다.
        Thread thread1 = new Thread(new PrintNumberRunnable(1, 33));
        // 두 번째 스레드: 34부터 66까지 출력하는 작업을 맡습니다.
        Thread thread2 = new Thread(new PrintNumberRunnable(34, 66));
        // 세 번째 스레드: 67부터 100까지 출력하는 작업을 맡습니다.
        Thread thread3 = new Thread(new PrintNumberRunnable(67, 100));

        // 2. 생성된 스레드들을 실행합니다.
        // start() 메서드가 호출되면, 각 스레드는 독립적으로 PrintNumberRunnable의 run() 메서드를 실행하기 시작합니다.
        // 운영체제의 스케줄러에 따라 스레드들이 번갈아 가며 실행되므로,
        // 출력되는 숫자의 순서는 실행할 때마다 달라질 수 있습니다. (예: 1 34 67 2 35 3 68 ...)
        thread1.start();
        thread2.start();
        thread3.start();
    }
}
