package exercise.SOLID;

public class LiskovSubstitutionPrinciple {

    public static void main(String[] args) {
        Shape shape = new OpenClosedRectangle();
        shape.draw();
    }

}
