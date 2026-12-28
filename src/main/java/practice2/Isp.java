package practice2;

public class Isp {

}

interface Eatable {
    void eat();
}

interface Workable {
    void work();

}
class Programmer implements Workable {
    @Override
    public void work() {
        System.out.println("Программист пишет код");
    }
}
