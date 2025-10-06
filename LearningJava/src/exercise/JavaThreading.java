// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/JavaThreading.java
package exercise;

// 자바 스레드 생성 및 실행 방법을 보여주는 예제 클래스
public class JavaThreading {

    // 프로그램의 시작점인 main 메서드
    public static void main(String[] args) {

        // 스레드를 생성하는 세 가지 방법을 보여줍니다.
        // 각 스레드는 "Thread [스레드 이름]: 실행하고 있습니다." 라는 메시지를 출력하는 작업을 수행합니다.

        // 방법 1: 별도의 Runnable 구현 클래스 사용
        // myRunnable이라는 이름의 클래스를 정의하고, 그 인스턴스를 Thread 생성자에 전달합니다.
        Thread thread1 = new Thread(new myRunnable());

        // 방법 2: 익명 클래스(Anonymous Class) 사용
        // 별도의 클래스 파일 없이, new Runnable()을 통해 즉석에서 run() 메서드를 구현합니다.
        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                // 현재 실행 중인 스레드의 이름을 가져와 출력합니다.
                System.out.println("Thread " + Thread.currentThread().getName() + ": 실행하고 있습니다.");
            }
        });

        // 방법 3: 람다 표현식(Lambda Expression) 사용 (Java 8 이상)
        // 익명 클래스보다 더 간결한 문법으로 Runnable의 run() 메서드 내용을 바로 정의합니다.
        Thread thread3 = new Thread(() -> System.out.println("Thread " + Thread.currentThread().getName() + ": 실행하고 있습니다."));

        // main 스레드에서 메시지를 출력합니다.
        // 이 코드는 다른 스레드들이 시작되기 전에 실행됩니다.
        System.out.println("Thread " + Thread.currentThread().getName() + ": 실행하고 있습니다.");

        // 위에서 생성한 스레드들을 실행합니다.
        // start() 메서드가 호출되면, 각 스레드는 독립적으로 자신의 run() 메서드를 실행하기 시작합니다.
        thread1.start();
        thread2.start();
        thread3.start();

        // main 스레드에서 다시 메시지를 출력합니다.
        // 이 코드는 다른 스레드들이 실행되는 동안(또는 전후에) 실행될 수 있습니다.
        // 스레드 스케줄링에 따라 실행 순서는 매번 달라질 수 있습니다.
        System.out.println("Thread " + Thread.currentThread().getName() + ": 실행하고 있습니다.");
    }

    // 방법 1에서 사용할 Runnable 인터페이스 구현 클래스
    // static 내부 클래스로 선언되어 외부 클래스의 인스턴스 없이도 생성 가능합니다.
    static class myRunnable implements Runnable{
        // 스레드가 실행할 코드를 run() 메서드 안에 정의합니다.
        @Override
        public void run() {
            System.out.println("Thread " + Thread.currentThread().getName() + ": 실행하고 있습니다.");
        }
    }
}
