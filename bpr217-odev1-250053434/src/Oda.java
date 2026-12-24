public class Oda {
    private final int odaNumarasi;
    private String odaTipi;
    private int kapasite;
    private double geceFiyati;

    public Oda(int odaNumarasi, String odaTipi, int kapasite, double geceFiyati) {
        if (odaNumarasi < 100 || odaNumarasi > 999) {
            throw new IllegalArgumentException("Oda numarası 100 ile 999 arasında olmalıdır: " + odaNumarasi);
        }
        if (odaTipi == null || (!odaTipi.equals("Tek") && !odaTipi.equals("Çift") && !odaTipi.equals("Aile"))) {
            throw new IllegalArgumentException("Oda tipi yalnızca 'Tek', 'Çift' veya 'Aile' olabilir: " + odaTipi);
        }
        if (kapasite < 1 || kapasite > 6) {
            throw new IllegalArgumentException("Oda kapasitesi 1 ile 6 arasında olmalıdır: " + kapasite);
        }
        if (geceFiyati <= 0) {
            throw new IllegalArgumentException("Gece fiyatı sıfırdan büyük olmalıdır: " + geceFiyati);
        }

        this.odaNumarasi = odaNumarasi;
        this.odaTipi = odaTipi;
        this.kapasite = kapasite;
        this.geceFiyati = geceFiyati;
    }

    public int getOdaNumarasi() {
        return odaNumarasi;
    }

    public String getOdaTipi() {
        return odaTipi;
    }

    public int getKapasite() {
        return kapasite;
    }

    public double getGeceFiyati() {
        return geceFiyati;
    }

    public void fiyatGuncelle(double yuzde) {
        double yeniFiyat = this.geceFiyati * (1.0 + yuzde / 100.0);
        if (yeniFiyat <= 0) {
            throw new IllegalArgumentException("Güncellenen fiyat sıfır veya negatif olamaz: " + yeniFiyat);
        }
        this.geceFiyati = yeniFiyat;
    }

    public void bilgiYazdir() {
        System.out.printf("Oda No: %d | Tip: %-5s | Kapasite: %d kişi | Gece Fiyatı: %.2f TL%n",
                odaNumarasi, odaTipi, kapasite, geceFiyati);
    }
}
