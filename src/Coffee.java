public class Coffee extends Drink {
    private static final int shotprice = 500;
    static final int maxShot = 4;
    int shotCount;


    Coffee(int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype, int shotCount) {
        super(menu_ID, menu_name, menu_price, size, drinktype);
        this
                .shotCount = shotCount;
    }
    @Override
    void printMenu() {
        System.out.println("[SYSTEM] 메뉴 : " + menu_name
                + " | 가격 : " + getTotalPrice()
                + " | 옵션 : " + drinktype
                + " | 사이즈 : " + size
                + " | 수량 : " + quantity
                + " | 샷 추가 : " + shotCount);
    }

    // Coffee -> Drink -> Mneu
    @Override
    int getUnitPrice(){
        return super.getUnitPrice() + (shotCount * shotprice);
    }

//    // calculcate shot
//    void calShot(int shotCount) {
//        if (shotCount > 0) { // 추가된 샷이 있다면
//            menu_price = menu_price + shotCount * shotprice;
//            System.out.println("[SYSTEM] 추가된 샷 계산 : " + menu_price + "원 ");
//
//        } else {
//            System.out.println("[SYSTEM] 추가된 샷 없음");
//        }
//    }


}