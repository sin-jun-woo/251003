// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/strategy/DiscountStrategy.java
package exercise.strategy;

/**
 * 할인 계산 전략에 대한 공통 규약(contract)을 정의하는 인터페이스입니다.
 * 이 인터페이스를 구현하는 모든 클래스는 '할인 계산'이라는 동일한 목적을 가지지만,
 * 각기 다른 방식으로 할인 로직을 구현하게 됩니다.
 * 이것이 전략 패턴의 핵심입니다.
 */
public interface DiscountStrategy {

    /**
     * 주어진 금액에 대해 할인 금액을 계산하여 반환합니다.
     * 이 메서드의 구체적인 계산 방식은 이 인터페이스를 구현하는 각각의 클래스(전략)에 의해 결정됩니다.
     *
     * @param amount 원본 구매 금액
     * @return 계산된 할인 금액
     */
    double calculateDiscount(double amount);
}
