import java.util.*;

public class BattleDadu {

    // scanner untuk pembaca input pengguna
    private static final Scanner scanner = new Scanner(System.in);

    // generator angka acak untuk lempar dadu
    private static final Random acak = new Random();

    private static final int LEBAR_GARIS = 55;

    // algoritma permainan
    public static void main(String[] args) {
        tampilkanBanner();

        boolean lanjutProgram = true;
        List<PlayerData> daftarPemain = JsonHandler.bacaSemuaPemain();

        while (lanjutProgram) {
            PlayerData pemain = menuUtamaAndLogin(daftarPemain);

            // statistik pemain
            System.out.println();
            cetakGaris('=');
            System.out.println("  Selamat datang, " + pemain.nama + "!");
            System.out.println("  " + pemain.toString());
            cetakGaris('=');

            int jumlahRonde = tanyaJumlahRonde();

            String hasilPertandingan = jalankanPertandingan(pemain, jumlahRonde);

            pemain.totalPertandingan++;
            if (hasilPertandingan.equals("MENANG")) {
                pemain.totalMenang++;
            } else if (hasilPertandingan.equals("KALAH")) {
                pemain.totalKalah++;
            } else {
                pemain.totalSeri++;
            }

            // menyimpan data pemain ke json
            JsonHandler.updateAtauTambahPemain(daftarPemain, pemain);
            JsonHandler.simpanSemuaPemain(daftarPemain);
            System.out.println("\n  [INFO] Data statistik berhasil disimpan ke players_data.json");

            lanjutProgram = tanyaMainLagi(daftarPemain);
        }

        // pesan keluar
        System.out.println();
        cetakGaris('=');
        System.out.println("  Terima kasih telah bermain Battle Dadu!");
        System.out.println("  Sampai jumpa lagi! (^_^)/");
        cetakGaris('=');
        scanner.close();
    }

    // menu utama

    /**
     *
     * @param daftarPemain 
     * @return
     */
    private static PlayerData menuUtamaAndLogin(List<PlayerData> daftarPemain) {
        System.out.println();
        cetakGaris('=');
        System.out.println("  MENU UTAMA");
        cetakGaris('=');
        System.out.println("  [L] Lihat Leaderboard");
        System.out.println("  [M] Mulai Bermain");
        cetakGaris('-');
        System.out.print("  Pilihan (L/M): ");

        while (true) {
            String pilihan = scanner.nextLine().trim().toUpperCase();   
            if (pilihan.equals("L")) {
                tampilkanLeaderboard(daftarPemain);
                System.out.println();
                cetakGaris('=');
                System.out.println("  MENU UTAMA");
                cetakGaris('=');
                System.out.println("  [L] Lihat Leaderboard");
                System.out.println("  [M] Mulai Bermain");
                cetakGaris('-');
                System.out.print("  Pilihan (L/M): ");
            } else if (pilihan.equals("M")) {
                break;
            } else {
                System.out.print("  [!] Pilihan tidak valid. Masukkan L atau M: ");
            }
        }

        // -input nama pemain
        System.out.println();
        cetakGaris('-');

        String nama = "";
        while (nama.isEmpty()) {
            System.out.print("  Masukkan nama pemain: ");
            nama = scanner.nextLine().trim();

            if (nama.isEmpty()) {
                System.out.println("  [!] Nama tidak boleh kosong. Coba lagi.");
            }
            else if (nama.length() > 20) {
                System.out.println("  [!] Nama terlalu panjang (maks. 20 karakter). Coba lagi.");
                nama = "";
            }
        }

        // pengecekan pemain sudah pernah bermain atau belum
        PlayerData pemain = JsonHandler.cariPemain(daftarPemain, nama);

        if (pemain != null) {
            // Pemain lama ditemukan
            System.out.println("  [v] Profil ditemukan! Selamat datang kembali, " + pemain.nama + ".");
        } else {
            pemain = new PlayerData(nama);
            System.out.println("  [v] Profil baru dibuat untuk: " + pemain.nama);
        }

        return pemain;
    }

    // leaderboard

