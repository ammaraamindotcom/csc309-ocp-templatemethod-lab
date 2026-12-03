package lab.assignment.afterrefactoring.clientcode;

import lab.assignment.afterrefactoring.*;

public class CoffeeClient {

    public static void main(String[] args) {

        Coffee mocha = new Mocha();
        mocha.prepareCoffee();

        System.out.println("********************");

        Coffee cappuccino = new Cappuccino();
        cappuccino.prepareCoffee();

        System.out.println("********************");

        Coffee americano = new Americano();
        americano.prepareCoffee();
    }
}