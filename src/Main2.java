public class Main2 {
    static final int D = 2; // последняя цифра студенческого ID

    public static void main(String[] args) {
        Counter c = new Counter(D);
        StepCounter s = new StepCounter(D, 10);
        LimitedCounter l = new LimitedCounter(D, D + 3);

        c.increment();
        s.increment();
        l.increment();

        System.out.println(c); // Counter: 3
        System.out.println(s); // StepCounter: 12
        System.out.println(l); // LimitedCounter: 3 of 5

        Clicker clicker = new Clicker();
        clicker.click(c, 5);
        clicker.click(s, 5);
        clicker.click(l, 5);

        System.out.println(c); // Counter: 8
        System.out.println(s); // StepCounter: 62
        System.out.println(l); // LimitedCounter: 5 of 5
    }
}
