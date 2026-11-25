
public class PlayerData {
    public String nama;

    public int totalPertandingan;

    public int totalMenang;

    public int totalKalah;

    public int totalSeri;

    public int totalRondeMenang;

    public PlayerData() {
        this.nama = "";
        this.totalPertandingan = 0;
        this.totalMenang = 0;
        this.totalKalah = 0;
        this.totalSeri = 0;
        this.totalRondeMenang = 0;
    }

    /**
     * @param nama 
     */
    public PlayerData(String nama) {
        this.nama = nama;
        this.totalPertandingan = 0;
        this.totalMenang = 0;
        this.totalKalah = 0;
        this.totalSeri = 0;
        this.totalRondeMenang = 0;
    }


    @Override
    public String toString() {
        return String.format(
            "Nama: %-15s | Main: %3d | Menang: %3d | Kalah: %3d | Seri: %3d | Ronde Menang: %3d",
            nama, totalPertandingan, totalMenang, totalKalah, totalSeri, totalRondeMenang
        );
    }
}
