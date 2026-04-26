class HashTable {
    Rhombus[] arr;
    int size;

    HashTable(int size) {
        this.size = size;
        arr = new Rhombus[size];
    }

    // метод множення
    int hashFunc(Rhombus r) {
        double A = 0.618;
        double key = r.area;
        double frac = key * A - (int)(key * A);
        return (int)(frac * size);
    }

    // вставка з квадратичним зондуванням
    boolean insert(Rhombus r) {
        int index = hashFunc(r);

        if (arr[index] == null) {
            arr[index] = r;
            return true;
        }

        for (int i = 1; i < size; i++) {
            int newIndex = (index + i * i) % size;

            if (arr[newIndex] == null) {
                arr[newIndex] = r;
                return true;
            }
        }

        return false;
    }

    void print() {
        for (int i = 0; i < size; i++) {
            if (arr[i] != null)
                System.out.println(i + ": " + arr[i]);
            else
                System.out.println(i + ": empty");
        }
    }

    // 3 рівень — видалення
    void deleteByPerimeter(double maxP) {
        for (int i = 0; i < size; i++) {
            if (arr[i] != null && arr[i].P < maxP) {
                arr[i] = null;
            }
        }
    }
}