public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1" + "\n");
        int[] arrayOne = new int[]{1, 2, 3};
        float[] arrayTwo = {1.57f, 7.654f, 9.986f};
        String[] arrayThree = {"Солнце", "Море", "Горы"};

        System.out.println("Задача 2" + "\n");
        for (int i = 0; i < arrayOne.length; i++) {
            System.out.print(arrayOne[i]);
            if (i < arrayOne.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        for (int i = 0; i < arrayTwo.length; i++) {
            System.out.print(arrayTwo[i]);
            if (i < arrayTwo.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        for (int i = 0; i < arrayThree.length; i++) {
            System.out.print(arrayThree[i]);
            if (i < arrayThree.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\n");


        System.out.println("Задача 3" + "\n");
        for (int i = arrayOne.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.print(arrayOne[i]);
                break;
            }
            System.out.print(arrayOne[i] + ", ");
        }
        System.out.println();
        for (int i = arrayTwo.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.print(arrayTwo[i]);
                break;
            }
            System.out.print(arrayTwo[i] + ", ");
        }
        System.out.println();
        for (int i = arrayThree.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.print(arrayThree[i]);
                break;
            }
            System.out.print(arrayThree[i] + ", ");
        }
        System.out.println("\n");

        System.out.println("Задача 4" + "\n");
        for (int i = 0; i < arrayOne.length; i++) {
            if (arrayOne[i] % 2 != 0) {
                arrayOne[i] += 1;
            }
            System.out.print(arrayOne[i] + ", ");
        }
    }
}

