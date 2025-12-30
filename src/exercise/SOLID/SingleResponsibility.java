package exercise.SOLID;

public class SingleResponsibility implements Addition{
    @Override
    public int add(int a, int b) {
        return a+b;
    }
}
