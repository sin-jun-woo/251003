// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/JavaMultiThreadingIssue.java
package exercise;

// 멀티스레딩 환경에서 발생할 수 있는 문제를 보여주는 예제 클래스
public class JavaMultiThreadingIssue {

    // 프로그램의 시작점인 main 메서드
    public static void main(String[] args) {

        // 1. 공유 자원 생성
        // Counter 객체는 여러 스레드가 공유하게 될 숫자 카운터입니다.
        // 단 하나의 인스턴스만 생성됩니다.
        Counter counter = new Counter();

        // 2. 세 개의 스레드 생성
        // 각 스레드는 'IncrementRunnable'이라는 작업을 수행합니다.
        // 중요한 점은 세 스레드 모두 동일한 'counter' 객체의 참조를 공유한다는 것입니다.
        // 따라서 세 스레드 모두 같은 카운터를 증가시키려고 시도하게 됩니다.
        Thread thread1 = new Thread(new IncrementRunnable(counter));
        Thread thread2 = new Thread(new IncrementRunnable(counter));
        Thread thread3 = new Thread(new IncrementRunnable(counter));

        // 3. 스레드 실행
        // start() 메서드를 호출하여 세 개의 스레드를 거의 동시에 실행시킵니다.
        // 이 스레드들은 이제 비동기적으로 'counter'의 값을 증가시키는 작업을 시작합니다.
        thread1.start();
        thread2.start();
        thread3.start();

        // (참고) 이 코드에는 스레드 작업이 끝날 때까지 기다리거나(join),
        // 최종 카운터 값을 출력하는 부분이 없습니다.
        // 이 코드의 목적은 여러 스레드가 동기화 없이 공유 자원에 접근하는 상황 자체를 만드는 것입니다.
    }
}

/**
 * (가상) Counter 클래스:
 * 내부에 int count; 와 같은 변수를 가지고 있고,
 * count를 1 증가시키는 increment() 메서드를 가질 것으로 추정됩니다.
 * 만약 increment() 메서드가 동기화(synchronized) 처리되어 있지 않다면,
 * 여러 스레드가 동시에 값을 읽고, 증가시키고, 쓰는 과정에서 일부 연산이 누락될 수 있습니다.
 */
// class Counter {
//     int count = 0;
//     public void increment() {
//         count++; // 이 연산은 원자적(atomic)이 아님
//     }
// }

/**
 * (가상) IncrementRunnable 클래스:
 * Runnable 인터페이스를 구현하며, run() 메서드 안에서
 * 반복문을 통해 Counter 객체의 increment() 메서드를 여러 번 호출할 것으로 추정됩니다.
 */
// class IncrementRunnable implements Runnable {
//     private Counter counter;
//     public IncrementRunnable(Counter counter) { this.counter = counter; }
//     @Override
//     public void run() {
//         for (int i = 0; i < 1000; i++) {
//             counter.increment();
//         }
//     }
// }
