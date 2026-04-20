import java.util.*;

class User {
    private String nama;
    protected int jumlahPinjam = 0;

    private String telp;
    private String alamat;

    public User(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setData(String nama, String telp, String alamat) {
        this.nama = nama;
        this.telp = telp;
        this.alamat = alamat;
    }

    public String getTelp() {
        return telp;
    }

    public String getAlamat() {
        return alamat;
    }
}

class Member extends User {
    public Member(String nama) {
        super(nama);
    }
}

class Book {
    public String title;
    public String status;

    public Book(String title, String status) {
        this.title = title;
        this.status = status;
    }
}

class Borrowing {
    public Book book;
    public String status;
    public int total;
    public String nama, telp, alamat;

    public Borrowing(Book book, int hari, String nama, String telp, String alamat) {
        this.book = book;
        this.total = hari * 5000;
        this.status = "sedang dipinjam";
        this.nama = nama;
        this.telp = telp;
        this.alamat = alamat;
    }

    public void bayar() {
        System.out.println("Total bayar: " + total);
    }

    public void bayar(int uang) {
        System.out.println("Bayar: " + uang);
    }
}

class Library {
    private final List<Book> books = new ArrayList<>();
    private final List<Borrowing> history = new ArrayList<>();

    // INIT 10 BUKU
    public void initBooks() {
        books.add(new Book("Buku Dasar Pemrograman", "tersedia"));
        books.add(new Book("Buku Struktur Data dan Algoritma", "booked"));
        books.add(new Book("Buku Pemrograman Berorientasi Objek", "booked"));
        books.add(new Book("Buku Algoritma Pemrograman", "tersedia"));
        books.add(new Book("Buku Jaringan Komputer", "tersedia"));
        books.add(new Book("Buku Pengantar Kecerdasan Arificial (AI)", "booked"));
        books.add(new Book("Buku Sistem Basis Data", "tersedia"));
        books.add(new Book("Buku Interaksi Manusia dan Komputer", "booked"));
        books.add(new Book("Buku Keamanan Sistem Komputer", "tersedia"));
        books.add(new Book("Buku Pemrograman Web", "tersedia"));
    }

    public void tampilBuku() {
    System.out.printf("\n%-3s %-40s | %-10s\n", "No", "Judul Buku", "Status");
    System.out.println("----------------------------------------------------------");

    for (int i = 0; i < books.size(); i++) {
        System.out.printf("%-3d %-40s | %-10s\n",
                (i + 1),
                books.get(i).title,
                books.get(i).status);
    }
}

    public void booking(Scanner sc, Member user) {
        if (user.jumlahPinjam >= 2) {
            System.out.println("Maksimal pinjam 2 buku!");
            return;
        }

        tampilBuku();
        System.out.print("Pilih buku: ");
        int pilih = sc.nextInt();
        sc.nextLine();

        if (pilih < 1 || pilih > books.size()) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        Book b = books.get(pilih - 1);

        if (b.status.equals("tersedia")) {
            prosesPinjam(sc, user, b);
        } else {
            System.out.println("1. Menunggu antrean");
            System.out.println("2. Tidak jadi");
            int opsi = sc.nextInt();
            sc.nextLine();

            if (opsi == 1) {
                prosesPinjam(sc, user, b);
                history.get(history.size() - 1).status = "sedang dalam antrean peminjaman";
                user.jumlahPinjam--;
            } else {
                System.out.println("Kembali ke menu...");
            }
        }
    }

    private void prosesPinjam(Scanner sc, Member user, Book b) {
        System.out.print("Isi Data Diri Peminjam");
        sc.nextLine();
        System.out.print("Nama: ");
        String nama = sc.nextLine();

        System.out.print("No Telp: ");
        String telp = sc.nextLine();

        System.out.print("Alamat: ");
        String alamat = sc.nextLine();

        System.out.print("Lama pinjam (hari): ");
        int hari = sc.nextInt();
        sc.nextLine();

        Borrowing br = new Borrowing(b, hari, nama, telp, alamat);
        br.bayar();

        history.add(br);
        user.jumlahPinjam++;
        b.status = "booked";

        user.setData(nama, telp, alamat);

        System.out.println("Berhasil dipinjam oleh: " + nama);
    }

    public void randomBook(Scanner sc, Member user) {
        Random rand = new Random();
        Book b = books.get(rand.nextInt(books.size()));

        System.out.println("\nRekomendasi Buku Untuk Kamu:");
        System.out.println(b.title + " | " + b.status);

        System.out.println("1. Booking Buku");
        System.out.println("2. Kembali");
        System.out.print("Pilih: ");
        int opsi = sc.nextInt();
        sc.nextLine();

        if (opsi == 1) {
            if (user.jumlahPinjam >= 2) {
                System.out.println("Maksimal pinjam 2 buku!");
                return;
            }

            if (b.status.equals("tersedia")) {
                prosesPinjam(sc, user, b);
            } else {
                System.out.println("Buku sedang tidak tersedia.");
            }
        } else {
            System.out.println("Kembali ke menu...");
        }
    }

    public void pengembalian(Scanner sc, Member user) {
        List<Borrowing> aktif = new ArrayList<>();

        for (Borrowing b : history) {
            if (b.status.equals("sedang dipinjam")) {
                aktif.add(b);
            }
        }

        if (aktif.isEmpty()) {
            System.out.println("Tidak ada buku dipinjam");
            return;
        }

        System.out.println("\nBuku dipinjam:");
        for (int i = 0; i < aktif.size(); i++) {
            System.out.println((i + 1) + ". " + aktif.get(i).book.title);
        }

        System.out.print("Pilih buku: ");
        int pilih = sc.nextInt();

        if (pilih < 1 || pilih > aktif.size()) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        Borrowing br = aktif.get(pilih - 1);
        br.status = "sudah dikembalikan";
        br.book.status = "tersedia";

        user.jumlahPinjam--;

        System.out.println("Buku berhasil dikembalikan!");
    }

    public void history() {
        if (history.isEmpty()) {
            System.out.println("History masih kosong");
            return;
        }

        System.out.println("\nHistory:");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " +
                    history.get(i).book.title + " | " +
                    history.get(i).status);
        }
    }

    // TAMBAHAN
    public void dataUser(Member user) {
        System.out.println("\nData Diri User:");
        System.out.println("Nama   : " + user.getNama());
        System.out.println("Telp   : " + user.getTelp());
        System.out.println("Alamat : " + user.getAlamat());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Library lib = new Library();
        lib.initBooks();

        Member user = new Member("User1");

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Booking");
            System.out.println("2. Pengembalian");
            System.out.println("3. History");
            System.out.println("4. Data Diri User");
            System.out.println("5. Random Book Suggestion"); // TAMBAHAN
            System.out.println("6. Exit"); // TAMBAHAN

            System.out.print("Pilih menu: ");
            int pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    lib.booking(sc, user);
                    break;
                case 2:
                    lib.pengembalian(sc, user);
                    break;
                case 3:
                    lib.history();
                    break;
                case 4:
                    lib.dataUser(user);
                    break;
                case 5:
                    lib.randomBook(sc, user);
                    break;
                case 6:
                    System.out.println("Program selesai");
                    return;
                default:
                    System.out.println("Pilihan tidak valid");
            }
        }
    }
}