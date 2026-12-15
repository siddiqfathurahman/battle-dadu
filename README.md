Terdapat **23 method**


### `BattleDadu.java` — 10 method

| Method | Fungsi |
|---|---|
| `main(String[] args)` | Menjalankan alur utama permainan, memperbarui statistik, dan menyimpan data pemain. |
| `menuUtamaAndLogin(List<PlayerData> daftarPemain)` | Menampilkan menu, menerima nama, dan mencari atau membuat profil pemain. |
| `tampilkanLeaderboard(List<PlayerData> daftarPemain)` | Menampilkan peringkat dan statistik pemain. |
| `tanyaJumlahRonde()` | Meminta jumlah ronde dan memvalidasi input. |
| `jalankanPertandingan(PlayerData pemain, int jumlahRonde)` | Menjalankan ronde permainan, melempar dadu, dan menentukan hasil pertandingan. |
| `tampilkanScoreboard(String namaPemain, int rondePemain, int rondeKomputer, int rondeSeri, int totalRonde)` | Menampilkan skor sementara pertandingan. |
| `tampilkanHasilAkhir(PlayerData pemain, int totalRonde, int rondePemain, int rondeKomputer, int rondeSeri)` | Menentukan dan menampilkan hasil akhir beserta statistik pemain. |
| `tanyaMainLagi(List<PlayerData> daftarPemain)` | Menanyakan tindakan selanjutnya setelah pertandingan. |
| `tampilkanBanner()` | Menampilkan banner permainan. |
| `cetakGaris(char karakter)` | Mencetak garis pemisah. |

### `DiceAnimator.java` — 3 method

| Method | Fungsi |
|---|---|
| `animasiLempar(int nilai1, int nilai2, String namaPihak)` | Menampilkan animasi lemparan dan hasil dua dadu. |
| `tampilkanDuaDadu(int nilai1, int nilai2)` | Menggambar dua dadu dan menampilkan nilainya. |
| `animasiHasilRonde(String hasil)` | Menampilkan animasi berdasarkan hasil ronde. |

### `JsonHandler.java` — 9 method

| Method | Fungsi |
|---|---|
| `bacaSemuaPemain()` | Membaca data pemain dari file JSON. |
| `simpanSemuaPemain(List<PlayerData> daftarPemain)` | Menyimpan daftar pemain ke file JSON. |
| `cariPemain(List<PlayerData> daftarPemain, String nama)` | Mencari pemain berdasarkan nama. |
| `updateAtauTambahPemain(List<PlayerData> daftarPemain, PlayerData pemain)` | Memperbarui data pemain yang ada atau menambahkan pemain baru. |
| `pecahObjekJson(String isiArray)` | Memisahkan objek-objek pemain dari isi array JSON. |
| `parseObjekPemain(String objekJson)` | Mengubah objek JSON menjadi data pemain. |
| `ambilNilaiString(String json, String key)` | Mengambil nilai string dari objek JSON berdasarkan key. |
| `ambilNilaiInt(String json, String key)` | Mengambil nilai integer dari objek JSON berdasarkan key. |
| `escapeJson(String teks)` | Melakukan escape karakter khusus pada teks agar aman ditulis ke JSON. |

### `PlayerData.java` — 1 method

| Method | Fungsi |
|---|---|
| `toString()` | Menghasilkan representasi teks statistik pemain. |
