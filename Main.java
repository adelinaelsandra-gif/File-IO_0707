import java.util.ArrayList;
import java.util.List;

public class Main {
public static void main(String[] args) {
    
    List<Buku> daftarBuku = new ArrayList<>();
    daftarBuku.add(new Buku("Pemrograman 2", 4));
    daftarBuku.add(new Buku("Matematika", 2));
    daftarBuku.add(new Buku("Dongeng", 3));
    daftarBuku.add(new Buku("Bahasa Indonesia", 5));
    daftarBuku.add(new Buku("Bahasa Inggris", 6));
    daftarBuku.add(new Buku("Cerita", 8));
    daftarBuku.add(new Buku("Novel", 9));
    daftarBuku.add(new Buku("Gambar", 3));
    daftarBuku.add(new Buku("Tulis", 4));
    daftarBuku.add(new Buku("Membaca", 4));

    BukuFileIO.simpanKeFile(daftarBuku, "data_buku.txt");
}
}
    
