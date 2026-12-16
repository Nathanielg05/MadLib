import java.util.Scanner;

public class MadLib {
    private static int x = 3;

    public static void xDisplay(){
        System.out.println(x);
    }

    public void createMadLib(){

        Scanner Keyboard = new Scanner(System.in);
        ///////////////WORDS///////////////
        //first word
        System.out.println("Give me an object");
        String word1 = Keyboard.nextLine();
        //second word
        System.out.println("Give me another object");
        String word2 = Keyboard.nextLine();
        //third word
        System.out.println("Combine the names of those objects");
        String word3 = Keyboard.nextLine();
        //fourth word
        System.out.println("What does it do");
        String word4 = Keyboard.nextLine();
        //fifth word
        System.out.println("Enter a store name");
        String word5 = Keyboard.nextLine();
        //sixth word
        System.out.println("Enter a month");
        String word6 = Keyboard.nextLine();
        //seventh word
        System.out.println("Enter a day of the week");
        String word7 = Keyboard.nextLine();
        ////////////NUMBERS////////////////
        //first number
        System.out.println("Enter an amount");
        int number = Keyboard.nextInt();
        //Second number
        System.out.println("Enter a price");
        int number2 = Keyboard.nextInt();
        //Third number
        System.out.println("Enter a year");
        int number3 = Keyboard.nextInt();
        //Fourth number
        System.out.println("Enter an hour on the clock");
        int number4 = Keyboard.nextInt();
        //Fifth number
        System.out.println("Enter an amount");
        int number5 = Keyboard.nextInt();
        //Sixth number
        System.out.println("Enter a amount");
        int number6 = Keyboard.nextInt();

        System.out.println("If you take a " + word1 + " and combine it with a " + word2 + " you get a " + word3 + "." + "\n"
                + "This item " + word4 +". " + "\n"
                + "You can find this item at " + word5 + " on shelves by "+ word6 + " on " + word7 + " " + number3 + " " + number4 +":00 EST." + "\n"
                + "As a part of this release you can buy a total of " + number + " " + word3 + " for $" + number2 + ". " + "\n"
                + "Or If you buy a total of " + number5 + " You can get another " + number6 + " for FREE with your paid order. " + "\n"
                + "The " + word3 + ". " + "The best invention in the world!!"
        );
    }

}

