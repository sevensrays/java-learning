public class Main {
    public static void main(String[] args) {
        int[] temps = {19, 13, 34, 29, 9, 25};
        int maxTemp = temps[0];
        int minTemp = temps[0];

        for (int i = 0; i < temps.length; i++) {
            if (temps[i] > maxTemp) {
                maxTemp = temps[i];
            } else if (temps[i] < minTemp) {
                minTemp = temps[i];
            }
        }
            System.out.println("Найвища темпаратура: " + maxTemp);
            System.out.println("Найнижчка темпаратура: " + minTemp);
        }
    }