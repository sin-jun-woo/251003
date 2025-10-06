// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/PrintNumberRunnable.java
package exercise;

// Runnable 인터페이스를 구현하여 스레드가 실행할 작업을 정의하는 클래스
public class PrintNumberRunnable implements Runnable {

    // 숫자를 출력할 시작 값
    int start;
    // 숫자를 출력할 마지막 값
    int end;

    /**
     * 생성자: 출력할 숫자의 시작과 끝 범위를 지정받아 초기화합니다.
     * @param start 시작 숫자
     * @param end   끝 숫자
     */
    public PrintNumberRunnable(int start, int end) {
        this.start = start;
        this.end = end;
    }

    /**
     * 스레드가 시작될 때 실제로 실행되는 메서드입니다.
     * run() 메서드가 호출되면, 생성자에서 지정한 범위의 숫자를 순서대로 출력합니다.
     */
    @Override
    public void run() {
        // for 루프를 사용하여 start부터 end까지 1씩 증가하며 반복합니다.
        for (int i = start; i <= end; i++) {
            // 현재 숫자(i)와 공백 한 칸을 콘솔에 출력합니다.
            // println이 아닌 print를 사용했기 때문에 숫자들이 한 줄에 연달아 출력됩니다.
            System.out.print(i + " ");
        }
    }
}
