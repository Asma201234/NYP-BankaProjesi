package com.bank.app.accounts;

public class YatirimHesabi extends BankaHesabi{// BankaHesabi sınıfından miras alınarak sınıfı
    private String hesapTuru;

    public YatirimHesabi(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Yatırım";
    }
    public void paraEkle(double miktar){// geçersiz miktar olup olmadığını kontrol eder
        if(miktar <= 0){
            System.out.println("Hata! tekrar deneyin");
        }
        else {
        	setBakiye(getBakiye() + miktar);
            System.out.println("Para başarıyla eklendi");
        }
    }
    public void paraCek(double miktar){
        if (miktar <= 0 || miktar > getBakiye()){// geçersiz miktar olup olmadığını kontrol eder
            System.out.println("Hata!Geçersiz miktar");
        }
    
        else {
            setBakiye(getBakiye()-miktar);// mevcut bakiyeyi alıp miktar ekler
            System.out.println("Para başarıla çekildi. Kalan bakiye:"+ getBakiye());
        }
    }

    public String getHesapTuru() { //Getter ve setter metotları
        return hesapTuru;
    }

    public void setHesapTuru(String hesapTuru) {
        this.hesapTuru = hesapTuru;
    }

    @Override
    public String toString() { //Nesnenin tüm bilgilerini döndürür
        return "YatirimHesabi{" +
                "hesapTürü='" + hesapTuru + '\'' +
                super.toString() +'}';
    }
}
