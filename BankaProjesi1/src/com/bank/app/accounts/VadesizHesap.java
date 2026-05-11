package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;

public class VadesizHesap extends BankaHesabi{// BankaHesabi sınıfından miras alan sınıfı
    private String hesapTuru;

    public VadesizHesap(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Vadesiz";
    }
    
    public void paraTransferi(BankaHesabi aliciHesap , BankaHesabi gonderenHesap , double miktar ){// Başka hesaba para transferi
        if(miktar <= 0){
            System.out.println("Transfer başarısız");
        }
        else if (this.getBakiye() < miktar) {//Bakiye kontrolü
            System.out.println("Yetersiz bakiye!");
        }
        else {// Gönderenden düşer, alıcıya ekler
            double newBakiye = this.getBakiye() - miktar;
            this.setBakiye(newBakiye);
            aliciHesap.setBakiye(aliciHesap.getBakiye()+miktar);
            System.out.println("Transfer başarılı. Gönderen hesap yeni bakiyesi: " + this.getBakiye());
        }
    }
    public void krediKartiBorcOdeme(KrediKarti kart ,double miktar){// Kredi kartı borç ödeme işlemi
        if(miktar <= 0){
            System.out.println("Lütfen tekrar deneyin!");
        }
        else if (getBakiye() < miktar) {
            System.out.println("Yetersiz bakiye!!");
        }
        else if (kart.getGuncelBorc() < miktar) {
            System.out.println("Ödenecek miktar kart borcundan fazla!");
        }
        else{// Bakiyeyi düşer ve kart limitlerini günceller
        	  this.setBakiye(this.getBakiye()-miktar);
        	  kart.setGuncelBorc(kart.getGuncelBorc()-miktar);
        	  kart.setKullanabilirLimit(kart.getKullanabilirLimit()+miktar);
        	  System.out.println("Börc Ödemesi başarılı ");
        }
    }
    //Getter ve setter metotları

    public String getHesapTuru() {
        return hesapTuru;
    }

    public void setHesapTuru(String hesapTuru) {
        this.hesapTuru = hesapTuru;
    }

    @Override
    public String toString() {//Nesnenin tüm bilgilerini döndürür
        return "VadesizHesap{" +
                "hesapTuru='" + hesapTuru + '\'' +
                '}' + super.toString();
    }
}
