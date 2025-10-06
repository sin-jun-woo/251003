// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/mission/ThreeThreadsListFiller.java
package mission;

import java.util.Arrays;
import java.util.List;

// 3개의 쓰레드를 이용해 리스트를 채우는 클래스
public class ThreeThreadsListFiller {
    // 프로그램의 시작점인 main 메서드
    public static void main(String[] args) {
        // 1. 크기가 1000인 리스트를 준비합니다.
        int listSize = 1000;
        // new Integer[1000]으로 1000개의 null 값을 가진 배열을 만들고,
        // Arrays.asList()를 사용해 이 배열을 기반으로 한 List를 생성합니다.
        // 이 리스트는 모든 쓰레드가 공유하게 될 자원입니다.
        List<Integer> list = Arrays.asList(new Integer[listSize]);

        // 쓰레드 실행 전 리스트의 상태를 출력합니다.
        // 처음에는 모든 요소가 null로 채워져 있습니다.
        System.out.println("List의 길이: " + list.size());
        System.out.println("List의 내용: " + list);

        // 2. 3개의 쓰레드를 생성합니다.
        // 각 쓰레드는 동일한 list 객체를 공유하지만, 고유한 'remainder' 값(0, 1, 2)을 가집니다.
        // 'remainder'는 각 쓰레드가 담당할 리스트의 인덱스를 구분하는 데 사용됩니다.
        Thread thread1 = new Thread(new ListFillerTask(list, 0)); // 인덱스를 3으로 나눈 나머지가 0인 칸 담당
        Thread thread2 = new Thread(new ListFillerTask(list, 1)); // 인덱스를 3으로 나눈 나머지가 1인 칸 담당
        Thread thread3 = new Thread(new ListFillerTask(list, 2)); // 인덱스를 3으로 나눈 나머지가 2인 칸 담당

        // 3. 쓰레드를 실행합니다.
        // start() 메서드가 호출되면 각 쓰레드는 독립적으로 ListFillerTask의 run() 메서드를 실행하기 시작합니다.
        thread1.start();
        thread2.start();
        thread3.start();

        // 4. 쓰레드 작업 완료를 기다리지 않고 바로 리스트의 상태를 출력합니다.
        // main 쓰레드는 다른 쓰레드들이 작업을 마칠 때까지 기다리지 않기 때문에,
        // 이 시점에서는 리스트가 아직 채워지는 중이거나, 운이 좋으면 다 채워졌을 수도 있습니다.
        // (정확한 결과를 보려면 thread.join()을 사용해 작업 완료를 기다려야 합니다.)
        System.out.println("List의 길이: " + list.size());
        System.out.println("List의 내용: " + list);
    }

    // 리스트의 일부를 채우는 작업을 정의하는 Runnable 클래스
    static class ListFillerTask implements Runnable {
        private List<Integer> list; // 모든 쓰레드가 공유하는 리스트
        private int remainder;      // 이 쓰레드가 담당할 인덱스의 나머지 값 (0, 1, 또는 2)

        // 생성자: 공유할 리스트와 담당할 나머지 값을 받습니다.
        public ListFillerTask(List<Integer> list, int remainder) {
            this.list = list;
            this.remainder = remainder;
        }

        // 쓰레드가 실제로 수행할 작업을 정의하는 메서드
        @Override
        public void run() {
            // for 루프를 돌면서 자신이 맡은 인덱스를 채웁니다.
            // 시작점은 자신의 remainder 값이고, 3씩 증가하며 리스트 끝까지 순회합니다.
            // 예: remainder가 0인 쓰레드는 인덱스 0, 3, 6, 9, ... 를 담당합니다.
            //     remainder가 1인 쓰레드는 인덱스 1, 4, 7, 10, ... 를 담당합니다.
            for (int i = remainder; i < list.size(); i += 3) {
                // list.set(인덱스, 값)을 사용해 해당 인덱스의 값을 자신의 remainder 값으로 설정합니다.
                list.set(i, remainder);
            }
        }
    }
}
