package com.bank.app.people;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;

import java.util.ArrayList;
import java.util.Random;

public class Musteri extends Kisi{
    private String musteriNumarasi;
     //Müşteriye ait hesap ve kart listeleri
    private ArrayList<BankaHesabi> hesaplar;
    private ArrayList<KrediKarti> krediKartlari;

    public Musteri(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        Random random = new Random();
        this.musteriNumarasi = "M"+random.nextInt(1, 1000);
        
      // Yeni müşteri oluşturulduğunda listeleri hazırlar
        this.hesaplar = new ArrayList<>();
        this.krediKartlari = new ArrayList<>();
    }

    public String getMusteriNumarasi() {
        return musteriNumarasi;
    }

    public void setMusteriNumarasi(String musteriNumarasi) {
        this.musteriNumarasi = musteriNumarasi;
    }
 
    public void hesapEkle(String hesapTuru){// Kullanıcının seçimine göre yeni banka hesabı açar
        if(hesapTuru.equalsIgnoreCase("vadesiz")){
        	hesaplar.add(new VadesizHesap(0)); 
            System.out.println("yeni bir vadesiz hesap açıldı");
            
        }else if (hesapTuru.equalsIgnoreCase("yatirim")){
        	hesaplar.add(new YatirimHesabi(0));// Yatırım hesabı oluşturur ve müşterinin hesap listesine ekler
            System.out.println("yeni bir yatırım hesap açıldı");
            
        }else{
            System.out.println("Girdiğiniz hesap türü sistemimizde bulunmad");
        }
    }
    //hesap silme için
    public void hesapSil(BankaHesabi hesap){
        if (hesap.getBakiye() > 0) {// Hesabın içinde para olup olmadığını kontrol eder
            System.out.println("Bakiyesi olan hesap silinmez! Lütfen parayı çekiniz");
        }else{
            hesaplar.remove(hesap);// Seçilen hesabı müşterinin hesap listesinden tamamen siler
            System.out.println("Hesap başarıyla silindi");
        } 
    }
    // yeni bir kredi kartı oluşturulma
    public void krediKartEkle(double limit){
    	krediKartlari.add(new KrediKarti(limit, 0));// Yeni bir kredi kartı oluşturur ve müşterinin kart listesine ekler        
        System.out.println("Kredi kartı oluşturuldu");
    }
    //kredi kartı silme için
    
    public void krediKartSil(KrediKarti kart){
    	
        if (kart.getGuncelBorc() == 0){// Sadece borcu bitmiş kartların silinmesine izin verir
            krediKartlari.remove(kart);
            System.out.println("Kredi kartı silindi");
        }
          else  {
            System.out.println("Lütfen kartı silmadan önce borcunuz ödeyin");
            }
      }
    //Getter ve setter metotları
    public ArrayList<KrediKarti> getKrediKartlari() {
        return krediKartlari;
    }

    public void setKrediKartlari(ArrayList<KrediKarti> krediKartlari) {
        this.krediKartlari = krediKartlari;
    }

    public ArrayList<BankaHesabi> getHesaplar() {
        return hesaplar;
    }

    public void setHesaplar(ArrayList<BankaHesabi> hesaplar) {
        this.hesaplar = hesaplar;
    }
    
    
    @Override
    public String toString() {//Nesnenin tüm bilgilerini döndürür
        return "Müsteri{" +
                "müsteriNumarasi='" + musteriNumarasi + '\'' +
                ", hesaplar=" + hesaplar +
                ", krediKartlari=" + krediKartlari +","+
                    super.toString() +
                '}';
    }
}
