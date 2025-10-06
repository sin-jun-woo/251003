package exercise.decorator;

// 이 인터페이스는 데코레이터 패턴의 '컴포넌트(Component)' 역할을 합니다.
// 모든 기본 음료(Concrete Component)와 추가 기능(Decorator)들이 공통적으로 구현해야 할 메서드를 정의합니다.
// 이를 통해 기본 음료와 장식된 음료를 동일한 타입으로 다룰 수 있게 됩니다.
public interface Beverage {
    // 음료에 대한 설명을 반환하도록 강제하는 추상 메서드입니다.
    String getDescription();
    // 음료의 가격을 계산하여 반환하도록 강제하는 추상 메서드입니다.
    double cost();
}