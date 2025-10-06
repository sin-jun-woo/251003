// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/ListUtils.java
package exercise;

import java.util.List;

// 리스트 관련 유틸리티 메서드를 모아놓은 클래스
public class ListUtils {

    /**
     * 고객 리스트에 새로운 고객을 추가하는 정적(static) 메서드입니다.
     * 'synchronized' 키워드가 사용되어 이 메서드는 한 번에 하나의 스레드만 실행할 수 있습니다.
     * 이를 통해 여러 스레드가 동시에 customerList에 접근하여 데이터를 추가할 때 발생할 수 있는
     * 동시성 문제(예: 데이터 깨짐, 리스트 상태 불일치)를 방지합니다.
     *
     * @param customerList 고객 정보를 담고 있는 공유 리스트
     * @param newCustomer  새로 추가할 고객 정보 객체
     */
    public synchronized static void addList(List<Customer> customerList, Customer newCustomer) {
        // 전달받은 customerList에 newCustomer 객체를 추가합니다.
        customerList.add(newCustomer);
    }
}
