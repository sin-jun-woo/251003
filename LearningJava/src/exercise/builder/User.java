package exercise.builder;

// User 데이터를 담는 클래스입니다.
public class User {
    // User의 속성들을 private 멤버 변수로 선언합니다.
    private String firstName;
    private String lastName;
    private int age;
    private String email;

    // 모든 필드를 인자로 받는 public 생성자입니다.
    // 빌더 패턴을 사용하지 않고 직접 객체를 생성할 때 사용할 수 있습니다.
    public User(String firstName, String lastName, int age, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
    }

    // 객체의 상태를 문자열로 표현하기 위해 toString() 메서드를 재정의(Override)합니다.
    // 디버깅 시 유용하게 사용됩니다.
    @Override
    public String toString() {
        return "User{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                '}';
    }

    // UserBuilder를 인자로 받는 private 생성자입니다.
    // 오직 UserBuilder의 build() 메서드 내에서만 호출됩니다.
    // 빌더에 설정된 값들을 실제 User 객체의 필드에 복사합니다.
    private User(UserBuilder userBuilder){
        this.firstName = userBuilder.firstName;
        this.lastName = userBuilder.lastName;
        this.age = userBuilder.age;
        this.email = userBuilder.email;
    }

    // User 객체 생성을 돕는 정적 내부 클래스(static nested class)입니다.
    static class UserBuilder{
        // User 클래스와 동일한 필드를 가집니다.
        // 이 필드들은 User 객체가 최종 생성되기 전까지 값을 임시로 저장하는 역할을 합니다.
        String firstName;
        String lastName;
        int age;
        String email;

        // UserBuilder의 기본 생성자입니다.
        public UserBuilder() {}

        // firstName 필드를 설정하고, 메서드 체이닝(chaining)을 위해 자기 자신(this)을 반환합니다.
        public UserBuilder firstName(String FirstName) {
            this.firstName = FirstName;
            return this;
        }
        // lastName 필드를 설정하고, 메서드 체이닝을 위해 자기 자신(this)을 반환합니다.
        public UserBuilder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        // age 필드를 설정하고, 메서드 체이닝을 위해 자기 자신(this)을 반환합니다.
        public UserBuilder age(int age) {
            this.age = age;
            return this;
        }
        // email 필드를 설정하고, 메서드 체이닝을 위해 자기 자신(this)을 반환합니다.
        public UserBuilder email(String email) {
            this.email = email;
            return this;
        }

        // 지금까지 설정된 값들을 바탕으로 최종 User 객체를 생성하여 반환합니다.
        // 내부적으로 User의 private 생성자인 User(UserBuilder)를 호출합니다.
        public User build() {
            return new User(this);
        }
    }


    // 각 필드의 값을 외부에서 읽을 수 있도록 하는 getter 메서드들입니다.
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

}