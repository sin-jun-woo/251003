// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/Client.java
package exercise;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;

// 서버에 접속하여 데이터를 보내고 받는 클라이언트 클래스
public class Client {
    // 프로그램의 시작점인 main 메서드
    public static void main(String[] args){
        // try-with-resources 구문을 사용하여 Socket 객체를 생성합니다.
        // 이 구문이 끝나면 socket이 자동으로 닫힙니다.
        // "localhost"는 현재 내 컴퓨터를 의미하며, 1234는 서버가 열어놓은 포트 번호입니다.
        try(Socket socket = new Socket("localhost", 1234)){ // 서버에 연결

            // 1. 서버로 데이터를 보내기 위한 스트림을 설정합니다.
            // socket.getOutputStream()으로 원시 바이트 출력 스트림을 얻습니다.
            OutputStream outputStream = socket.getOutputStream();
            // ObjectOutputStream으로 감싸서 Java 객체(여기서는 Customer)를 직접 보낼 수 있도록 합니다.
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream);

            // 2. 서버로부터 데이터를 받기 위한 스트림을 설정합니다.
            // socket.getInputStream()으로 원시 바이트 입력 스트림을 얻습니다.
            InputStream inputStream = socket.getInputStream();
            // InputStreamReader를 통해 바이트 스트림을 문자 스트림으로 변환합니다.
            // BufferedReader로 감싸서 한 줄씩 효율적으로 읽을 수 있도록 합니다.
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

            // 3. 서버로 전송할 Customer 객체를 생성합니다.
            Customer customer = new Customer("ID115", "아이유");
            
            // 4. 생성한 Customer 객체를 서버로 전송합니다.
            // writeObject()는 객체를 직렬화하여 스트림으로 보냅니다.
            objectOutputStream.writeObject(customer);
            // flush()를 호출하여 버퍼에 남아있는 데이터가 즉시 전송되도록 합니다.
            objectOutputStream.flush();

            // 5. 서버로부터 응답을 받습니다.
            // readLine()은 서버가 한 줄의 문자열을 보낼 때까지 대기(blocking)합니다.
            String response = bufferedReader.readLine();
            // 받은 응답을 콘솔에 출력합니다.
            System.out.println("서버의 응답(고객대기리스트): " + response);

            // 모든 작업이 끝나면 클라이언트가 종료되었음을 알립니다.
            System.out.println("Client가 종료되었습니다.");
            
        } catch (UnknownHostException e) {
            // "localhost"와 같은 호스트 이름을 찾을 수 없을 때 발생하는 예외입니다.
            e.printStackTrace();
        } catch (IOException e) {
            // 소켓 연결이나 데이터 입출력 과정에서 오류가 발생했을 때의 예외입니다.
            e.printStackTrace();
        }
    }
}
