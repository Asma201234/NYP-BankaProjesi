package com.bank.app.cards;

import java.util.Random;

public class KrediKarti { //Banka kredi kartı bilgilerini ve limitlerini yöneten sınıf
    private String kartNumarasi;
    private double limit;
    private double guncelBorc;
    private double kullanabilirLimit;

    public KrediKarti(double limit, double guncelBorc) {
        Random random = new Random();
        this.kartNumarasi = "K"+random.nextInt(1000, 90000000); //rastgele kart numarası oluşturur
        this.limit = limit;
        this.guncelBorc = guncelBorc;
        this.kullanabilirLimit = limit - guncelBorc;
    }
    //Getter ve setter metotları
    public String getKartNumarasi() {
        return kartNumarasi;
    }

    public void setKartNumarasi(String kartNumarasi) {
        this.kartNumarasi = kartNumarasi;
    }
    
    public double getLimit() {
        return limit;
    }

    public void setLimit(double limit) {
        this.limit = limit;
    }

    public double getGuncelBorc() {
        return guncelBorc;
    }

    public void setGuncelBorc(double guncelBorc) {
        this.guncelBorc = guncelBorc;
    }

    public double getKullanabilirLimit() {
        return kullanabilirLimit;
    }

    public void setKullanabilirLimit(double kullanabilirLimit) {
        this.kullanabilirLimit = kullanabilirLimit;
    }

    @Override
    public String toString() {//Nesnenin tüm bilgilerini döndürür
        return "KrediKarti{" +
                "kartNumarasi='" + kartNumarasi + '\'' +
                ", limit=" + limit +
                ", guncelBorc=" + guncelBorc +
                ", kullanabilirLimit=" + kullanabilirLimit +
                '}';
    }
}
