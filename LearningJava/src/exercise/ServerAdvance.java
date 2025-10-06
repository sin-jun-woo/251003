// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/ServerAdvance.java
package exercise;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

// 여러 클라이언트의 요청을 동시에 처리하는 서버 클래스
public class ServerAdvance {

    // 프로그램의 시작점인 main 메서드
    public static void main(String[] args) {

        // 여러 클라이언트 스레드가 공유할 고객 정보 리스트를 생성합니다.
        // (참고: ArrayList는 스레드에 안전하지 않으므로, 동시성 문제가 발생할 수 있습니다.)
        List<Customer> customerList = new ArrayList<>();

        // try-with-resources 구문을 사용하여 서버 소켓을 생성하고 자동으로 닫히도록 합니다.
        // 포트 번호 1234로 서버를 엽니다.
        try(ServerSocket serverSocket = new ServerSocket(1234);
        ){
            // 서버가 성공적으로 시작되었음을 콘솔에 출력합니다.
            // Thread.currentThread().getName()은 현재 실행 중인 스레드(여기서는 'main' 스레드)의 이름을 반환합니다.
            System.out.println("Thread " + Thread.currentThread().getName() + " : " + "서버가 시작되었습니다.");

            // 무한 루프를 돌면서 클라이언트의 접속을 계속 기다립니다.
            while(true) {
                try {
                    // serverSocket.accept()는 클라이언트가 접속할 때까지 대기(blocking)합니다.
                    // 클라이언트가 접속하면, 통신을 위한 새로운 Socket 객체를 생성하여 반환합니다.
                    Socket clientSocket = serverSocket.accept();

                    // 클라이언트의 요청을 처리할 새로운 스레드를 생성합니다.
                    // RequestHandler는 실제 요청 처리 로직을 담고 있는 Runnable 객체입니다. (해당 클래스는 이 파일에 없음)
                    // 생성자에 클라이언트와 통신할 소켓(clientSocket)과 공유 데이터(customerList)를 전달합니다.
                    Thread request = new Thread(new RequestHandler(clientSocket, customerList));
                    
                    // 생성된 스레드를 실행합니다. 이 호출로 인해 RequestHandler의 run() 메서드가 실행됩니다.
                    request.start();

                } catch (IOException e) {
                    // 클라이언트 접속을 받는 과정(accept)에서 오류가 발생하면 예외를 던집니다.
                    throw new RuntimeException(e);
                }
            }
        } catch (IOException e) {
            // 서버 소켓을 생성하는 과정에서 오류가 발생하면 스택 트레이스를 출력합니다.
            e.printStackTrace();
        }

    }
}
