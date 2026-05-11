package com.bank.app.people;
import java.util.Random;
import java.util.ArrayList;

public class BankaPersoneli extends Kisi {// Kisi sınıfından miras alan Banka Personeli sınıfı
    private String personelId;
    private ArrayList<Musteri> musteriler;// Personelin sorumlu olduğu müşteri listesi

    public BankaPersoneli(String ad, String soyad, String email, int telefonNumarasi) {// Üst sınıfın (Kisi) bilgilerini gönderir
        super(ad, soyad, email, telefonNumarasi);
        Random random = new Random();
        this.personelId = "P"+random.nextInt(1, 1000);// P harfiyle başlayan rastgele personel ID oluşturur
        this.musteriler = new ArrayList<>();// Müşteri listesini bellekte oluşturur
    }
     //Getter ve setter metotları
    public String getPersonelId() {
        return personelId;
    }

    public void setPersonelId(String personelId) {
        this.personelId = personelId;
    }

    @Override
    public String toString() {//Nesnenin tüm bilgilerini döndürür
        return "BankaPersoneli{" +
                "personelId='" + personelId + '\'' +
                ", ad='" + getAd() + '\'' +
                ", soyad='" + getSoyad() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", telefonNumarasi=" + getTelefonNumarasi() +
                '}';
    }
}
