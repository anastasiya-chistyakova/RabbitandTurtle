public class Main {
    public static void main(String[] args) {
        AnimalThread rab = new AnimalThread("кролик", Thread.NORM_PRIORITY + 2);
        AnimalThread turtl = new AnimalThread("черепашка", Thread.NORM_PRIORITY - 2);

        rab.start();
        turtl.start();

        while (rab.isAlive() && turtl.isAlive()) {
            if (rab.getRasstojanie() - turtl.getRasstojanie() > 5) {
                turtl.setPriority(Thread.MAX_PRIORITY);
                rab.setPriority(Thread.MIN_PRIORITY);
            } else if (turtl.getRasstojanie() - rab.getRasstojanie() > 5) {
                rab.setPriority(Thread.MAX_PRIORITY);
                turtl.setPriority(Thread.MIN_PRIORITY);
            } else {
                rab.setPriority(Thread.NORM_PRIORITY);
                turtl.setPriority(Thread.NORM_PRIORITY);
            }
        }

        System.out.println("конец гонке");
    }
}
class AnimalThread extends Thread {
    private String animalName;
    private int rasstojanie = 0;
    private static int finish = 200;

    public AnimalThread(String name, int priority) {
        this.animalName = name;
        this.setName(name);
        this.setPriority(priority);
    }

    public int getRasstojanie() {
        return rasstojanie;
    }

    @Override
    public void run() {
        while (rasstojanie < finish) {
            rasstojanie++;
            System.out.println(animalName + " пробежал " + rasstojanie + " м");
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(animalName + " достиг финиша!");
    }
}