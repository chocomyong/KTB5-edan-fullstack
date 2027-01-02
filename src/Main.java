import java.util.Scanner;





public class Main {

    static boolean isReset(int reset){
        if(reset == CALCULATION) {//계산하기를 누르면
            isCal = true;
            return true;
        }
        if(reset == RESET) {
            ordercount = 0; // 현재까지 고른 모든 메뉴 초기화
            System.out.println("[SYSTEM] 초기화 되었습니다.");
            return true;
        }else return false;
    }

    // 반복되는 입력 부분 공통 로직으로 통합
    static int readNumber(Scanner sc, int min, int max){
        int return_number;
        while (true) {
            while (!sc.hasNextInt()) { //int가 아니면 다시 입력, 버퍼에서 꺼내지는 않고 int면 true
                sc.nextLine(); // 잘못 입력된 버퍼 비우기
                System.out.print("[WARNING] 숫자로 입력해주세요( "+RESET+" : 나가기, "+CALCULATION+" : 계산하기, "+min+" ~ " + max + ") : ");
            }
            //일단 숫자면 받고
            return_number = sc.nextInt();
            sc.nextLine();
            // 계산 ->
//            System.out.println(return_number+"숫자"+ORDERCOUNT);
            if(return_number == CALCULATION) {
                if (ordercount > 0) { //주문이 한 건이라도 있으면 계산 가능
                    return CALCULATION;
                } else {
                    System.out.println("[WARNING] 담은 메뉴가 없습니다. 메뉴를 추가해주세요.");
                    return RESET;
                }
            }

            if(return_number == RESET) return RESET; // RESET
            if (return_number < min || return_number > max) {
                System.out.print("[SYSTEM] 다시 입력해주세요( "+RESET+" : 나가기, "+CALCULATION+" : 계산하기, "+min+" ~ " + max + ") : ");
            } else break;
        }
        return return_number;

    }
    static final int RESET = -1; // 현재 주문 초기화
    static final int CALCULATION = -2; // 계산하기
    static int ordercount = 0; // 전체 주문 개수
    static boolean isCal = false;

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
            new Noncoffee(9, "토피넛 라떼",    3000, Size.GRANDE, Drinktype.ICE),  //10

