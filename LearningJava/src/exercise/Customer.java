// /Users/shin-junwoo/슈퍼코딩/코드 설명/251003/LearningJava/src/exercise/Customer.java
package exercise;

import java.io.Serializable;
import java.util.Objects;

// 고객 정보를 나타내는 클래스.
// Serializable 인터페이스를 구현하여 이 객체가 파일에 저장되거나 네트워크를 통해 전송될 수 있음을 명시합니다.
// (ObjectInputStream/ObjectOutputStream을 사용하기 위해 필요합니다.)
public class Customer implements Serializable {

    // 직렬화/역직렬화 과정에서 클래스의 버전을 확인하기 위한 고유 ID입니다.
    private final long serialVersionUID= 1L;
    
    // 속성(Fields)

    // 모든 Customer 객체가 공유하는 static 변수. 고객 ID를 자동으로 생성하는 데 사용됩니다.
    // (주의: 이 방식은 멀티스레드 환경에서 동시성 문제를 일으킬 수 있습니다.)
    static int serialNums = 1;

    protected String customerID;      // 고객 아이디
    protected String name;            // 고객 이름
    protected String customerGrade;   // 고객 등급

    protected int bonusPoint;         // 보너스 포인트
    protected double bonusPointRatio; // 보너스 포인트 적립률

    // 행위(Methods)

    /**
     * 구매 금액에 따라 보너스 포인트를 계산하고 적립합니다.
     * @param price 구매 금액
     * @return 원래 구매 금액 (할인이 적용되는 하위 클래스에서 오버라이드될 수 있음)
     */
    public int calculatePrice(int price){
        this.bonusPoint += price * bonusPointRatio;
        return price;
    }

    // 기본 생성자. 외부에서 직접 사용하기보다는 상속을 위해 존재할 수 있습니다.
    Customer(){}

    /**
     * 고객 아이디와 이름을 직접 지정하여 객체를 생성하는 생성자입니다.
     * @param customerID 고객 아이디
     * @param name 고객 이름
     */
    public Customer(String customerID, String name) {
        // 아래의 Customer(String name) 생성자를 먼저 호출하여 기본 초기화를 수행합니다.
        this(name);
        // 그 다음, 자동으로 생성된 customerID를 매개변수로 받은 customerID로 덮어씁니다.
        this.customerID = customerID;
    }

    /**
     * 이름만으로 고객 객체를 생성하는 주된 생성자입니다.
     * 고객 아이디는 자동으로 부여되고, 등급과 보너스 관련 정보는 기본값으로 초기화됩니다.
     * @param name 고객 이름
     */
    public Customer(String name){
        // static 변수인 serialNums를 사용하여 "Customer1", "Customer2"와 같은 형식의 ID를 생성합니다.
        this.customerID = "Customer" + serialNums++;
        this.name = name;
        this.customerGrade = "SILVER"; // 기본 등급
        this.bonusPointRatio = 0.01;   // 기본 적립률 (1%)
        this.bonusPoint = 0;           // 초기 보너스 포인트
    }

    /**
     * 고객 정보를 콘솔에 출력하는 메서드입니다.
     */
    public void printMyInfo(){
        System.out.printf("Customer(customerId=%s, name=%s, customerGrade=%s, bonusPoint=%d)\n",
                this.customerID, this.name, this.customerGrade, this.bonusPoint);
    }

    /**
     * 객체를 문자열로 표현할 때 호출되는 메서드입니다. (예: System.out.println(customer))
     * @return 고객 정보를 담은 문자열
     */
    @Override
    public String toString() {
        return String.format("Customer(customerId=%s, name=%s, customerGrade=%s, bonusPoint=%d)",
                this.customerID, this.name, this.customerGrade, this.bonusPoint);
    }

    /**
     * 두 객체가 동일한지 비교하는 메서드입니다.
     * 여기서는 customerID가 같으면 같은 고객으로 판단합니다.
     * @param obj 비교할 객체
     * @return 동일하면 true, 아니면 false
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == null){
            return false;
        }
        if (obj instanceof Customer){
            Customer customer = (Customer) obj;
            // customerID를 비교하여 동일성을 판단합니다.
            return customer.customerID == this.customerID;
        }
        return false;
    }

    /**
     * 객체의 해시 코드를 반환하는 메서드입니다.
     * equals()를 오버라이드할 때 함께 오버라이드하는 것이 일반적입니다.
     * 주로 HashMap, HashSet과 같은 컬렉션에서 객체를 효율적으로 관리하기 위해 사용됩니다.
     * @return customerID 기반으로 생성된 해시 코드
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(this.customerID);
    }
}
