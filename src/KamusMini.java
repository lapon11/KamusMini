
import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class KamusMini extends JFrame {

    private HashMap<String, String> kamus;
    private JTextField inputKata;
    private JTextField hasilTerjemahan;

    public KamusMini() {
        kamus = new HashMap<>();

        // Memasukkan 100+ kosakata Inggris ke Indonesia
        isiKamus();

        setTitle("Kamus Mini Inggris - Indonesia");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel utama
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(220, 230, 245));

        // Judul
        JLabel judul = new JLabel("KAMUS MINI");
        judul.setFont(new Font("Arial", Font.BOLD, 24));
        judul.setBounds(125, 20, 220, 35);
        panel.add(judul);

        JLabel subJudul = new JLabel("Inggris - Indonesia");
        subJudul.setFont(new Font("Arial", Font.PLAIN, 14));
        subJudul.setBounds(155, 55, 180, 25);
        panel.add(subJudul);

        // Label kata
        JLabel labelKata = new JLabel("Kata");
        labelKata.setFont(new Font("Arial", Font.BOLD, 14));
        labelKata.setBounds(40, 110, 100, 30);
        panel.add(labelKata);

        // Input kata
        inputKata = new JTextField();
        inputKata.setBounds(145, 110, 240, 30);
        inputKata.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(inputKata);

        // Label terjemahan
        JLabel labelHasil = new JLabel("Terjemahan");
        labelHasil.setFont(new Font("Arial", Font.BOLD, 14));
        labelHasil.setBounds(40, 160, 100, 30);
        panel.add(labelHasil);

        // Output terjemahan
        hasilTerjemahan = new JTextField();
        hasilTerjemahan.setBounds(145, 160, 240, 30);
        hasilTerjemahan.setFont(new Font("Arial", Font.PLAIN, 14));
        hasilTerjemahan.setEditable(false);
        panel.add(hasilTerjemahan);

        // Tombol terjemahkan
        JButton tombol = new JButton("Terjemahkan");
        tombol.setBounds(145, 215, 140, 35);
        tombol.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(tombol);

        // Aksi tombol
        tombol.addActionListener(e -> terjemahkan());

        // Enter untuk mencari kata
        inputKata.addActionListener(e -> terjemahkan());

        add(panel);
    }

    // Method untuk mencari terjemahan
    private void terjemahkan() {
        String kata = inputKata.getText().trim().toLowerCase();

        if (kata.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silakan masukkan kata terlebih dahulu!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            String arti = kamus.get(kata);

            if (arti == null) {
                throw new Exception("Kata tidak ada di kamus");
            }

            hasilTerjemahan.setText(arti);

        } catch (Exception e) {
            hasilTerjemahan.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    "Kata tidak ada di kamus",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // Method untuk mengisi kamus
    private void isiKamus() {

        kamus.put("apple", "Apel");
        kamus.put("book", "Buku");
        kamus.put("water", "Air");
        kamus.put("house", "Rumah");
        kamus.put("school", "Sekolah");
        kamus.put("student", "Siswa");
        kamus.put("teacher", "Guru");
        kamus.put("computer", "Komputer");
        kamus.put("keyboard", "Papan ketik");
        kamus.put("mouse", "Tetikus");
        kamus.put("table", "Meja");
        kamus.put("chair", "Kursi");
        kamus.put("door", "Pintu");
        kamus.put("window", "Jendela");
        kamus.put("car", "Mobil");
        kamus.put("motorcycle", "Sepeda motor");
        kamus.put("bicycle", "Sepeda");
        kamus.put("road", "Jalan");
        kamus.put("city", "Kota");
        kamus.put("village", "Desa");

        kamus.put("food", "Makanan");
        kamus.put("rice", "Nasi");
        kamus.put("bread", "Roti");
        kamus.put("milk", "Susu");
        kamus.put("coffee", "Kopi");
        kamus.put("tea", "Teh");
        kamus.put("sugar", "Gula");
        kamus.put("salt", "Garam");
        kamus.put("fish", "Ikan");
        kamus.put("chicken", "Ayam");
        kamus.put("meat", "Daging");
        kamus.put("egg", "Telur");
        kamus.put("vegetable", "Sayuran");
        kamus.put("fruit", "Buah");
        kamus.put("banana", "Pisang");
        kamus.put("orange", "Jeruk");
        kamus.put("mango", "Mangga");
        kamus.put("watermelon", "Semangka");
        kamus.put("potato", "Kentang");
        kamus.put("tomato", "Tomat");

        kamus.put("morning", "Pagi");
        kamus.put("afternoon", "Siang");
        kamus.put("evening", "Sore");
        kamus.put("night", "Malam");
        kamus.put("today", "Hari ini");
        kamus.put("tomorrow", "Besok");
        kamus.put("yesterday", "Kemarin");
        kamus.put("week", "Minggu");
        kamus.put("month", "Bulan");
        kamus.put("year", "Tahun");
        kamus.put("time", "Waktu");
        kamus.put("day", "Hari");
        kamus.put("hour", "Jam");
        kamus.put("minute", "Menit");
        kamus.put("second", "Detik");

        kamus.put("happy", "Bahagia");
        kamus.put("sad", "Sedih");
        kamus.put("angry", "Marah");
        kamus.put("beautiful", "Cantik");
        kamus.put("handsome", "Tampan");
        kamus.put("good", "Baik");
        kamus.put("bad", "Buruk");
        kamus.put("big", "Besar");
        kamus.put("small", "Kecil");
        kamus.put("long", "Panjang");
        kamus.put("short", "Pendek");
        kamus.put("fast", "Cepat");
        kamus.put("slow", "Lambat");
        kamus.put("strong", "Kuat");
        kamus.put("weak", "Lemah");

        kamus.put("run", "Berlari");
        kamus.put("walk", "Berjalan");
        kamus.put("eat", "Makan");
        kamus.put("drink", "Minum");
        kamus.put("sleep", "Tidur");
        kamus.put("read", "Membaca");
        kamus.put("write", "Menulis");
        kamus.put("study", "Belajar");
        kamus.put("work", "Bekerja");
        kamus.put("play", "Bermain");
        kamus.put("listen", "Mendengarkan");
        kamus.put("speak", "Berbicara");
        kamus.put("watch", "Menonton");
        kamus.put("buy", "Membeli");
        kamus.put("sell", "Menjual");

        kamus.put("love", "Cinta");
        kamus.put("friend", "Teman");
        kamus.put("family", "Keluarga");
        kamus.put("father", "Ayah");
        kamus.put("mother", "Ibu");
        kamus.put("brother", "Saudara laki-laki");
        kamus.put("sister", "Saudara perempuan");
        kamus.put("child", "Anak");
        kamus.put("people", "Orang-orang");
        kamus.put("person", "Orang");
        kamus.put("money", "Uang");
        kamus.put("phone", "Telepon");
        kamus.put("internet", "Internet");
        kamus.put("music", "Musik");
        kamus.put("language", "Bahasa");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            KamusMini aplikasi = new KamusMini();
            aplikasi.setVisible(true);
        });
    }
}