            //dessert
            new Dessert(10, "초코칩 쿠키", 2700) ,  //11
            new Dessert(11, "불닭 크레페", 5000)  , //12
            new Dessert(12, "오뎅 탕", 3500)  , //13
            new Dessert(13, "간장 치킨", 4500)  , //14
            new Dessert(14, "마라로제 떡볶이", 5000)  , //15




    };

    static void printOrders(Menu[] orders, int ordercount){
        int total = 0;

        System.out.println("\n[SYSTEM] 주문 담기 완료 리스트");
        System.out.printf("%10s \t %5s \t %5s\n", "메뉴",  "가격", "수량");

        for(int i=0; i<ordercount; i++){
            total += orders[i].getTotalPrice();
            System.out.printf("%10s \t %5s원 \t %5s\n", orders[i].menu_name,  orders[i].getTotalPrice(), orders[i].quantity);

        }
        System.out.println("\n[SYSTEM] 최종 가격 : "+total+"원\n");
    }

    public static void main(String[] args) {

        int menuordercount = 0;// 현재 주문 중인 메뉴(Ex, 아메리카노 2샷 추가)의 개수
        int menu_id = 0; // 저장된 메뉴 DB에 쿼리하기 위한 KEY
        int caltotal = 0;
        Menu pickMenu; // 선택한 메뉴의 기본으로 선택되는 타입을 포함한 기본 정보 //ICE, HOT, GRANDE, VENTI
        Menu current_order; // 현재 선택 완료한 메뉴(수량 포함) == 장바구니
        Menu[] Mymenu = new Menu[10]; // 최대 10개의 주문 항목 추가 가능, 장바구니에는 최대 10개 가능(아메리카노 4샷 추가 10개씩 10번 주문가능)

        Scanner sc = new Scanner(System.in); // 전체 메뉴 중 메뉴 선택

        int drinktype_id = 0;  // ICE, HOT
        int shotcount = 0;     // 0 ~ 4
        int drinksize = 0;     // GRANDE, VENTI
        Drinktype drinkType;   // enum ICE or HOT


        // 전체 메뉴 리스트
        System.out.println("\n\n◆ 안녕하세요. ◆\n◆ Edan's Coffee입니다 ◆\n");



        for(Menu m : menuList){
            System.out.printf("%2d \t %12s \t %5d원\n", m.menu_ID,  m.menu_name, m.menu_price);
//                System.out.println(m.menu_ID + "\t" + m.menu_name + "\t\t" + m.menu_price);
        }
        while (ordercount < 10){
            // 계산하기
            if(isCal) break;

            // 메뉴 선택 UI
            System.out.print("\n[SYSTEM] 원하는 옵션을 선택해주세요.\n( "+RESET+" : 초기화, "+CALCULATION+": 계산하기, 0 ~ "+(menuList.length-1)+" : 메뉴 ) : ");
            menu_id = readNumber(sc, 0, (menuList.length)-1);
            if(isReset(menu_id)) continue;

            // 선택한 메뉴의 기본 정보
            pickMenu = menuList[menu_id]; // 선택한 메뉴 ID의 기본으로 선택된 사이즈(GRANDE), 음료 타입(ICE) 대입 = 기본으로 체크된~
            System.out.println("[SYSTEM] 선택한 메뉴 : " + pickMenu.menu_name );//pickMenu.toString() -> Coffee@6433a2


            // Drink CLASS
            if (pickMenu instanceof Drink) { // Drink인 경우 ICE, HOT 옵션을 제공하지 않음
                //커피, 논커피인 경우에는 ICE, HOT 옵션 제공
                System.out.print("[SYSTEM] " + pickMenu.menu_name + "의 ICE(0) 혹은 HOT(1) 옵션을 숫자로 선택해주세요( "+RESET+" : 뒤로가기, "+CALCULATION+": 계산하기, 0 ~ 1) : ");
                drinktype_id = readNumber(sc, 0, Drinktype.values().length-1);
                if(isReset(drinktype_id)) continue;

                // ICE, HOT 타입 초기화
                drinkType = Drinktype.values()[drinktype_id];

                System.out.print("[SYSTEM] 사이즈를 입력해주세요(GRANDE(0) ~ VENTI(1))( "+RESET+" : 뒤로가기, "+CALCULATION+": 계산하기, 0 ~ 1) : ");
                drinksize = readNumber(sc, 0, Drink.maxSize);
                if(isReset(drinksize)) continue;

                if (pickMenu instanceof Coffee) {
                    System.out.print("[SYSTEM] 샷 추가 옵션을 입력해주세요( "+RESET+" : 뒤로가기, "+CALCULATION+" : 계산하기, 0 ~ 4 ) : ");
                    shotcount = readNumber(sc, 0, Coffee.maxShot);
                    if(isReset(shotcount)) continue;

//                  Coffee(int menu_ID,String menu_name,int menu_price,Size size,Drinktype drinktype,int shotCount)
                    current_order = new Coffee(pickMenu.menu_ID, pickMenu.menu_name, pickMenu.menu_price, Size.values()[drinksize],drinkType, shotcount);

                }else if(pickMenu instanceof Noncoffee){
//                  Noncoffee(int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype)
                    current_order = new Noncoffee(pickMenu.menu_ID, pickMenu.menu_name, pickMenu.menu_price, Size.values()[drinksize], drinkType);
                }else{continue;}
            } else if(pickMenu instanceof Dessert){
                current_order = new Dessert(pickMenu.menu_ID,pickMenu.menu_name, pickMenu.menu_price);
            }else{
                System.out.println("[SYSTEM] 판매하는 상품이 아닙니다.");
                continue; // 추후 다른 상품(Ex, 굿즈? ) 추가 시
            }

            //Drink(Coffee, Non Coffee) Class, Desert Class 공통
            System.out.print("[SYSTEM] 수량을 입력해주세요( "+RESET+" : 뒤로가기, "+CALCULATION+" : 계산하기, 1 ~ 10) : ");
            menuordercount = readNumber(sc, 1, Menu.maxMenu);
            if(isReset(menuordercount)) continue;

            current_order.quantity = menuordercount;
//            current_order.printMenu(); //test print
            Mymenu[ordercount] = current_order;

            ordercount++; // 해당 주문 수량 증가
            printOrders(Mymenu, ordercount);

        }


        for(int i=0; i<ordercount; i++){
            caltotal += Mymenu[i].getTotalPrice();
            System.out.printf("%2d \t %12s \t %5d원\n", (i+1),  Mymenu[i].menu_name, Mymenu[i].getTotalPrice());
        }
        System.out.println("[SYSTEM] 결제 금액은 "+caltotal+"원 입니다.");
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