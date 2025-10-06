// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/Counter.java
package exercise;

// 여러 스레드에서 공유될 숫자 카운터를 정의하는 클래스
public class Counter {
    // 카운터의 현재 값을 저장하는 private 변수. 0으로 초기화됩니다.
    private int count = 0;

    /**
     * count 변수의 값을 1 증가시키는 메서드입니다.
     * 'synchronized' 키워드가 사용되어, 이 메서드는 한 번에 오직 하나의 스레드만 실행할 수 있습니다.
     * 어떤 스레드가 이 메서드를 실행하는 동안 다른 스레드가 이 메서드를 호출하면,
     * 먼저 실행 중인 스레드가 끝날 때까지 대기해야 합니다.
     * 이를 통해 'count++' 연산(읽기-증가-쓰기)이 중간에 방해받지 않고 원자적으로(atomic) 처리되도록 보장하여,
     * 경쟁 상태(Race Condition)를 방지합니다.
     */
    public synchronized void increment() {
        count++;
    }

    /**
     * 현재 count 값을 반환하는 메서드입니다.
     * @return 현재 카운터 값
     */
    public int getCount() {
        return count;
    }
}
