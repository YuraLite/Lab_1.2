class Rhombus {
    Dot A, B, C, D;
    double area;   // ключ
    double P;

    Rhombus() {
        create();
        while (!check()) {
            create();
        }
        area = calcArea();
        P = calcPerimeter();
    }

    void create() {
        A = new Dot();
        B = new Dot();

        double AB = length(A, B);

        C = new Dot();
        C.x = B.x + AB;
        C.y = B.y;

        D = new Dot();
        D.x = A.x + AB;
        D.y = A.y;
    }

    boolean check() {
        double AB = length(A, B);
        double BC = length(B, C);
        double CD = length(C, D);
        double AD = length(A, D);

        return (AB == BC && BC == CD && CD == AD);
    }

    double length(Dot p1, Dot p2) {
        return Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
    }

    double calcArea() {
        double d1 = length(A, C);
        double d2 = length(B, D);
        return 0.5 * d1 * d2;
    }

    double calcPerimeter() {
        return 4 * length(A, B);
    }

    @Override
    public String toString() {
        return String.format(
                "A(%.2f;%.2f) B(%.2f;%.2f) C(%.2f;%.2f) D(%.2f;%.2f) S=%.2f P=%.2f",
                A.x, A.y, B.x, B.y, C.x, C.y, D.x, D.y, area, P
        );
    }
}