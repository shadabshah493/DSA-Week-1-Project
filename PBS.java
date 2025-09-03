package PizzaBilling;

import java.util.Scanner;

public class PBS {
    public static void main(String[] args) {

        Scanner S=new Scanner(System.in);

        System.out.println("Please Enter Your Pizza Size e.g Small,Medium,Large");
        String size=S.nextLine();

        int bill=0;

        switch (size) {
            case "small":
                bill = 100;
                break;
            case "medium":
                bill = 200;
                break;
            case "large":
                bill = 300;
                break;

            default:
                System.out.println("Invalid size entered!");
                return;
        }
            System.out.println("Do you want Pepperoni ?");
            String pepperoni=S.nextLine();

            if (pepperoni.equals("yes")){
                if (size.equals("small")){
                    bill +=30;
                }
                else{
                    bill +=50;
                }
        }
        System.out.println("Do you Need extra Cheese ? ");
        String cheese=S.nextLine();

        if (cheese.equals("yes")){
            bill +=20;
        }

        System.out.println("Total Bill :"+bill);
    }
}
