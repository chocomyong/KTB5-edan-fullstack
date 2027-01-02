


enum Size {GRANDE, VENTI}
enum Drinktype {ICE, HOT}


public class Drink extends Menu {
    Size size;
    Drinktype drinktype;
    static final int add_size_price = 1000;

    //    int temperature_type;
    Drink(int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype) {
        super(menu_ID, menu_name, menu_price);
        this.size = size;
        this.drinktype = drinktype;
    }

    @Override
    void printMenu() {
        System.out.println("[SYSTEM] 메뉴 : " + getMenuName()
                + " | 가격 : " + getTotalPrice()
                + " | 옵션 : " + drinktype
                + " | 사이즈 : " + size
                + " | 수량 : " + getQuantity());
    }
    @Override
    int getUnitPrice(){
        if(size == Size.VENTI) return super.getUnitPrice() + add_size_price;
        return super.getUnitPrice();
    }


}
