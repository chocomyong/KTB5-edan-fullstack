import java.util.Scanner;

//


class Menu {
    //static final String brand = "edan's coffee";
    static final int maxSize = 1;
    static final int maxMenu = 10;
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
    // calculcate menu ordercount
    void calMenuCount(int menucount){
        menu_price*=menucount;
    }

    void printMenu() {
        System.out.println("주문하신 메뉴는 : " + menu_name + "\n가격은 : " + menu_price + "\n");
    }

}

enum Size {GRANDE, VENTI}

enum Drinktype {ICE, HOT}

class Drink extends Menu {
    Size size;
    Drinktype drinktype;
    static final int addprice = 1000;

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
            System.out.println("[SYSTEM] 선택한 "+selsize+" 사이즈의 추가 금액은 "+addprice+"원 입니다.");
            menu_price+=addprice;
        }
    }


}

class Coffee extends Drink {
    private static final int shotprice = 500;
    int shotCount;
    static final int maxShot = 4;

    Coffee(int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype, int shotCount) {
        super(menu_ID, menu_name, menu_price, size, drinktype);
        this.shotCount = shotCount;
    }

    @Override
    void printMenu() {
        System.out.println("[SYSTEM] 주문하신 메뉴는 : " + menu_name
                + "\n가격 : " + menu_price
                + "\n샷 추가 : "+ shotCount
                + "\n사이즈 : "+size
                + "\n수량 : "+quantity);
    }

    // calculcate shot
    void calShot(int shotCount) {
        if (shotCount > 0) { // 추가된 샷이 있다면
            menu_price = menu_price + shotCount * shotprice;
            System.out.println("[SYSTEM] 추가된 샷 계산 : "+menu_price+"원 ");

        } else {
            System.out.println("[SYSTEM] 추가된 샷 없음");
        }
    }

//    // calculcate size
//    void calSize(int sizeCount){
//        Size selsize = Size.values()[sizeCount];
//        if(sizeCount > 0){
//            System.out.println("[SYSTEM] 선택한 "+selsize+" 사이즈의 추가 금액은 "+addprice+"원 입니다.");
//            menu_price+=addprice;
//        }
//    }
//    // calculcate menu ordercount
//    void calMenuCount(int menucount){
//        menu_price*=menucount;
//    }
}

class Noncoffee extends Drink {

    Noncoffee(int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype) {
        super(menu_ID, menu_name, menu_price, size, drinktype);
    }

}

public class Main {

    // 반복되는 입력 부분 공통 로직으로 통합
    static int readNumber(Scanner sc, int min, int max){
        int return_number;
        while (true) {
            while (!sc.hasNextInt()) { //int가 아니면 다시 입력, 버퍼에서 꺼내지는 않고 int면 true
                sc.nextLine(); // 잘못 입력된 버퍼 비우기
                System.out.print("[SYSTEM] 숫자로 입력해주세요("+min+" ~ " + max + ") : ");
            }
            //일단 숫자면 받고
            return_number = sc.nextInt();
            sc.nextLine();

            if(return_number == RESET) return RESET; // RESET
            if (return_number < min || return_number > max) {
                System.out.print("[SYSTEM] 다시 입력해주세요("+min+" ~ " + max + ") : ");
            } else break;
        }
        return return_number;

    }
    static final int RESET = -1;
    static final Menu[] menuList = {
            new Coffee(0, "아메리카노",    2000, Size.GRANDE, Drinktype.ICE, 0),  //1
            new Coffee(1, "카페 라떼",     3000, Size.GRANDE, Drinktype.ICE, 0),  //2
            new Coffee(2, "카페 모카",     3000, Size.GRANDE, Drinktype.ICE, 0),  //3
            new Coffee(3, "바닐라 라떼",   3000, Size.GRANDE, Drinktype.ICE, 0),  //4
            new Coffee(4, "꿀 커피",       3000, Size.GRANDE, Drinktype.ICE, 0),     //5

            //non coffee
            new Noncoffee(5, "초코 라떼",   3000, Size.GRANDE, Drinktype.ICE),  //6
            new Noncoffee(6, "곡물 라떼",   3000, Size.GRANDE, Drinktype.ICE),  //7
            new Noncoffee(7, "달고나 라떼", 3000, Size.GRANDE, Drinktype.ICE),   //8
            new Noncoffee(8, "고구마 라떼", 3000, Size.GRANDE, Drinktype.ICE),  //9
            new Coffee(9, "토피넛 라떼",    3000, Size.GRANDE, Drinktype.ICE, 0),  //10

            //dessert
//            new Dessert(11, "초코칩 쿠키", 3000)   //11
    };

