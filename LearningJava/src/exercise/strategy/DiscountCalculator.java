// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/strategy/DiscountCalculator.java
package exercise.strategy;

// 전략 패턴의 '컨텍스트(Context)' 역할을 하는 클래스입니다.
// 컨텍스트는 클라이언트가 상호작용하는 주체이며, 내부에 구체적인 전략 객체를 품고 있습니다.
public class DiscountCalculator {
    // 현재 적용할 할인 전략을 저장하는 멤버 변수입니다.
    // DiscountStrategy 인터페이스 타입으로 선언되어, 어떤 구체적인 할인 전략 클래스든 담을 수 있습니다.
    private DiscountStrategy discountStrategy;

    /**
     * 이 계산기가 사용할 할인 전략을 설정(또는 교체)하는 메서드입니다.
     * 클라이언트는 이 메서드를 통해 런타임에 할인 정책을 동적으로 변경할 수 있습니다.
     * @param discountStrategy 적용할 할인 전략 객체
     */
    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    /**
     * 실제 할인 금액 계산을 수행하는 메서드입니다.
     * 이 메서드는 직접 계산 로직을 수행하지 않고,
     * 현재 설정된 discountStrategy 객체에게 계산을 위임합니다.
     * @param amount 원본 구매 금액
     * @return 계산된 할인 금액
     */
    public double calculateDiscount(double amount) {
        // discountStrategy가 설정되어 있는지 확인합니다.
        if (discountStrategy != null) {
            // 전략이 설정되어 있다면, 해당 전략의 calculateDiscount 메서드를 호출하여 결과를 반환합니다.
            return discountStrategy.calculateDiscount(amount);
        }
        else {
            // 설정된 전략이 없다면, 할인이 없는 것으로 간주하고 0을 반환합니다.
            return 0; // 할인 없음
        }
    }
}
