package com.bank.app.accounts;

import java.util.Random;
//Rastgele sayı üretmek için Random sınıfını import ettik
public class BankaHesabi {
    private String iban;
    private double bakiye;

    public BankaHesabi( double bakiye) {//Bakiye paramitre olan bir constructor
        final Random random = new Random();
        this.iban = "TR"+random.nextInt(1000000, 900000000);
        this.bakiye = bakiye;

    }
    //Getter ve setter metotları
    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public double getBakiye() {
        return bakiye;
    }

    public void setBakiye(double bakiye) {
        this.bakiye = bakiye;
    }

    @Override
    public String toString() { //Nesnenin tüm bilgilerini döndürür
        return "BankaHesabi{" +
                "iban='" + iban + '\'' +
                ", bakiye=" + bakiye +
                "}";
    }
}