    /**
     *
     *
     * @param daftarPemain
     */
    private static void tampilkanLeaderboard(List<PlayerData> daftarPemain) {
        System.out.println();
        cetakGaris('=');
        System.out.println("  LEADERBOARD BATTLE DADU");
        System.out.println("  Peringkat berdasarkan Jumlah Pertandingan Menang");
        cetakGaris('=');

        if (daftarPemain == null || daftarPemain.isEmpty()) {
            System.out.println("  Belum ada pemain yang tercatat.");
            System.out.println("  Jadilah yang pertama bermain!");
            cetakGaris('=');
            return;
        }

        List<PlayerData> terurut = new ArrayList<>(daftarPemain);
        terurut.sort((a, b) -> {
            if (b.totalMenang != a.totalMenang) {
                return Integer.compare(b.totalMenang, a.totalMenang);
            }
            else if (b.totalRondeMenang != a.totalRondeMenang) {
                return Integer.compare(b.totalRondeMenang, a.totalRondeMenang);
            }
            else {
                return a.nama.compareToIgnoreCase(b.nama);
            }
        });

        System.out.printf("  %-5s %-16s %5s %6s %5s %5s %7s%n",
            "RANK", "NAMA", "MAIN", "MENANG", "KALAH", "SERI", "RONDE W");
        cetakGaris('-');

        for (int i = 0; i < terurut.size(); i++) {
            PlayerData p = terurut.get(i);
            int rank = i + 1;

            String labelRank;
            if      (rank == 1) labelRank = " [1]";
            else if (rank == 2) labelRank = " [2]";
            else if (rank == 3) labelRank = " [3]";
            else                labelRank = String.format(" #%-3d", rank);

            String namaTampil = p.nama.length() > 15
                ? p.nama.substring(0, 14) + "."
                : p.nama;

            String winRate = p.totalPertandingan > 0
                ? String.format("%.0f%%", (p.totalMenang * 100.0 / p.totalPertandingan))
                : "  -";

            System.out.printf("  %-5s %-16s %5d %6d %5d %5d %7d%n",
                labelRank,
                namaTampil,
                p.totalPertandingan,
                p.totalMenang,
                p.totalKalah,
                p.totalSeri,
                p.totalRondeMenang
            );
        }

        cetakGaris('-');
        System.out.printf("  Total pemain terdaftar: %d orang%n", terurut.size());
        System.out.println();
        System.out.println("  Keterangan kolom:");
        System.out.println("    MAIN    = Total pertandingan dimainkan");
        System.out.println("    MENANG  = Pertandingan dimenangkan (dasar ranking)");
        System.out.println("    KALAH   = Pertandingan dikalahkan");
        System.out.println("    SERI    = Pertandingan berakhir seri");
        System.out.println("    RONDE W = Total ronde dimenangkan (tiebreaker)");
        cetakGaris('=');
    }

    // jumlah ronde

