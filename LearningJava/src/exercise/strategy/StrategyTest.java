// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/strategy/StrategyTest.java
package exercise.strategy;

// 전략 패턴을 테스트하는 메인 클래스
public class StrategyTest {
    // 프로그램의 시작점인 main 메서드
    public static void main(String[] args) {

        // 1. 컨텍스트(Context) 객체 생성
        // DiscountCalculator는 할인 계산을 수행하는 주체(컨텍스트)입니다.
        // 이 객체는 내부에 어떤 할인 전략(Strategy)을 사용할지 저장하고 있습니다.
        DiscountCalculator calculator = new DiscountCalculator();

        // 2. 첫 번째 전략 설정 및 실행
        // '신규 가입자 할인' 전략(NewCustomerDiscountStrategy)을 계산기에 설정합니다.
        calculator.setDiscountStrategy(new NewCustomerDiscountStrategy());
        // 설정된 전략에 따라 10000원에 대한 할인을 계산합니다.
        // calculator는 실제 계산 로직을 모르고, 단지 현재 설정된 전략에게 계산을 위임할 뿐입니다.
        double discount1 = calculator.calculateDiscount(10000);

        System.out.println("신규 가입자 할인 금액: " + discount1);
        // .... 어떤 상황이 벌어지고, 할인 정책을 바꿔야 할 필요가 생김 ....

        // 3. 두 번째 전략으로 교체 및 실행
        // 이제 '시즌 할인' 전략(SeasonDiscountStrategy)으로 교체합니다.
        // calculator 객체 자체는 변경되지 않고, 내부의 전략만 바뀝니다.
        calculator.setDiscountStrategy(new SeasonDiscountStrategy());
        // 같은 10000원에 대해 할인을 계산하지만, 이제는 시즌 할인 정책에 따라 계산됩니다.
        double discount2 = calculator.calculateDiscount(10000);

        System.out.println("시즌 할인 가입자 할인 금액: " + discount2);

        // .. 또 다른 상황 발생 ..
        
        // 4. 세 번째 전략으로 교체 및 실행
        // '친구 추천 할인' 전략(ReferenceFriendDiscountStrategy)으로 다시 교체합니다.
        calculator.setDiscountStrategy(new ReferenceFriendDiscountStrategy());
        // 친구 추천 할인 정책에 따라 할인 금액이 계산됩니다.
        double discount3 = calculator.calculateDiscount(10000);

        System.out.println("친구 할인 가입자 할인 금액: " + discount3);
    }
}
