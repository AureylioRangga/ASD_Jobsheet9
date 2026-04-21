public class StackSurat07 {
    Surat07[] stack;
    int size;
    int top;

    public StackSurat07(int size) {
        this.size = size;
        stack = new Surat07[size];
        top = -1;
    }

    public boolean isFull() {
        return top == size - 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void push(Surat07 surat) {
        if (!isFull()) {
            top++;
            stack[top] = surat;
        } else {
            System.out.println("Stack penuh! Tidak bisa menambahkan surat lagi.");
        }
    }

    public Surat07 pop() {
        if (!isEmpty()) {
            Surat07 s = stack[top];
            top--;
            return s;
        } else {
            System.out.println("Stack kosong! Tidak ada surat untuk diproses.");
            return null;
        }
    }

    public Surat07 peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.println("Stack kosong! Tidak ada surat.");
            return null;
        }
    }

    public boolean cariSurat(String namaMahasiswa) {
        for (int i = 0; i <= top; i++) {
            if (stack[i].namaMahasiswa.equalsIgnoreCase(namaMahasiswa)) {
                return true;
            }
        }
        return false;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Belum ada surat.");
            return;
        }
        System.out.println("ID Surat\tNama\t\tKelas\tJenis Izin\tDurasi");
        for (int i = top; i >= 0; i--) {
            String jenis = (stack[i].jenisIzin == 'S') ? "Sakit" : "Izin";
            System.out.println(stack[i].idSurat + "\t\t" + stack[i].namaMahasiswa +
                "\t\t" + stack[i].kelas + "\t" + jenis + "\t\t" + stack[i].durasi + " hari");
        }
    }
}