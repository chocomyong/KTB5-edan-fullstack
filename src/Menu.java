

public class Menu {
    //static final String brand = "edan's coffee";
    static final int maxSize = 1; // size 두개 (GRANDE, VENTI)
    static final int maxMenu = 10; // 메뉴 10개

    private int quantity = 1;

    // 하위 클래스에 공통된 메뉴 이름, 가격
    private int menu_ID;
    private String menu_name;
    private int menu_price;

    Menu(int menu_ID, String menu_name, int menu_price) {
        this.menu_ID = menu_ID;
        this.menu_name = menu_name;
        this.menu_price = menu_price;
    }
    void printMenu() {
        System.out.println("[SYSTEM] 메뉴 : " + menu_name
                + " | 가격 : " + getTotalPrice()
                + " | 수량 : " + quantity);
    }
    // 단위 메뉴 가격
    int getUnitPrice(){
        return menu_price;
    }

    // 옵션 적용한 단위 메뉴 총 가격
    int getTotalPrice(){
        return getUnitPrice() * quantity;
    }

    int getQuantity(){
        return quantity;
    }
    void setQuantity(int q){
        quantity = q;
    }
    int getMenuID(){
        return menu_ID;
    }
    String getMenuName(){
        return menu_name;
    }
    int getMenuPrice(){
        return menu_price;
    }


}