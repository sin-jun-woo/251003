package exercise.builder;

// 빌더 패턴의 사용법을 보여주기 위한 테스트 클래스입니다.
public class BuilderTest {

    // 자바 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args){
        // --- 빌더 패턴 적용 전 ---
        // 일반적인 생성자를 사용하여 User 객체를 생성합니다.
        // 이 방식은 매개변수의 순서를 정확히 지켜야 하고, 매개변수가 많아지면 어떤 값이 어떤 필드에 해당하는지 파악하기 어렵습니다.
        User user1 = new User("John", "Doe", 30, "johndoe@example.com");

        // 생성된 user1 객체의 정보를 출력합니다.
        System.out.println("적용 전 User: " + user1);

        // --- 빌더 패턴 적용 후 ---
        // User 클래스 내부에 있는 UserBuilder를 사용하여 객체를 생성합니다.
        User user2 = new User.UserBuilder()
                .lastName("Doe") // 각 메서드는 어떤 필드를 설정하는지 이름으로 명확히 알 수 있습니다.
                .firstName("John") // 메서드 호출 순서가 중요하지 않아 유연합니다.
                .email("johndoe@example.com")
                .age(30)
                .build(); // 마지막에 build() 메서드를 호출하여 최종 User 객체를 생성합니다.

        // 빌더 패턴으로 생성된 user2 객체의 정보를 출력합니다.
        System.out.println("적용 후 User: " + user2);

    }
}