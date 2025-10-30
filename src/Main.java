import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] novcanice = new int[7];
        novcanice[0] = 500;
        novcanice[1] = 200;
        novcanice[2] = 100;
        novcanice[3] = 50;
        novcanice[4] = 20;
        novcanice[5] = 10;
        novcanice[6] = 5;

        double[] kovanice = new double[8];
        kovanice[0] = 2;
        kovanice[1] = 1;
        kovanice[2] = 0.5;
        kovanice[3] = 0.2;
        kovanice[4] = 0.1;
        kovanice[5] = 0.05;
        kovanice[6] = 0.02;
        kovanice[7] = 0.01;

        Scanner sc = new Scanner(System.in);

        System.out.println("unesite iznos koji je potrebno vratiti korisniku:");
        double iznos = sc.nextDouble();
        double preostaliIznos = iznos;
        for (int apoen : novcanice) {
            int brojKomada = (int) (preostaliIznos/apoen);
            if (brojKomada > 0) {
                System.out.println(apoen + " € x " + brojKomada);
                preostaliIznos -= brojKomada * apoen;
            }
        }
        for (double apoen : kovanice) {
            int brojKomada = (int)(Math.round(preostaliIznos * 100) / Math.round(apoen * 100));
            if (brojKomada > 0) {
                System.out.println(apoen + " € x " + brojKomada);
                preostaliIznos -= brojKomada * apoen;
            }
        }
    }
}
