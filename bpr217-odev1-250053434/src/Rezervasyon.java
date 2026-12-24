public class Rezervasyon {
    private Misafir misafir;
    private Oda oda;
    private int kisiSayisi;
    private int geceSayisi;

    public Rezervasyon(Misafir misafir, Oda oda, int kisiSayisi, int geceSayisi) {
        if (misafir == null) {
            throw new IllegalArgumentException("Misafir bilgisi null olamaz.");
        }
        if (oda == null) {
            throw new IllegalArgumentException("Oda bilgisi null olamaz.");
        }
        if (kisiSayisi < 1 || kisiSayisi > oda.getKapasite()) {
            throw new IllegalArgumentException("Kişi sayısı 1 ile oda kapasitesi (" + oda.getKapasite() + ") arasında olmalıdır: " + kisiSayisi);
        }
        if (geceSayisi < 1 || geceSayisi > 30) {
            throw new IllegalArgumentException("Gece sayısı 1 ile 30 arasında olmalıdır: " + geceSayisi);
        }

        this.misafir = misafir;
        this.oda = oda;
        this.kisiSayisi = kisiSayisi;
        this.geceSayisi = geceSayisi;
    }

    public Misafir getMisafir() {
        return misafir;
    }

    public Oda getOda() {
        return oda;
    }

    public int getKisiSayisi() {
        return kisiSayisi;
    }

    public int getGeceSayisi() {
        return geceSayisi;
    }

    public double toplamUcret() {
        double hamUcret = oda.getGeceFiyati() * geceSayisi;
        if (geceSayisi >= 7) {
            return hamUcret * 0.90;
        }
        return hamUcret;
    }

    public void ozetYazdir() {
        System.out.printf("Misafir: %-20s | Oda No: %d | Gece: %2d | Toplam Ücret: %.2f TL%n",
                misafir.tamAd(), oda.getOdaNumarasi(), geceSayisi, toplamUcret());
    }
}
