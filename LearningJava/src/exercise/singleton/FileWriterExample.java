package exercise.singleton;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterExample {
    // 파일의 경로와 이름을 저장하기 위한 멤버 변수입니다.
    private String filename;

    // 생성자(Constructor)입니다.
    // 이 클래스의 객체를 생성할 때 파일 이름을 전달받아 filename 변수에 저장합니다.
    public FileWriterExample(String filename) {
        this.filename = filename;
    }

    // 파일에 메시지를 쓰는 메서드입니다.
    public void writeToFile(String message) {
        try {
            // 1. FileWriter 객체를 생성합니다. 이 작업은 메서드가 호출될 때마다 반복됩니다.
            //    - filename: 생성자에서 받은 파일 경로를 사용합니다.
            //    - true: 'append' 모드를 의미합니다. 파일의 기존 내용 끝에 새로운 내용을 추가합니다.
            //            만약 이 값이 false이거나 없으면, 파일을 새로 쓰면서 기존 내용을 덮어씁니다.
            FileWriter fileWriter = new FileWriter(filename, true);
            // 2. 전달받은 메시지와 줄바꿈 문자(\n)를 파일 버퍼에 씁니다.
            fileWriter.write(message + "\n");
            // 3. 버퍼에 있는 데이터를 실제 파일에 즉시 쓰도록 합니다.
            fileWriter.flush();
            // 4. 파일 쓰기가 끝나면 리소스를 해제하기 위해 파일을 닫습니다.
            fileWriter.close();
        } catch (IOException e) {
            // 파일 입출력 과정에서 오류가 발생하면 스택 트레이스를 출력합니다.
            e.printStackTrace();
        }
    }
}