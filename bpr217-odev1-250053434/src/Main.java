public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 1 | Turan Şengül | 250053434");

        // 2. En az 3 oda, 2 misafir ve 3 rezervasyon oluştur
        Oda odaTek = new Oda(101, "Tek", 1, 1200.0);
        Oda odaCift = new Oda(205, "Çift", 2, 2000.0);
        Oda odaAile = new Oda(310, "Aile", 4, 3200.0);

        System.out.println("\n--- Otel Odaları ---");
        odaTek.bilgiYazdir();
        odaCift.bilgiYazdir();
        odaAile.bilgiYazdir();

        Misafir birinciMisafir = new Misafir("Ahmet", "Yılmaz", "05321234567");
        Misafir ikinciMisafir = new Misafir("Ayşe", "Demir", "5449876543");

        // 3. İki farklı rezervasyon aynı oda nesnesini (odaCift) kullansın
        Rezervasyon ilkRezervasyon = new Rezervasyon(birinciMisafir, odaCift, 2, 3);
        Rezervasyon uzunRezervasyon = new Rezervasyon(ikinciMisafir, odaCift, 2, 7);
        Rezervasyon aileRezervasyonu = new Rezervasyon(birinciMisafir, odaAile, 4, 4);

        System.out.println("\n--- Fiyat Güncellemesi Öncesi Rezervasyonlar ---");
        ilkRezervasyon.ozetYazdir();
        uzunRezervasyon.ozetYazdir();
        aileRezervasyonu.ozetYazdir();

        // Aynı odanın fiyatını %15 artır
        odaCift.fiyatGuncelle(15.0);
        System.out.println("\n--- Oda 205 Fiyatı %15 Artırıldıktan Sonra ---");
        odaCift.bilgiYazdir();
        ilkRezervasyon.ozetYazdir();
        uzunRezervasyon.ozetYazdir();

        // Telefon güncelleme testi
        ikinciMisafir.setTelefon("05551112233");
        System.out.println("\nGüncellenen telefon: " + ikinciMisafir.tamAd() + " -> " + ikinciMisafir.getTelefon());

        // 4. Geçersiz değer denemeleri (rapor için yorum satırını tek tek açıp çalıştırın)
        // Misafir hataliTelefonMisafir = new Misafir("Mehmet", "Kaya", "053212345678");
        // Rezervasyon kapasiteAsanRezervasyon = new Rezervasyon(birinciMisafir, odaTek, 3, 2);
    }
}
