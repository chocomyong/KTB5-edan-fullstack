

public class Menu {
    //static final String brand = "edan's coffee";
    static final int maxSize = 1; // size 두개 (GRANDE, VENTI)
    static final int maxMenu = 10; // 메뉴 10개
    int quantity = 1;

    // 하위 클래스에 공통된 메뉴 이름, 가격
    int menu_ID;
    String menu_name;
    int menu_price;

    Menu(int menu_ID, String menu_name, int menu_price) {
        this.menu_ID = menu_ID;
        this.menu_name = menu_name;
        this.menu_price = menu_price;
    }
    // calculcate menu order count
    void calMenuCount(int menucount){
        menu_price*=menucount;
    }

    void printMenu() {
        System.out.println("주문하신 메뉴는 : " + menu_name + "\n가격은 : " + getTotalPrice() + "\n");
    }
    int getUnitPrice(){
        return menu_price;
    }
    int getTotalPrice(){
        return getUnitPrice() * quantity;
    }
}