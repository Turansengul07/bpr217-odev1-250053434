public class Misafir {
    private String ad;
    private String soyad;
    private String telefon;

    public Misafir(String ad, String soyad, String telefon) {
        if (ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("Misafir adı boş olamaz.");
        }
        if (soyad == null || soyad.isBlank()) {
            throw new IllegalArgumentException("Misafir soyadı boş olamaz.");
        }
        telefonDogrula(telefon);

        this.ad = ad.trim();
        this.soyad = soyad.trim();
        this.telefon = telefon;
    }

    private void telefonDogrula(String telefon) {
        if (telefon == null || (telefon.length() != 10 && telefon.length() != 11)) {
            throw new IllegalArgumentException("Telefon numarası 10 veya 11 haneli olmalıdır: " + telefon);
        }
        for (int i = 0; i < telefon.length(); i++) {
            char karakter = telefon.charAt(i);
            if (karakter < '0' || karakter > '9') {
                throw new IllegalArgumentException("Telefon numarası yalnızca rakamlardan oluşmalıdır: " + telefon);
            }
        }
    }

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        telefonDogrula(telefon);
        this.telefon = telefon;
    }

    public String tamAd() {
        return ad + " " + soyad;
    }
}
