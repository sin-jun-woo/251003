// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/RequestHandler.java
package exercise;

import java.io.*;
import java.net.Socket;
import java.util.List;

/**
 * 클라이언트의 요청을 개별 스레드에서 처리하는 Runnable 클래스입니다.
 * 각 RequestHandler 인스턴스는 하나의 클라이언트 연결을 담당합니다.
 */
public class RequestHandler implements Runnable{

    // 이 핸들러가 통신할 클라이언트 소켓
    private Socket clientSocket;
    // 모든 스레드가 공유하는 고객 대기 명단 리스트
    private List<Customer> customerList;

    /**
     * RequestHandler의 생성자입니다.
     * @param clientSocket 연결된 클라이언트의 소켓
     * @param customerList 모든 스레드가 공유하는 고객 리스트
     */
    public RequestHandler(Socket clientSocket, List<Customer> customerList) {
        this.clientSocket = clientSocket;
        this.customerList = customerList;
    }

    /**
     * 스레드가 시작될 때 실행되는 메인 로직입니다.
     */
    @Override
    public void run() {

        // try-with-resources를 사용하면 더 간결하게 리소스를 관리할 수 있지만,
        // 여기서는 각 단계를 명확히 보여주기 위해 개별적으로 처리합니다.
        try {
            // 현재 스레드가 어떤 클라이언트를 처리하는지 서버 콘솔에 출력합니다.
            System.out.println("클라이언트가 접속하였습니다.");

            // 1. 클라이언트로부터 데이터를 받기 위한 스트림을 설정합니다.
            // clientSocket.getInputStream()으로 원시 바이트 스트림을 얻습니다.
            InputStream clientInputstream = clientSocket.getInputStream();
            // ObjectInputStream으로 감싸서 Java 객체를 직접 읽을 수 있도록 합니다.
            ObjectInputStream objectInputStream = new ObjectInputStream(clientInputstream);

            // 2. 클라이언트로 데이터를 보내기 위한 스트림을 설정합니다.
            // clientSocket.getOutputStream()으로 원시 바이트 스트림을 얻습니다.
            OutputStream serverOutputStream = clientSocket.getOutputStream();
            // PrintWriter로 감싸서 텍스트 데이터를 쉽게 보낼 수 있도록 합니다.
            // 'true' 옵션(autoFlush)은 println() 호출 시 자동으로 버퍼를 비우게 합니다.
            PrintWriter printWriter = new PrintWriter(serverOutputStream, true);

            // 3. 클라이언트로부터 Customer 객체를 읽어옵니다.
            // readObject()는 객체가 도착할 때까지 대기(blocking)합니다.
            Customer customer = (Customer) objectInputStream.readObject();

            // 4. 공유 리스트에 읽어온 Customer 객체를 추가합니다.
            // (주의: 이 부분은 여러 스레드가 동시에 customerList에 접근하므로 동시성 문제가 발생할 수 있습니다.)
            // ListUtils.addList는 customerList.add(customer)와 유사한 작업을 수행할 것으로 추정됩니다.
            ListUtils.addList(customerList, customer);
            // 어떤 스레드가 어떤 고객을 추가했는지 서버 콘솔에 로그를 남깁니다.
            System.out.println("Thread " + Thread.currentThread().getName() + " : " + customer + "가 대기명단에 추가되었습니다.");

            // 5. 처리 결과를 클라이언트에게 다시 보냅니다.
            // 현재 고객 대기 명단 전체를 문자열로 변환하여 클라이언트에게 전송합니다.
            printWriter.println("현재 고객대기명단은: " + customerList);

            // 6. 통신이 끝났으므로 클라이언트 소켓을 닫습니다.
            clientSocket.close();
        } catch (ClassNotFoundException e) {
            // readObject()가 예상치 못한 클래스 타입을 받았을 때 발생하는 예외입니다.
            e.printStackTrace();
        } catch (IOException e) {
            // 스트림을 읽고 쓰거나 소켓을 다루는 과정에서 입출력 오류가 발생했을 때의 예외입니다.
            e.printStackTrace();
        }

    }
}
