import java.util.Random;

class Dot {
    double x, y;

    Dot() {
        Random r = new Random();
        x = r.nextDouble() * 10;
        y = r.nextDouble() * 10;
    }
}