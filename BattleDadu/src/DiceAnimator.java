import java.util.*;


public class DiceAnimator {
    private static final String[][] WAJAH_DADU = {
        // dadu 1
        {
            "+-------+",
            "|       |",
            "|   *   |",
            "|       |",
            "+-------+"
        },
        // dadu 2
        {
            "+-------+",
            "| *     |",
            "|       |",
            "|     * |",
            "+-------+"
        },
        // dadu 3
        {
            "+-------+",
            "| *     |",
            "|   *   |",
            "|     * |",
            "+-------+"
        },
        // dadu 4
        {
            "+-------+",
            "| *   * |",
            "|       |",
            "| *   * |",
            "+-------+"
        },
        // dadu 5
        {
            "+-------+",
            "| *   * |",
            "|   *   |",
            "| *   * |",
            "+-------+"
        },
        // dadu 6
        {
            "+-------+",
            "| *   * |",
            "| *   * |",
            "| *   * |",
            "+-------+"
        }
    };

    /**
     *
     * @param nilai1 
     * @param nilai2 
     * @param namaPihak 
     */
    public static void animasiLempar(int nilai1, int nilai2, String namaPihak) {
        Random acak = new Random();
        int jumlahFrame = 6; 

        System.out.println("\n  " + namaPihak + " sedang melempar dadu...");

        try {
            for (int frame = 0; frame < jumlahFrame; frame++) {
                int acak1 = acak.nextInt(6) + 1;
                int acak2 = acak.nextInt(6) + 1;

                System.out.print("\r  [");
                for (int j = 0; j <= frame; j++) System.out.print("=");
                for (int j = frame + 1; j < jumlahFrame; j++) System.out.print(" ");
                System.out.print("] ");

                String[] simbol = {"|", "/", "-", "\\"};
                System.out.print(simbol[frame % 4] + " " + simbol[(frame + 1) % 4]);

                long delay = 100 + (frame * 60L);
                Thread.sleep(delay);
            }

            System.out.println(); 

            tampilkanDuaDadu(nilai1, nilai2);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            tampilkanDuaDadu(nilai1, nilai2);
        }
    }

    /**
     *
     * @param nilai1 
     * @param nilai2 
     */
    public static void tampilkanDuaDadu(int nilai1, int nilai2) {
        int idx1 = Math.max(0, Math.min(5, nilai1 - 1));
        int idx2 = Math.max(0, Math.min(5, nilai2 - 1));

        String[] wajah1 = WAJAH_DADU[idx1];
        String[] wajah2 = WAJAH_DADU[idx2];

        System.out.println("  Dadu 1          Dadu 2");
        for (int baris = 0; baris < wajah1.length; baris++) {
            System.out.println("  " + wajah1[baris] + "   " + wajah2[baris]);
        }

        System.out.printf("  Nilai: %-4d        Nilai: %-4d%n", nilai1, nilai2);
        System.out.printf("  Total: %d + %d = %d%n", nilai1, nilai2, nilai1 + nilai2);
    }

    /**
     *
     * @param hasil 
     */
    public static void animasiHasilRonde(String hasil) {
        try {
            switch (hasil.toUpperCase()) {
                case "MENANG":
                    System.out.print("  ");
                    for (int i = 0; i < 3; i++) {
                        System.out.print("★ ");
                        Thread.sleep(150);
                    }
                    System.out.println();
                    break;
                case "KALAH":
                    System.out.print("  ");
                    for (int i = 0; i < 3; i++) {
                        System.out.print("✗ ");
                        Thread.sleep(150);
                    }
                    System.out.println();
                    break;
                case "SERI":
                    System.out.print("  ");
                    for (int i = 0; i < 3; i++) {
                        System.out.print("= ");
                        Thread.sleep(150);
                    }
                    System.out.println();
                    break;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
