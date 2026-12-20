package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 *
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** Хоёр бүхэл тооны үржвэр. */
    public int multiply(int a, int b) {
        return a * b;
    }

    /** Хуваалтын бутархай хэсгийг тэг рүү тасална. */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    /**
     * a нь b-ийн хэдэн хувь болохыг тооцно.
     * Суурь b тэг үед хувь тодорхойгүй тул даалгаврын дагуу 0 буцаана.
     * Харин {@link #divide(int, int)} энэ үед IllegalArgumentException шиднэ.
     */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
