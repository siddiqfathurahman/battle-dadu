import java.io.*;
import java.util.*;

public class JsonHandler {

    private static final String FILE_NAME = "players_data.json";

    /**
     *
     * @return 
     */
    public static List<PlayerData> bacaSemuaPemain() {
        List<PlayerData> daftarPemain = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists() || file.length() == 0) {
            return daftarPemain;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder sb = new StringBuilder();
            String baris;
            while ((baris = reader.readLine()) != null) {
                sb.append(baris.trim());
            }

            String isiJson = sb.toString().trim();

            if (!isiJson.startsWith("[") || !isiJson.endsWith("]")) {
                return daftarPemain;
            }

            isiJson = isiJson.substring(1, isiJson.length() - 1).trim();
            if (isiJson.isEmpty()) {
                return daftarPemain;
            }

            List<String> objekJson = pecahObjekJson(isiJson);

            for (String objek : objekJson) {
                PlayerData pemain = parseObjekPemain(objek);
                if (pemain != null && !pemain.nama.isEmpty()) {
                    daftarPemain.add(pemain);
                }
            }

        } catch (IOException e) {
            System.out.println("[PERINGATAN] Gagal membaca file data: " + e.getMessage());
        }

        return daftarPemain;
    }

    /**
     *
     * @param daftarPemain 
     */
    public static void simpanSemuaPemain(List<PlayerData> daftarPemain) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            writer.println("[");
            for (int i = 0; i < daftarPemain.size(); i++) {
                PlayerData p = daftarPemain.get(i);
                writer.println("  {");
                writer.println("    \"nama\": \"" + escapeJson(p.nama) + "\",");
                writer.println("    \"totalPertandingan\": " + p.totalPertandingan + ",");
                writer.println("    \"totalMenang\": " + p.totalMenang + ",");
                writer.println("    \"totalKalah\": " + p.totalKalah + ",");
                writer.println("    \"totalSeri\": " + p.totalSeri + ",");
                writer.println("    \"totalRondeMenang\": " + p.totalRondeMenang);
                if (i < daftarPemain.size() - 1) {
                    writer.println("  },");
                } else {
                    writer.println("  }");
                }
            }
            writer.println("]");
        } catch (IOException e) {
            System.out.println("[PERINGATAN] Gagal menyimpan data pemain: " + e.getMessage());
        }
    }

    /**
     *
     * @param daftarPemain 
     * @param nama         
     * @return 
     */
    public static PlayerData cariPemain(List<PlayerData> daftarPemain, String nama) {
        for (PlayerData p : daftarPemain) {
            if (p.nama.equalsIgnoreCase(nama)) {
                return p;
            }
        }
        return null;
    }

    /**
     *
     * @param daftarPemain 
     * @param pemain       
     */
    public static void updateAtauTambahPemain(List<PlayerData> daftarPemain, PlayerData pemain) {
        for (int i = 0; i < daftarPemain.size(); i++) {
            if (daftarPemain.get(i).nama.equalsIgnoreCase(pemain.nama)) {
                daftarPemain.set(i, pemain);
                return;
            }
        }
        daftarPemain.add(pemain);
    }


    /**
     *
     * @param isiArray 
     * @return
     */
    private static List<String> pecahObjekJson(String isiArray) {
        List<String> hasil = new ArrayList<>();
        int kedalaman = 0;
        StringBuilder saat = new StringBuilder();

        for (char c : isiArray.toCharArray()) {
            if (c == '{') {
                kedalaman++;
                saat.append(c);
            } else if (c == '}') {
                kedalaman--;
                saat.append(c);
                if (kedalaman == 0) {
                    hasil.add(saat.toString().trim());
                    saat = new StringBuilder();
                }
            } else {
                saat.append(c);
            }
        }

        return hasil;
    }

    /**
     *
     * @param objekJson 
     * @return 
     */
    private static PlayerData parseObjekPemain(String objekJson) {
        PlayerData pemain = new PlayerData();

        String nama = ambilNilaiString(objekJson, "nama");
        if (nama != null) pemain.nama = nama;

        Integer totalPertandingan = ambilNilaiInt(objekJson, "totalPertandingan");
        if (totalPertandingan != null) pemain.totalPertandingan = totalPertandingan;

        Integer totalMenang = ambilNilaiInt(objekJson, "totalMenang");
        if (totalMenang != null) pemain.totalMenang = totalMenang;

        Integer totalKalah = ambilNilaiInt(objekJson, "totalKalah");
        if (totalKalah != null) pemain.totalKalah = totalKalah;

        Integer totalSeri = ambilNilaiInt(objekJson, "totalSeri");
        if (totalSeri != null) pemain.totalSeri = totalSeri;

        Integer totalRondeMenang = ambilNilaiInt(objekJson, "totalRondeMenang");
        if (totalRondeMenang != null) pemain.totalRondeMenang = totalRondeMenang;

        return pemain;
    }

    // pencarian pemain berdasarkan nama

    /**
     *
     * @param json 
     * @param key  
     * @return 
     */
    private static String ambilNilaiString(String json, String key) {
        String pola = "\"" + key + "\"";
        int idxKey = json.indexOf(pola);
        if (idxKey == -1) return null;

        int idxTitikDua = json.indexOf(":", idxKey + pola.length());
        if (idxTitikDua == -1) return null;

        int idxKutipBuka = json.indexOf("\"", idxTitikDua + 1);
        if (idxKutipBuka == -1) return null;

        int idxKutipTutup = json.indexOf("\"", idxKutipBuka + 1);
        if (idxKutipTutup == -1) return null;

        return json.substring(idxKutipBuka + 1, idxKutipTutup);
    }

    // pencarian nilai int berdasarkan nama

    /**
     *
     * @param json
     * @param key 
     * @return 
     */
    private static Integer ambilNilaiInt(String json, String key) {
        String pola = "\"" + key + "\"";
        int idxKey = json.indexOf(pola);
        if (idxKey == -1) return null;

        int idxTitikDua = json.indexOf(":", idxKey + pola.length());
        if (idxTitikDua == -1) return null;

        String sisa = json.substring(idxTitikDua + 1).trim();

        StringBuilder angka = new StringBuilder();
        for (char c : sisa.toCharArray()) {
            if (Character.isDigit(c) || c == '-') {
                angka.append(c);
            } else if (angka.length() > 0) {
                break;
            }
        }

        if (angka.length() == 0) return null;

        try {
            return Integer.parseInt(angka.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     *
     * @param teks 
     * @return
     */
    private static String escapeJson(String teks) {
        if (teks == null) return "";
        return teks.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }
}
