
public class OverrideTest {


    static class Burger {
        int price = 2000;

        int getPrice() {
            System.out.println("  Burger의 getPrice 실행");
            return price;
        }

        int totalA() { return price * 3; }         // 변수

        int totalB() {                             // 메서드
            System.out.println("  나는 " + this.getClass().getSimpleName());
            return getPrice() * 3;
        }
    }

    static class CheeseBurger extends Burger {
        @Override
        int getPrice() {
            System.out.println("  CheeseBurger의 getPrice 실행");
            return super.getPrice() + 500;
        }
    }

    public static void main(String[] args) {
        Burger b = new CheeseBurger();             // 실험 2에서 바꿀 곳

        System.out.println("[A] 변수");
        System.out.println("  결과 " + b.totalA());

        System.out.println("[B] 메서드");
        System.out.println("  결과 " + b.totalB());
    }
}
