package exercise.singleton;

// 이 클래스는 싱글톤 패턴을 사용하지 않았을 때 발생할 수 있는 문제를 보여주기 위한 테스트 클래스입니다.
public class FileWriterExampleTest {
    // 자바 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args) {
        // 첫 번째 스레드를 생성합니다.
        Thread thread1 = new Thread( () -> {
            // 'test.txt' 파일을 다루는 새로운 FileWriterExample 객체를 생성합니다.
            // 싱글톤이 아니므로, new 키워드를 통해 새로운 인스턴스를 만듭니다.
            FileWriterExample writer = new FileWriterExample("src/exercise/singleton/test.txt");
            // 생성된 객체를 사용해 파일에 메시지를 씁니다.
            writer.writeToFile("Thread 1: Message 1");
            writer.writeToFile("Thread 1: Message 2");
        });

        // 두 번째 스레드를 생성합니다.
        Thread thread2 = new Thread(() -> {
            // 여기서도 'test.txt' 파일을 다루는 또 다른 새로운 FileWriterExample 객체를 생성합니다.
            // 이 객체는 thread1의 writer 객체와는 완전히 다른 인스턴스입니다.
            FileWriterExample writer = new FileWriterExample("src/exercise/singleton/test.txt");
            writer.writeToFile("Thread 2: Message 3");
            writer.writeToFile("Thread 2: Message 4");
        });

        // 세 번째 스레드를 생성합니다.
        Thread thread3 = new Thread(() -> {
            // 이 스레드 역시 'test.txt' 파일을 다루는 별개의 FileWriterExample 객체를 생성합니다.
            FileWriterExample writer = new FileWriterExample("src/exercise/singleton/test.txt");
            // 이 코드는 thread2와 동일한 메시지를 쓰도록 되어 있습니다.
            writer.writeToFile("Thread 2: Message 3");
            writer.writeToFile("Thread 2: Message 4");
        });

        // 생성된 세 개의 스레드를 동시에 실행 시작합니다.
        thread1.start();
        thread2.start();
        thread3.start();
        // 각 스레드가 별도의 파일 핸들(FileWriter)을 가지고 동일한 파일에 쓰려고 시도하므로,
        // 운영체제와 JVM 스케줄링에 따라 파일의 최종 내용이 예상과 다르게 덮어써지거나 섞일 수 있습니다.
        // 이는 '경쟁 상태(Race Condition)'의 한 예입니다.
    }
}