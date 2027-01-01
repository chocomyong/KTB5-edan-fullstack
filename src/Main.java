import java.util.Scanner;

//

class Menu {
    static final String brand = "edan's coffee";

    // 하위 클래스에 공통된 메뉴 이름, 가격
    int menu_ID;
    String menu_name;
    int menu_price;

    Menu(int menu_ID, String menu_name, int menu_price) {
        this.menu_ID = menu_ID;
        this.menu_name = menu_name;
        this.menu_price = menu_price;
    }

//    void printMenu() {
//        System.out.println("주문하신 메뉴는 : " + menu_name + "\n가격은 : " + menu_price + "\n");
//    }

}

enum Size {GRANDE, VENTI}

enum Drinktype {ICE, HOT}

class Drink extends Menu {
    Size size;
    Drinktype drinktype;

    //    int temperature_type;
    Drink(int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype) {
        super(menu_ID, menu_name, menu_price);
        this.size = size;
        this.drinktype = drinktype;
    }
}

class Coffee extends Drink {
    private static final int shotprice = 500;
    int shotCount = 0;

    Coffee(int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype, int shotCount) {
        super(menu_ID, menu_name, menu_price, size, drinktype);
        this.shotCount = shotCount;
    }

    //샷 추가시 카운트 증가
//    void addShot() {
//        this.shotCount += 1;
//    }

    void calShot(int shotCount) {
        if (shotCount > 0) { // 추가된 샷이 있다면
            menu_price = menu_price + shotCount * shotprice;
            System.out.println("[SYSTEM] 추가된 샷 계산 : "+menu_price+"원 ");

        } else {
            System.out.println("[SYSTEM] 추가된 샷이 없습니다.");
        }
    }
}

class Noncoffee extends Drink {

    Noncoffee(int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype) {
        super(menu_ID, menu_name, menu_price, size, drinktype);
    }
}

public class Main {
    static final Menu[] menuList = {
            new Coffee(1, "아메리카노", 2000, Size.GRANDE, Drinktype.ICE, 0),  //1
            new Coffee(2, "카페 라떼", 3000, Size.GRANDE, Drinktype.ICE, 0),  //2
            new Coffee(3, "카페 모카", 3000, Size.GRANDE, Drinktype.ICE, 0),  //3
            new Coffee(4, "바닐라 라떼", 3000, Size.GRANDE, Drinktype.ICE, 0),  //4
            new Coffee(5, "꿀 커피", 3000, Size.GRANDE, Drinktype.ICE, 0),     //5

            //non coffee
//            new Coffee(6, "초코 라떼", 3000, Size.GRANDE, Drinktype.ICE, 0),  //6
//            new Coffee(7, "곡물 라떼", 3000, Size.GRANDE, Drinktype.ICE, 0),  //7
//            new Coffee(8, "달고나 라떼", 3000, Size.GRANDE, Drinktype.ICE, 0),   //8
//            new Coffee(9, "고구마 라떼", 3000, Size.GRANDE, Drinktype.ICE, 0),  //9
//            new Coffee(10, "토피넛 라떼", 3000, Size.GRANDE, Drinktype.ICE, 0),  //10

            //dessert
//            new Dessert(11, "초코칩 쿠키", 3000)   //11
    };

