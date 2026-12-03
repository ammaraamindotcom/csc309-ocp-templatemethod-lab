package lab.assignment.afterrefactoring;

public class Americano extends Coffee {

    protected void addIngredients() {
        System.out.println("Add more hot water");
    }

    protected void finalTouch() {
        System.out.println("Add sugar and cream");
    }
}