    /**
     * @return 
     */
    private static int tanyaJumlahRonde() {
        int jumlahRonde = 0;

        while (jumlahRonde <= 0) {
            System.out.print("\n  Berapa ronde yang ingin dimainkan? (mis. 3, 5, 7): ");
            String input = scanner.nextLine().trim();

            try {
                jumlahRonde = Integer.parseInt(input);
                if (jumlahRonde <= 0) {
                    System.out.println("  [!] Jumlah ronde harus berupa angka positif. Coba lagi.");
                } else if (jumlahRonde > 100) {
                    System.out.println("  [!] Maksimum 100 ronde dalam satu pertandingan. Coba lagi.");
                    jumlahRonde = 0;
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Input tidak valid. Masukkan angka bulat positif. Coba lagi.");
            }
        }

        return jumlahRonde;
    }

    // algoritma permainan beralan

    /**
     *
     * @param pemain       
     * @param jumlahRonde  
     * @return 
     */
    private static String jalankanPertandingan(PlayerData pemain, int jumlahRonde) {
        int rondeVsPemain   = 0; 
        int rondeVsKomputer = 0; 
        int rondeSeri       = 0; 

        System.out.println();
        cetakGaris('=');
        System.out.println("  PERTANDINGAN DIMULAI!");
        System.out.printf("  %s VS Komputer | %d Ronde%n", pemain.nama, jumlahRonde);
        cetakGaris('=');

        for (int ronde = 1; ronde <= jumlahRonde; ronde++) {
            System.out.println();
            cetakGaris('-');
            System.out.printf("  RONDE %d dari %d%n", ronde, jumlahRonde);
            cetakGaris('-');

            System.out.print("  Tekan [ENTER] untuk melempar dadu...");
            scanner.nextLine();

            int dadu1Pemain = acak.nextInt(6) + 1;
            int dadu2Pemain = acak.nextInt(6) + 1;
            int totalPemain = dadu1Pemain + dadu2Pemain;

            System.out.println("\n  >>> " + pemain.nama.toUpperCase() + " <<<");
            DiceAnimator.animasiLempar(dadu1Pemain, dadu2Pemain, pemain.nama);

            int dadu1Komputer = acak.nextInt(6) + 1;
            int dadu2Komputer = acak.nextInt(6) + 1;
            int totalKomputer = dadu1Komputer + dadu2Komputer;

            System.out.println("\n  >>> KOMPUTER <<<");
            DiceAnimator.animasiLempar(dadu1Komputer, dadu2Komputer, "Komputer");

            // penentuan pemenang
            System.out.println();
            cetakGaris('-');
            System.out.printf("  Hasil Ronde %d:%n", ronde);
            System.out.printf("  %-15s: %d (Dadu: %d + %d)%n",
                pemain.nama, totalPemain, dadu1Pemain, dadu2Pemain);
            System.out.printf("  %-15s: %d (Dadu: %d + %d)%n",
                "Komputer", totalKomputer, dadu1Komputer, dadu2Komputer);
            System.out.println();

            String hasilRonde;
            if (totalPemain > totalKomputer) {
                rondeVsPemain++;
                pemain.totalRondeMenang++;
                hasilRonde = "MENANG";
                System.out.println("  [**] " + pemain.nama + " MENANG ronde ini!");
                DiceAnimator.animasiHasilRonde("MENANG");
            } else if (totalKomputer > totalPemain) {
                rondeVsKomputer++;
                hasilRonde = "KALAH";
                System.out.println("  [PC] Komputer MENANG ronde ini!");
                DiceAnimator.animasiHasilRonde("KALAH");
            } else {
                rondeSeri++;
                hasilRonde = "SERI";
                System.out.println("  [==] Ronde ini SERI!");
                DiceAnimator.animasiHasilRonde("SERI");
            }

            tampilkanScoreboard(pemain.nama, rondeVsPemain, rondeVsKomputer, rondeSeri, jumlahRonde);

            if (ronde < jumlahRonde) {
                try { Thread.sleep(500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        }

        return tampilkanHasilAkhir(pemain, jumlahRonde,
            rondeVsPemain, rondeVsKomputer, rondeSeri);
    }

    // scoreboard

    /**
     *
     * @param namaPemain        
     * @param rondePemain      
     * @param rondeKomputer    
     * @param rondeSeri         
     * @param totalRonde        
     */
    private static void tampilkanScoreboard(String namaPemain,
            int rondePemain, int rondeKomputer, int rondeSeri, int totalRonde) {
        System.out.println();
        cetakGaris('=');
        System.out.println("  SCOREBOARD");
        cetakGaris('=');
        System.out.printf("  %-20s : %d ronde%n", namaPemain, rondePemain);
        System.out.printf("  %-20s : %d ronde%n", "Komputer", rondeKomputer);
        System.out.printf("  %-20s : %d ronde%n", "Seri", rondeSeri);
        System.out.printf("  %-20s : %d dari %d%n",
            "Ronde Selesai", rondePemain + rondeKomputer + rondeSeri, totalRonde);
        cetakGaris('=');
    }

    // hasil akhir
    /**
     *
     * @param pemain            
     * @param totalRonde        
     * @param rondePemain       
     * @param rondeKomputer     
     * @param rondeSeri         
     * @return 
     */
    private static String tampilkanHasilAkhir(PlayerData pemain, int totalRonde,
            int rondePemain, int rondeKomputer, int rondeSeri) {

        System.out.println();
        cetakGaris('*');
        System.out.println("  *** HASIL AKHIR PERTANDINGAN ***");
        cetakGaris('*');
        System.out.printf("  %-20s : %d ronde menang%n", pemain.nama, rondePemain);
        System.out.printf("  %-20s : %d ronde menang%n", "Komputer", rondeKomputer);
        System.out.printf("  %-20s : %d ronde%n", "Seri", rondeSeri);
        System.out.println();

        String hasilAkhir;
        if (rondePemain > rondeKomputer) {
            hasilAkhir = "MENANG";
            System.out.println("  SELAMAT! " + pemain.nama.toUpperCase() + " MENANG PERTANDINGAN!");
        } else if (rondeKomputer > rondePemain) {
            hasilAkhir = "KALAH";
            System.out.println("  Sayang sekali, KOMPUTER MENANG pertandingan ini.");
            System.out.println("  Jangan menyerah, coba lagi!");
        } else {
            hasilAkhir = "SERI";
            System.out.println("  PERTANDINGAN BERAKHIR SERI! Sama-sama hebat!");
        }

        System.out.println();
        cetakGaris('-');
        System.out.println("  STATISTIK " + pemain.nama.toUpperCase() + " (Setelah Pertandingan Ini):");
        System.out.println("  Pertandingan Dimainkan : " + (pemain.totalPertandingan + 1));
        System.out.println("  Pertandingan Menang    : " + (pemain.totalMenang + (hasilAkhir.equals("MENANG") ? 1 : 0)));
        System.out.println("  Pertandingan Kalah     : " + (pemain.totalKalah + (hasilAkhir.equals("KALAH") ? 1 : 0)));
        System.out.println("  Pertandingan Seri      : " + (pemain.totalSeri + (hasilAkhir.equals("SERI") ? 1 : 0)));
        System.out.println("  Total Ronde Menang     : " + pemain.totalRondeMenang);
        cetakGaris('*');

        return hasilAkhir;
    }

    // menanyakan bermain lagi

    /**
     *
     * @param daftarPemain 
     * @return 
     */
    private static boolean tanyaMainLagi(List<PlayerData> daftarPemain) {
        System.out.println();

        while (true) {
            System.out.println("  Apa yang ingin kamu lakukan selanjutnya?");
            System.out.println("  [1] Main lagi (pemain yang sama)");
            System.out.println("  [2] Ganti pemain");
            System.out.println("  [3] Lihat Leaderboard");
            System.out.println("  [4] Keluar");
            System.out.print("  Pilihan (1/2/3/4): ");

            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    return true;
                case "2":
                    return true;
                case "3":
                    tampilkanLeaderboard(daftarPemain);
                    System.out.println();
                    break; 
                case "4":
                    return false;
                default:
                    System.out.println("  [!] Pilihan tidak valid. Masukkan 1, 2, 3, atau 4.");
                    System.out.println();
            }
        }
    }

    // tampilan


    private static void tampilkanBanner() {
        cetakGaris('=');
        System.out.println("  ____        _   _   _        ____            _       ");
        System.out.println(" | __ )  __ _| |_| |_| | ___  |  _ \\  __ _  __| |_   _");
        System.out.println(" |  _ \\ / _` | __| __| |/ _ \\ | | | |/ _` |/ _` | | | |");
        System.out.println(" | |_) | (_| | |_| |_| |  __/ | |_| | (_| | (_| | |_| |");
        System.out.println(" |____/ \\__,_|\\__|\\__|_|\\___| |____/ \\__,_|\\__,_|\\__,_|");
        System.out.println();
        cetakGaris('=');
    }

    /**
     * 
     *
     * @param karakter 
     */
    private static void cetakGaris(char karakter) {
        System.out.println("  " + String.valueOf(karakter).repeat(LEBAR_GARIS));
    }
}
