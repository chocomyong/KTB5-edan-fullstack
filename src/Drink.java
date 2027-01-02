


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
    // calculcate size
    void calSize(int sizeCount){
        Size selsize = Size.values()[sizeCount];
        if(sizeCount > 0){
            System.out.println("[SYSTEM] 선택한 "+selsize+" 사이즈의 추가 금액은 "+add_size_price+"원 입니다.");
            menu_price+=add_size_price;
        }
    }
    @Override
    int getUnitPrice(){
        if(size == Size.VENTI) return super.getUnitPrice() + add_size_price;
        return super.getUnitPrice();
    }


}
