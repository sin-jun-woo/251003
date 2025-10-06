// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/IncrementRunnable.java
package exercise;

// Runnable 인터페이스를 구현하여, 스레드가 실행할 작업을 정의하는 클래스
class IncrementRunnable implements Runnable {
    // 여러 스레드가 공유할 Counter 객체
    private Counter counter;

    /**
     * 생성자: 작업을 수행할 때 사용할 공유 Counter 객체를 전달받습니다.
     * @param counter 모든 스레드가 공유하는 카운터 인스턴스
     */
    public IncrementRunnable(Counter counter) {
        this.counter = counter;
    }

    /**
     * 스레드가 시작될 때 실제로 실행되는 메서드입니다.
     */
    @Override
    public void run() {
        // for 루프를 사용하여 counter의 값을 1000번 증가시킵니다.
        for (int i = 0; i < 1000; i++) {
            try {
                // 1밀리초(0.001초) 동안 스레드를 잠시 멈춥니다.
                // 이 작은 지연은 운영체제가 다른 스레드로 실행을 전환할 기회를 만들어,
                // 여러 스레드가 counter.increment()에 동시에 접근하려는 상황(경쟁 상태)을
                // 더 쉽게 발생시키기 위한 의도적인 코드입니다.
                Thread.sleep(1);
            } catch (InterruptedException e) {
                // 스레드가 자는(sleep) 동안 다른 스레드가 방해(interrupt)하면 발생하는 예외입니다.
                e.printStackTrace();
            }
            // 공유 자원인 counter의 값을 1 증가시킵니다.
            counter.increment();
            // 현재 카운터 값을 출력합니다. 여러 스레드가 동시에 실행되므로
            // 출력되는 숫자의 순서는 예측하기 어렵습니다.
            System.out.println("Count: " + counter.getCount());
        }
    }
}
