//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static <T extends Comparable<T>> T[] ssort(T array[]) {
        if (array == null || array.length == 0) {
            return array;
        }
        // Selection sort
        int i, j, lowi;
        T tmp;

        for (i = 0; i < array.length; i++) {
            lowi = i;

            for (j = i + 1; j < array.length; j++) {
                if (array[lowi].compareTo(array[j]) > 0) {
                    lowi = j;
                }
            }

            if (lowi != i) {
                tmp = array[lowi];
                array[lowi] = array[i];
                array[i] = tmp;
            }
        }

        return array;
    }

    public static <T extends Comparable<T>> T[] isort(T array[]) {
        int i, j, nind;
        T tmp;

        for (i = 1; i < array.length; i++) {
            tmp = array[i];
            j = i - 1;
            while (j >= 0 && )
        }

        return array;
    }

    public static void printArray(Object array[]) {
        for (Object o : array) {
            System.out.println(o);
        }
    }

    public static void main(String[] args) {
        String strs[] = { "helicopter", "Tomato", "Fruit", "Soup", "adfgafgadfg" };
        String strs0[] = { "Tomato","helicopter",  "Fruit", "Soup", "adfgafgadfg" };
        Main.printArray(Main.isort(strs0));
        Main.printArray(Main.ssort(strs));
    }
}