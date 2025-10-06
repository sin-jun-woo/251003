package exercise.decorator;

// 'Sugar' 클래스는 'BeverageDecorator'를 상속받는 구체적인 데코레이터(Concrete Decorator)입니다.
// 이 클래스는 기존 음료(Beverage)에 '설탕'이라는 추가적인 요소를 동적으로 추가하는 역할을 합니다.
public class Sugar extends BeverageDecorator {

    // 생성자입니다.
    // 장식할(감쌀) 음료 객체(beverage)를 매개변수로 받습니다.
    public Sugar(Beverage beverage) {
        // 부모 클래스인 BeverageDecorator의 생성자를 호출하여,
        // 감싸고 있는 음료 객체를 내부에 저장합니다.
        super(beverage);
    }

    // 음료에 대한 설명을 반환하는 메서드를 재정의(Override)합니다.
    @Override
    public String getDescription() {
        // super.getDescription()을 통해 자신이 감싸고 있는 음료의 기존 설명을 먼저 가져온 후,
        // ", Sugar"라는 설명을 덧붙여서 반환합니다.
        // 예: "Espresso"가 감싸진 경우 -> "Espresso, Sugar"가 됩니다.
        return super.getDescription() + ", Sugar";
    }

    // 음료의 총 가격을 계산하는 메서드를 재정의(Override)합니다.
    @Override
    public double cost() {
        // super.cost()를 통해 자신이 감싸고 있는 음료의 기존 가격을 먼저 가져온 후,
        // 설탕의 가격인 0.3을 더해서 반환합니다.
        return super.cost() + 0.3;
    }
}
