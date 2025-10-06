package exercise.decorator;

// 데코레이터 패턴을 테스트하기 위한 메인 클래스입니다.
public class OrderCoffee {
    // 자바 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args){

        // 1. 기본 음료(Concrete Component)인 Coffee 객체를 생성합니다.
        Beverage coffee = new Coffee();
        // 생성된 기본 커피의 설명과 가격을 출력합니다.
        System.out.println(coffee.getDescription() + ": $" + coffee.cost());

        // 2. 기본 커피(coffee)를 Milk 데코레이터로 감쌉니다.
        //    이제 coffeeWithMilk는 우유가 추가된 커피의 상태와 행동을 갖게 됩니다.
        Beverage coffeeWithMilk = new Milk(coffee);
        // 우유가 추가된 커피의 설명과 가격을 출력합니다.
        // getDescription()과 cost()는 Milk와 Coffee의 내용이 조합되어 반환됩니다.
        System.out.println(coffeeWithMilk.getDescription() + ": $" + coffeeWithMilk.cost());

        // 3. 우유가 추가된 커피(coffeeWithMilk)를 다시 Sugar 데코레이터로 감쌉니다.
        //    데코레이터는 이렇게 중첩하여 사용할 수 있습니다.
        Beverage coffeeWithMilkWithSugar = new Sugar(coffeeWithMilk);
        // 우유와 설탕이 추가된 최종 커피의 설명과 가격을 출력합니다.
        System.out.println(coffeeWithMilkWithSugar.getDescription() + ": $" + coffeeWithMilkWithSugar.cost());

        // 4. 새로운 조합을 한 줄로 생성하는 예시입니다.
        //    Coffee 객체를 생성하고 -> Cream으로 감싼 후 -> 다시 Milk로 감쌉니다.
        Beverage coffeeWithCreamWithMilk = new Milk(new Cream(new Coffee()));
        // 크림과 우유가 추가된 커피의 설명과 가격을 출력합니다.
        System.out.println(coffeeWithCreamWithMilk.getDescription() + ": $" + coffeeWithCreamWithMilk.cost());
    }
}