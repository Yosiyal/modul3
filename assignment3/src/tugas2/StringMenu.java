package tugas2;

import java.util.Scanner;

public class StringMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama Anda : ");
        String nama = input.nextLine();

        System.out.println("----------------------------");
        System.out.println("String anda : " + nama);
        System.out.println("1. charAt");
        System.out.println("2. length");
        System.out.println("3. substring(n)");
        System.out.println("4. substring(m,n)");
        System.out.println("5. contains");
        System.out.println("6. concat");
        System.out.println("7. replace");
        System.out.println("8. split");
        System.out.println("9. lowerCase");
        System.out.println("10. upperCase");
        System.out.print("Pilih menu : ");
        int pilihan = input.nextInt();
        input.nextLine(); // hapus newline dari buffer

        System.out.println();

        switch (pilihan) {
            case 1:
                System.out.println("Pilih menu : 1");
                System.out.println("-----charAt-----");
                System.out.println("Nama : " + nama);
                System.out.print("Input : ");
                int index = input.nextInt();
                if (index >= 0 && index < nama.length()) {
                    System.out.println("Hasil : " + nama.charAt(index));
                } else {
                    System.out.println("Index tidak valid! Panjang string hanya " + nama.length());
                }
                break;

            case 2:
                System.out.println("Pilih menu : 2");
                System.out.println("-----length-----");
                System.out.println("Nama : " + nama);
                System.out.println("Input : " + nama.length());
                System.out.println("Hasil : " + nama.length());
                break;

            case 3:
                System.out.println("Pilih menu : 3");
                System.out.println("-----substring(n)-----");
                System.out.println("Nama : " + nama);
                System.out.print("Input : ");
                int n = input.nextInt();
                if (n >= 0 && n < nama.length()) {
                    System.out.println("Hasil : " + nama.substring(n));
                } else {
                    System.out.println("Index tidak valid!");
                }
                break;

            case 4:
                System.out.println("Pilih menu : 4");
                System.out.println("-----substring(m,n)-----");
                System.out.println("Nama : " + nama);
                System.out.print("Input mulai : ");
                int m = input.nextInt();
                System.out.print("Input akhir : ");
                int n2 = input.nextInt();
                if (m >= 0 && n2 <= nama.length() && m < n2) {
                    System.out.println("Hasil : " + nama.substring(m, n2));
                } else {
                    System.out.println("Rentang index tidak valid!");
                }
                break;

            case 5:
                System.out.println("Pilih menu : 5");
                System.out.println("-----contains-----");
                System.out.println("Nama : " + nama);
                System.out.print("Input : ");
                String kata = input.nextLine();
                System.out.println("Hasil : " + nama.contains(kata));
                break;

            case 6:
                System.out.println("Pilih menu : 6");
                System.out.println("-----concat-----");
                System.out.println("Nama : " + nama);
                System.out.print("Input : ");
                String tambahan = input.nextLine();
                System.out.println("Hasil : " + nama.concat(tambahan));
                break;

            case 7:
                System.out.println("Pilih menu : 7");
                System.out.println("-----replace-----");
                System.out.println("Nama : " + nama);
                System.out.print("Input kata yang diganti : ");
                String target = input.nextLine();
                System.out.print("Input kata pengganti : ");
                String ganti = input.nextLine();
                System.out.println("Hasil : " + nama.replace(target, ganti));
                break;

            case 8:
                System.out.println("Pilih menu : 8");
                System.out.println("-----split-----");
                System.out.println("Nama : " + nama);
                System.out.print("Input : ");
                String pemisah = input.nextLine();
                String[] hasilSplit = nama.split(pemisah);
                for (String h : hasilSplit) {
                    System.out.println("Hasil : " + h);
                }
                break;

            case 9:
                System.out.println("Pilih menu : 9");
                System.out.println("-----lowerCase-----");
                System.out.println("Nama : " + nama);
                System.out.println("Hasil : " + nama.toLowerCase());
                break;

            case 10:
                System.out.println("Pilih menu : 10");
                System.out.println("-----upperCase-----");
                System.out.println("Nama : " + nama);
                System.out.println("Hasil : " + nama.toUpperCase());
                break;

            default:
                System.out.println("Pilihan tidak valid!");
        }

        input.close();
    }
}
