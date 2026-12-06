package ipap.finalproject;

public class KayakLogic {

    public static int countKayaks(int[] massa, int gruzopod) {
        int min = 0;
        int max = massa.length - 1;
        int countKayak = 0;
        while (min <= max) {
            if (massa[min] + massa[max] <= gruzopod) {
                countKayak++;
                min++;
                max--;
            } else {
                max--;
                countKayak++;
            }
        }
        return countKayak;
    }
}