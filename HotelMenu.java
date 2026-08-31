import java.util.Scanner;
class HotelMenu{
    public static void main(String[] main){
        Scanner sc = new Scanner(System.in);
        char chose;
        char choseOder;
        do{
            System.out.println("Wellcome to java Resturnat.");
            System.out.println("Menu.");
            System.out.println("1. Break Fast.");
            System.out.println("2. Lunch.");
            System.out.println("3. Dinner.");
            System.out.println("Place your oder please.\n");
            chose = sc.next().charAt(0);
        }while(chose < 1 || chose < 3);
        switch(chose){
            case '1' :
                do{
                    System.out.println("In break fast we have.");
                System.out.println("1. Halwa puri.");
                System.out.println("2. Allu Cheese Parahta.");
                System.out.println("3. Chihcken cheese Paratha.");
                System.out.println("4. Chai Parahta.\n");
                System.out.println("What would you like to have?");
                choseOder = sc.next().charAt(0);
            }while(choseOder < 1 || choseOder < 6);
            switch(choseOder){
                case '1' :
                    System.out.println("you chose in break fast.");
                    System.out.println("halwa puri.");
                    break;
                case '2' :
                    System.out.println("you chose in break fast.");
                    System.out.println("Allu cheese paratha.");
                    break;
                case '3' :
                    System.out.println("you chose in break fast.");
                    System.out.println("Chicken cheese paratha.");
                    break;
                case '4' :
                    System.out.println("you chose in break fast.");
                    System.out.println("chai paratha.");
                    break;
                
            }
            break;
            case '2' :
                do{
                    System.out.println("In lunch we have.");
                System.out.println("1. Chicken Biriyani.");
                System.out.println("2. Mutton with naan.");
                System.out.println("3. Mix Sabzi.");
                System.out.println("4. Daal Chawal.\n");
                System.out.println("What would you like to have?");
                choseOder = sc.next().charAt(0);
            }while(choseOder < 1 || choseOder < 6);
            switch(choseOder){
                case '1' :
                    System.out.println("you chose in lunch..");
                    System.out.println("Chicken Biriyani");
                    break;
                case '2' :
                    System.out.println("you chose in lunch.");
                    System.out.println("Mutton with naan");
                    break;
                case '3' :
                    System.out.println("you chose in lunch.");
                    System.out.println("Mix Sabzi");
                    break;
                case '4' :
                    System.out.println("you chose in lunch.");
                    System.out.println("Daal Chawal");
                    break;
                
            }
            break;
            case '3' :
                do{
                    System.out.println("In dinner we have.");
                System.out.println("1. Beaf Biriyani.");
                System.out.println("2. Chicken Karhai.");
                System.out.println("3. Dam Pukht.");
                System.out.println("4. Allu Gost.\n");
                System.out.println("What would you like to have?");
                choseOder = sc.next().charAt(0);
            }while(choseOder < 1 || choseOder < 6);
            switch(choseOder){
                case '1' :
                    System.out.println("you chose in Dinner.");
                    System.out.println("Beaf Biriyani.");
                    break;
                case '2' :
                    System.out.println("you chose in lunch.");
                    System.out.println("Chicken Karhai.");
                    break;
                case '3' :
                    System.out.println("you chose in dinner.");
                    System.out.println("Dam Pukht.");
                    break;
                case '4' :
                    System.out.println("you chose in dinner.");
                    System.out.println("Allu Gosht.");
                    break;
                
            }
            break;


        }
    }
}