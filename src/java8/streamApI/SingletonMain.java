package java8.streamApI;

public class SingletonMain {
    public static void main(String[] args) {

//        Singleton s1 =  Singleton.getInstance();
//        System.out.println(s1);
//
//        Singleton s2 = Singleton.getInstance();
//        System.out.println(s2);


        Thread t1= new Thread(() -> {
            Singleton s1 =  Singleton.getInstance();
            System.out.println(s1);
        });

        Thread t2 = new Thread(() -> {
            Singleton s2 =  Singleton.getInstance();
            System.out.println(s2);
        });

        Thread t3 = new Thread(() -> {
            Singleton s2 =  Singleton.getInstance();
            System.out.println(s2);
        });

        Thread t4 = new Thread(() -> {
            Singleton s2 =  Singleton.getInstance();
            System.out.println(s2);
        });




        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
