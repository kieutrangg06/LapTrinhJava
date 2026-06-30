package On;

//public class Main {
//    public static void main(String[] args) {
//        MyThread t = new MyThread();
//        t.start();  // Bắt đầu chạy thread
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        MyRunnable r = new MyRunnable();
//        Thread t = new Thread(r);
//        t.start();  // Bắt đầu chạy thread
//    }
//}

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyTask("Công việc 1"));
        Thread t2 = new Thread(new MyTask("Công việc 2"));
        t1.start();
        t2.start();
    }
}

