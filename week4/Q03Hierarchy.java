package week4;

import java.io.IOException;

/*
 * Object
 *  └── Throwable
 *       ├── Error (serious, unchecked)
 *       │    ├── OutOfMemoryError
 *       │    └── StackOverflowError
 *       └── Exception
 *            ├── IOException (checked)
 *            │    └── FileNotFoundException
 *            ├── SQLException (checked)
 *            └── RuntimeException (unchecked)
 *                 ├── ArithmeticException
 *                 ├── NullPointerException
 *                 ├── IndexOutOfBoundsException
 *                 │    └── ArrayIndexOutOfBoundsException
 *                 └── IllegalArgumentException
 *                      └── NumberFormatException
 *
 * This shows the main classes; the JDK has many more.
 */
public class Q03Hierarchy {
    static void show(Throwable t) {
        System.out.print(t.getClass().getSimpleName());
        for (Class<?> c = t.getClass().getSuperclass(); c != null; c = c.getSuperclass()) {
            System.out.print(" -> " + c.getSimpleName());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        show(new ArithmeticException());
        show(new ArrayIndexOutOfBoundsException());
        show(new NumberFormatException());
        show(new IOException());
        show(new StackOverflowError());
    }
}
