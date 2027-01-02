public class Coffee extends Drink {
    private static final int shotprice = 500;
    static final int maxShot = 4;
    int shotCount;


    Coffee(int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype, int shotCount) {
        super(menu_ID, menu_name, menu_price, size, drinktype);
        this.shotCount = shotCount;
    }
    int getShotCount(){
        return shotCount;
    }
    @Override
    void printMenu() {
        System.out.println("[SYSTEM] 메뉴 : " + super.getMenuName()
                + " | 가격 : " + getTotalPrice()
                + " | 수량 : " + super.getQuantity()
                + " | 옵션 : " + drinktype
                + " | 사이즈 : " + size
                + " | 샷 추가 : " + shotCount);
    }
    // Coffee -> Drink -> Mneu
    @Override
    int getUnitPrice(){
        return super.getUnitPrice() + (shotCount * shotprice);
    }

}