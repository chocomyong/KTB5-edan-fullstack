public class CoffeeTest {
    public static void main(String[] args){
        Coffee test = new Coffee(0, "아메리카논", 2000, Size.VENTI, Drinktype.ICE, 2);
        test.quantity = 3;
        test.printMenu();

        Menu test2 = new Coffee(0, "아메리카das논", 203300, Size.VENTI, Drinktype.HOT, 78);
        test2.quantity = 2;
        test2.printMenu();
    }
}