    public static void main(String[] args) {
        int menu_id = 0;
        Menu[] Mymenu = new Menu[10]; // 최대 10개의 주문 항목 추가 가능
        Scanner sc = new Scanner(System.in); // 전체 메뉴 중 메뉴 선택

        int drinktype_id = 0;
        int shotcount = 0;
        Drinktype drinkType; // enum ICE or HOT

        // 전체 메뉴 리스트
        System.out.println("안녕하세요. Edan's Coffee입니다.\n");
        for (int i = 0; i < menuList.length; i++) {
            System.out.println(menuList[i].menu_ID + "\t" + menuList[i].menu_name + "\t\t" + menuList[i].menu_price);
        }
        System.out.print("\n원하시는 메뉴를 숫자로 선택해주세요.(1 ~ " + (menuList.length) + ") : ");


        // 메뉴 선택 UI
        while (true) {
            while (!sc.hasNextInt()) { //int가 아니면 다시 입력, 버퍼에서 꺼내지는 않고 int면 true
                sc.nextLine(); // 잘못 입력된 버퍼 비우기
                System.out.println("숫자로 입력해주세요");
            }
            //일단 숫자면 받고
            menu_id = sc.nextInt();
            sc.nextLine();

            // 그 숫자가 범위 안이면 통과 break;
            if (menu_id <= 0 || menu_id > (menuList.length)) {
                System.out.println("다시 입력해주세요.(1 ~ " + (menuList.length) + ")");
            } else break;
        }

        // 선택한 메뉴의 기본 정보
        Menu pickMenu = menuList[menu_id - 1]; // 선택한 메뉴 ID의 기본으로 선택된 사이즈(GRANDE), 음료 타입(ICE) 대입 = 기본으로 체크된~

        System.out.println("[SYSTEM] 선택한 메뉴는 " + pickMenu.menu_name + "입니다.\n"  );//pickMenu.toString() -> Coffee@6433a2
        //
        //
        if (pickMenu instanceof Drink) { // Drink인 경우 ICE, HOT 옵션을 제공하지 않음
            //커피, 논커피인 경우에는 ICE, HOT 옵션 제공
            System.out.print("[SYSTEM] " + pickMenu.menu_name + "의 ICE(1) 혹은 HOT(2)을 숫자로 선택해주세요 : ");
            while (true) {
                while (!sc.hasNextInt()) { //int가 아니면 다시 입력
                    sc.nextLine(); // 잘못 입력한거 버리기
                    System.out.println("[SYSTEM] ICE(1) 혹은 HOT(2)을 옵션을 선택해주세요(1 or 2)");
                }
                drinktype_id = sc.nextInt();
                sc.nextLine();

//                System.out.println("[DEBUG] "+(pickMenu instanceof Coffee));
                if (drinktype_id == 1) {
                    drinkType = Drinktype.ICE;
                    System.out.println("[SYSTEM] " + drinkType.toString()+" "+pickMenu.menu_name+" 선택");

                    break;
                } else if (drinktype_id == 2) {
                    drinkType = Drinktype.HOT;
                    System.out.println("[SYSTEM] " + drinkType.toString()+" "+pickMenu.menu_name+" 선택");

                    break;
                } else {
                    System.out.println("[SYSTEM] ICE 혹은 HOT을 다시 선택해주세요.");
                    continue;
                }


            }
            //커피면 샷추가 가능!
            if (pickMenu instanceof Coffee) {
                System.out.print("[SYSTEM] " +drinkType.toString()+" "+ pickMenu.menu_name + "의 샷 추가를 숫자로 선택해주세요(1~4) : ");
                while (true) {
                    while (!sc.hasNextInt()) { //int가 아니면 다시 입력
                        sc.nextLine(); // 잘못 입력한거 버리기
                        System.out.print("[SYSTEM] 추가할 샷을 숫자로 입력해주세요(1~4) : ");
                    }
                    shotcount = sc.nextInt();
                    sc.nextLine();
                    if (shotcount <= 0) {
                        System.out.println("[SYSTEM] 샷 추가 없음.");
                        break;
                    }else if(shotcount > 4){
                        System.out.print("[SYSTEM] 최대 4개의 샷을 추가할 수 있습니다.");

                    } else {
                        //샷을 추가한다면 추가된 샷(500원)을 포함한 최종 계산
                        ((Coffee) pickMenu).calShot(shotcount);
                        break;
                    }
                }
            }
            Mymenu[0] = new Coffee(pickMenu.menu_ID, pickMenu.menu_name, pickMenu.menu_price, Size.GRANDE, drinkType, 0);//int menu_ID, String menu_name, int menu_price, Size size, Drinktype drinktype
            System.out.println(Mymenu[0].menu_ID + " " + Mymenu[0].menu_name + " " + Mymenu[0].menu_price + " " + Size.GRANDE + " " + drinkType);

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