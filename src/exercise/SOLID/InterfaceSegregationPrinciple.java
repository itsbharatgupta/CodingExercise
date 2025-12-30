package exercise.SOLID;

public interface InterfaceSegregationPrinciple {
    void eat();
    void work();

    /**
     * Having these 2 methods (eat() & work()) in interface voilates this principle
     * follow below approach
     *
     * interface Workable {
     *     void work();
     * }
     *
     * interface Feedable {
     *     void eat();
     * }
     */
}
