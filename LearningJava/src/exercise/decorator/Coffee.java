package exercise.decorator;

// 'Coffee' 클래스는 'Beverage' 인터페이스를 구현하는 구체적인 컴포넌트(Concrete Component)입니다.
// 데코레이터 패턴에서 장식(decoration)이 시작되는 가장 기본이 되는 객체입니다.
public class Coffee implements Beverage {

    // 음료에 대한 설명을 반환하는 메서드입니다.
    // 기본 객체이므로, "Coffee"라는 자신의 이름만 반환합니다.
    @Override
    public String getDescription() {
        return "Coffee";
    }

    // 음료의 가격을 반환하는 메서드입니다.
    // 기본 커피의 가격인 5.0을 반환합니다.
    @Override
    public double cost() {
        return 5.0;
    }
}