package exercise.decorator;

// 이 클래스는 데코레이터 패턴의 '추상 데코레이터(Abstract Decorator)' 역할을 합니다.
// 모든 구체적인 데코레이터(Milk, Sugar, Cream 등)는 이 클래스를 상속받아야 합니다.
// 'abstract'로 선언되어 이 클래스 자체로는 객체를 생성할 수 없습니다.
public abstract class BeverageDecorator implements Beverage {
    // 1. 자신이 감싸고(장식하고) 있는 음료(Beverage) 객체를 저장하기 위한 변수입니다.
    //    이 변수는 Beverage 타입이므로, 기본 음료(Coffee)가 될 수도 있고,
    //    이미 다른 데코레이터에 의해 감싸진 음료가 될 수도 있습니다.
    protected Beverage beverage;

    // 2. 생성자입니다.
    //    장식할 음료 객체를 매개변수로 받아 내부의 beverage 변수에 할당합니다.
    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    // 3. 설명을 반환하는 메서드입니다.
    //    기본적으로는 자신이 감싸고 있는 음료의 설명을 그대로 반환합니다.
    //    자식 클래스(구체적인 데코레이터)들은 이 메서드를 재정의(Override)하여
    //    자신만의 설명을 덧붙이게 됩니다.
    @Override
    public String getDescription() {
        return beverage.getDescription();
    }

    // 4. 가격을 계산하는 메서드입니다.
    //    설명과 마찬가지로, 기본적으로는 감싸고 있는 음료의 가격을 그대로 반환합니다.
    //    자식 클래스들이 이 메서드를 재정의하여 자신의 가격을 더하게 됩니다.
    @Override
    public double cost() {
        return beverage.cost();
    }
}