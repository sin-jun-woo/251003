// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/strategy/NewCustomerDiscountStrategy.java
package exercise.strategy;

// '할인 전략'이라는 공통 인터페이스(DiscountStrategy)를 구현하는 구체적인 전략 클래스입니다.
// 이 클래스는 '신규 가입자 할인' 정책을 담당합니다.
public class NewCustomerDiscountStrategy implements DiscountStrategy {
    /**
     * DiscountStrategy 인터페이스에 정의된 할인 계산 메서드를 실제로 구현합니다.
     * 신규 가입자 할인 정책은 구매 금액의 20%를 할인해 줍니다.
     *
     * @param amount 원본 구매 금액
     * @return 계산된 할인 금액 (원본 금액의 20%)
     */
    @Override
    public double calculateDiscount(double amount) {
        // 입력된 금액(amount)에 0.2를 곱하여 20% 할인 금액을 계산하고 반환합니다.
        return amount * 0.2; // 20% 할인
    }
}
