package exercise.singleton;

// FileWriterSingleton 클래스를 테스트하기 위한 메인 클래스입니다.
public class FileWriterSingletonTest {
    // 자바 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args) {
        // 첫 번째 스레드를 생성합니다.
        // 스레드 내에서 실행될 작업을 람다식(lambda expression)으로 정의합니다.
        Thread thread1 = new Thread( () -> {
            // 싱글톤 패턴으로 구현된 FileWriterSingleton의 유일한 인스턴스를 가져옵니다.
            FileWriterSingleton writer = FileWriterSingleton.getInstance();
            // 가져온 인스턴스를 사용해 파일에 메시지를 씁니다.
            writer.writeToFile("Thread 1: Message 1");
            writer.writeToFile("Thread 1: Message 2");
        });

        // 두 번째 스레드를 생성합니다.
        // 이 스레드도 첫 번째 스레드와 동일한 방식으로 작업을 정의합니다.
        Thread thread2 = new Thread(() -> {
            // 여기서도 FileWriterSingleton의 유일한 인스턴스를 가져옵니다.
            // 싱글톤 패턴이 올바르게 구현되었다면, thread1의 writer와 동일한 객체여야 합니다.
            FileWriterSingleton writer = FileWriterSingleton.getInstance();
            // 동일한 인스턴스를 사용해 다른 메시지를 파일에 씁니다.
            writer.writeToFile("Thread 2: Message 3");
            writer.writeToFile("Thread 2: Message 4");
        });

        // 생성된 두 스레드를 실행합니다. 이 시점부터 두 스레드는 비동기적으로 작업을 수행합니다.
        thread1.start();
        thread2.start();

        // join: 이 주석은 원래 main 스레드가 thread1과 thread2의 작업이 끝날 때까지
        // 기다리도록 join() 메서드를 호출할 위치임을 암시합니다.
        // 예를 들어, thread1.join(); thread2.join(); 을 호출하면
        // 파일 쓰기가 모두 완료된 후 프로그램이 종료되도록 보장할 수 있습니다.
    }
}