package exercise.singleton;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterSingleton {

    // 1. 클래스의 유일한 인스턴스를 저장하기 위한 정적(static) 변수입니다.
    //    'private'으로 선언하여 외부에서 직접 접근하는 것을 막습니다.
    //    초기값은 null이며, getInstance() 메서드가 처음 호출될 때 인스턴스가 생성됩니다. (지연 초기화, Lazy Initialization)
    private static FileWriterSingleton instance = null;

    // 2. 파일에 내용을 쓰기 위한 FileWriter 객체를 저장하는 멤버 변수입니다.
    private FileWriter fileWriter;

    // 3. 생성자(Constructor)입니다.
    //    이 클래스의 객체가 생성될 때 호출됩니다.
    //    'test.txt'라는 이름의 파일을 열고, 쓸 준비를 합니다.
    public FileWriterSingleton() {
        try {
            // 파일 경로를 지정하여 FileWriter 객체를 생성합니다.
            this.fileWriter = new FileWriter("src/exercise/singleton/test.txt");
        } catch (IOException e) {
            // 파일 생성 중 오류가 발생하면 스택 트레이스를 출력합니다.
            e.printStackTrace();
        }
    }

    // 4. 이 클래스의 유일한 인스턴스를 반환하는 정적 메서드입니다.
    //    'synchronized' 키워드는 여러 스레드가 동시에 이 메서드에 접근하는 것을 막아줍니다.
    //    이를 통해 여러 스레드가 동시에 instance가 null인지 확인하고 여러 객체를 생성하는 문제를 방지합니다. (스레드 안전성 보장)
    public synchronized static FileWriterSingleton getInstance(){
        // 5. 인스턴스가 아직 생성되지 않았다면(null이라면)
        if (instance == null){
            // 6. 새로운 인스턴스를 생성하여 instance 변수에 할당합니다.
            instance = new FileWriterSingleton();
        }
        // 7. 이미 생성된 인스턴스를 반환합니다.
        return instance;
    }

    // 8. 파일에 메시지를 쓰는 메서드입니다.
    //    'synchronized' 키워드는 여러 스레드가 동시에 파일에 쓰려고 할 때,
    //    한 번에 하나의 스레드만 접근하도록 하여 내용이 섞이지 않게 보장합니다.
    public synchronized void writeToFile(String message){
        try {
            // 전달받은 메시지와 줄바꿈 문자(\n)를 파일에 씁니다.
            fileWriter.write(message + "\n");
            // 버퍼에 남아있는 내용을 즉시 파일에 쓰도록 합니다.
            fileWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 9. 파일을 닫는 메서드입니다.
    //    프로그램이 종료되기 전에 호출하여 리소스를 해제해야 합니다.
    public synchronized void closeFile(){
        try {
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}