    public static void main(String[] args) {
        int ordercount = 0; // 전체 주문 개수
        int menuordercount = 0;// 현재 주문 중인 메뉴(Ex, 아메리카노 2샷 추가)의 개수
        int menu_id = 0;

        Menu[] Mymenu = new Menu[10]; // 최대 10개의 주문 항목 추가 가능
        Scanner sc = new Scanner(System.in); // 전체 메뉴 중 메뉴 선택

        int drinktype_id = 0;
        int shotcount = 0;
        int drinksize = 0;
        Drinktype drinkType; // enum ICE or HOT


        // 전체 메뉴 리스트
        System.out.println("[SYSTEM] 안녕하세요. Edan's Coffee입니다.\n"+menuList.length);

        for(Menu m : menuList){
            System.out.println(m.menu_ID + "\t" + m.menu_name + "\t\t" + m.menu_price);
        }
//        for (int i = 0; i < menuList.length; i++) {
//            System.out.println(menuList[i].menu_ID + "\t" + menuList[i].menu_name + "\t\t" + menuList[i].menu_price);
//        }

        while (ordercount < 10){
            // 메뉴 선택 UI
            System.out.print("\n[SYSTEM] 원하는 메뉴를 선택해주세요 : ");
            menu_id = readNumber(sc, 0, (menuList.length)-1);
            if(menu_id == RESET) continue;

            // 선택한 메뉴의 기본 정보
            Menu pickMenu = menuList[menu_id]; // 선택한 메뉴 ID의 기본으로 선택된 사이즈(GRANDE), 음료 타입(ICE) 대입 = 기본으로 체크된~
            System.out.println("[SYSTEM] 선택한 메뉴 : " + pickMenu.menu_name );//pickMenu.toString() -> Coffee@6433a2

            if (pickMenu instanceof Drink) { // Drink인 경우 ICE, HOT 옵션을 제공하지 않음
                //커피, 논커피인 경우에는 ICE, HOT 옵션 제공
                System.out.print("[SYSTEM] " + pickMenu.menu_name + "의 ICE(0) 혹은 HOT(1)을 숫자로 선택해주세요 : ");
                drinktype_id = readNumber(sc, 0, Drinktype.values().length-1);
                if(drinktype_id == RESET) continue;


                // ICE, HOT 타입 초기화
                drinkType = Drinktype.values()[drinktype_id];
//            drinkType = (drinkType.values())[drinktype_id];

                if (pickMenu instanceof Coffee) {
                    System.out.print("[SYSTEM] "+drinkType+" "+pickMenu.menu_name+"의 샷 추가 옵션을 입력해주세요(0 ~ 4) : ");
                    shotcount = readNumber(sc, 0, Coffee.maxShot);
                    if(shotcount == RESET) continue;
//                System.out.println("[SYSTEM] "+drinkType+" "+pickMenu.menu_name+"에 "+ shotcount +" 샷이 추가되었습니다(0 ~ 4) : ");


                    System.out.print("[SYSTEM] "+drinkType+" "+pickMenu.menu_name+"의 사이즈를 입력해주세요(GRANDE(0) ~ VENTI(1)) : ");
                    drinksize = readNumber(sc, 0, Drink.maxSize);
                    if(drinksize == RESET) continue;

                    System.out.print("[SYSTEM] "+drinkType+" "+pickMenu.menu_name+"의 수량을 입력해주세요(1 ~ 10) : ");
                    menuordercount = readNumber(sc, 1, Menu.maxMenu);
                    if(menuordercount == RESET) {
                        System.out.println("[SYSTEM] 초기화 되었습니다.");
                        continue;
                    }

                    ((Coffee) pickMenu).calShot(shotcount);
                    ((Coffee) pickMenu).calSize(drinksize);
                    (pickMenu).calMenuCount(menuordercount);

                    Mymenu[ordercount] = pickMenu;
                    Mymenu[ordercount].printMenu();
                    System.out.println("[SYSTEM] "+Mymenu[ordercount].menu_name+"가 추가되었습니다.");
                    ordercount++; // 해당 주문 수량 증가



                }else if (pickMenu instanceof Noncoffee){

                    System.out.print("[SYSTEM] "+Drinktype.values()[drinktype_id]+" "+pickMenu.menu_name+"의 사이즈를 입력해주세요(GRANDE(0) ~ VENTI(1)) : ");
                    drinksize = readNumber(sc, 0, 2);

                    System.out.print("[SYSTEM] "+Drinktype.values()[drinktype_id]+" "+pickMenu.menu_name+"의 수량을 입력해주세요(1 ~ 10) : ");
                    menuordercount = readNumber(sc, 1, 11);

                    ((Noncoffee) pickMenu).calSize(drinksize);
                    ((Noncoffee) pickMenu).calMenuCount(menuordercount);

                    Mymenu[ordercount] = pickMenu;
                    System.out.println("[SYSTEM] "+Mymenu[ordercount].menu_price);
                    ordercount++; // 해당 주문 수량 증가
                }

                System.out.println("[SYSTEM] ["+ordercount+"]  ");
                //Mymenu[0] = new Coffee(pickMenu.menu_ID, pickMenu.menu_name, pickMenu.menu_price, Size.GRANDE, drinkType, 0);//int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype
//            System.out.println(Mymenu[0].menu_ID + " " + Mymenu[0].menu_name + " " + Mymenu[0].menu_price + " " + Size.GRANDE + " " + drinkType);



            }
        }



    }


//        System.out.println("[안녕하세요. Edan's Coffee입니다.]");
//        if(menu_id==1){
//            //아메리카노가 1번
//            price = 3000;
//            menu_name = "아메리카노";
//            menu = new Coffee(menu_id, menu_name, price);
//            System.out.println(menu_name +" "+ price);
//            menu.printMenu();
//        }

//        Menu menu;
//        while(flag[0]){
//            System.out.print("원하시는 옵션을 선택해주세요.\n뒤로가기(1) or 처음으로(2) or 매장(3) OR 포장(4) : ");
//            eat_type = sc.nextInt(); sc.nextLine(); // 매장 OR 포장 고르기
//
//            switch (eat_type){
////                case 1: System.out.println("뒤로가기"); continue;
//                case 2:
//                    System.out.println("처음으로");
//                    continue;
//
//                case 3:
//                    System.out.println("매장 선택");
//
//                case 4:
//                    System.out.println("포장 선택");
//
//
//
//            }
//
//        }
//        menu_type = sc.nextInt(); sc.nextLine(); // 메뉴 고르기


}


/*
CLI 프로그램 제작 (동기 프로그램)
* 콘솔 형태의 프로그램은 어떠한 종류라도 상관 없습니다.
 - 예시 링크

* 과제는 다음 순서대로 진행을 합니다.

1. 프로그램 클래스 설계도(다이어그램) 작성하기

1.1 속성, 메서드, 상속의 관계를 먼저 정의 합니다.
- 예시 링크
(만약 어렵다면 사람 클래스부터 해보세요. 조부모 클래스, 부모 클래스, 자식클래스 3개 클래스로 작성을 먼저 해보세요)

(선택) 1.1.1 2차 상속은 최소 하나가 있으면 좋겠습니다.

* UML 프로그램 사용 금지, 손으로 그리세요!
이유: 툴 학습법 익힐 시간 없음
제출은 사진찍어 제출하시면 됩니다.

2. 설계도 기반 콘솔 프로그램 제작
2.1 사용자에게 입력을 받고 진행이 되는 형태가 되어야 합니다.
 */