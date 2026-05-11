import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.cards.KrediKarti;
import com.bank.app.people.Musteri;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);

        Musteri musteri = null; // Uygulama başlangıcında müşteri boş olarak tanımlar 
        int s ; // seçmek için
        do{
           
            System.out.println("--BANKAYA HOŞGELDİNİZ--");

            System.out.println("\n Hangi İşlem Yapmak İstiyorsunuz?");
            System.out.println("1- Muüşteri oluşturma");
            System.out.println("2- Hesap açma");
            System.out.println("3- Hesapa Para yatırma");
            System.out.println("4- Hesaplar Arasında Para transferi"); 
            System.out.println("5- Kredi kartı Tanımlama");
            System.out.println("6- Kredi karti borcu ödeme"); 
            System.out.println("7- Hesap sil");
            System.out.println("8- Çıkış..");
            System.out.print("Seciminiz: ");
            s = input.nextInt();

            switch (s){
                case 1:// Yeni bir müşteri oluşturmak içn
                    input.nextLine();
                    System.out.print("Ad: ");
                    String ad = input.nextLine();
                    System.out.print("Soyad: ");
                    String soyad = input.nextLine();
                    System.out.print("Email: ");
                    String email = input.nextLine();
                    System.out.print("Telefon numarasi: ");
                    int telefonNumarasi = input.nextInt();
                    musteri = new Musteri(ad, soyad, email, telefonNumarasi);
                    System.out.println("Müsteri Başarıla oluşturuldu.");
                    System.out.println(musteri);
                    break;
                case 2: //Yeni bir hesap açmak için
                    if (musteri == null) { // önce bir müşteri yoksa uyarı gösterilir
                        System.out.println("Müşteri Oluşturmanız Gerekir!");
                        break;
                    }
                    else{ //müşteri varsa hesap açılabilir
                        System.out.println("Hesap Seçiniz:");
                        System.out.println("1- Vadesiz hesap");
                        System.out.println("2- Yatırım hesap");
                        int hesapTuru = input.nextInt();
                        if (hesapTuru == 1) {
                            musteri.hesapEkle("vadesiz");
                        }else if (hesapTuru == 2) {
                            musteri.hesapEkle("yatırım");
                        }else{
                            System.out.println("Tekrarden Deneyin");
                        }
                        break;
                    }
                case 3:// bir müşteri veya hesapları yoksa uyarı gösterilir
                    if(musteri == null || musteri.getHesaplar().isEmpty()){
                        System.out.println("Müşteri Oluşturmanız Gerekir!");
                        break;
                    }
                    System.out.println("Lütfen Hesap Seçiniz:"); // mevcut olan hesapları göstermek için
                    for (int i = 0; i < musteri.getHesaplar().size(); i++) {
                        System.out.println((i+1)+"- "+musteri.getHesaplar().get(i));
                    }
                    int hesapSecimi = input.nextInt();
                    if (hesapSecimi < 1 || hesapSecimi > musteri.getHesaplar().size()) {
                        System.out.println("Tekrarden Deneyin!");
                        break;
                    }
                    System.out.print("Yatirmak istediginiz miktar: ");
                    double miktar = input.nextDouble();
                    BankaHesabi secilenHesap =musteri.getHesaplar().get(hesapSecimi-1);
                    double newBakiye = secilenHesap.getBakiye() + miktar;
                    secilenHesap.setBakiye(newBakiye); //Hesap bakiyesini günceller
                    System.out.println("Para Başarıyla yatırıldı");
                    break;

                case 4:  
                        if(musteri == null || musteri.getHesaplar().size() < 2){ //Terensfer için yeterli hesap olup olmadığını 
                        	                                                      //kontrol eder
                        	                                                       
                            System.out.println("En az iki hesap olusturmanız gerekir!");
                            break;
                        }
                            System.out.println("Lütfen Trensferinin Yapılacağı Hesabı Seiçniz:");
                            for (int i = 0; i < musteri.getHesaplar().size(); i++) { // Hesapları göstermek için
                                System.out.println((i+1)+"- "+musteri.getHesaplar().get(i));
                            }
                            int gonderenHesapSecimi = input.nextInt();
                            if (gonderenHesapSecimi < 1 || gonderenHesapSecimi > musteri.getHesaplar().size()) {// Transfer işlemini başlatır
                            	                                                                                //ve bakiyeleri günceller
                                System.out.println("Tekrarden Deneyin!");
                                break;
                            }
                            System.out.println("Lütfen Trensferin Yapılacağı Hesabı Seiçniz: ");
                            for (int i = 0; i < musteri.getHesaplar().size(); i++) {
                                if (i != gonderenHesapSecimi-1) {
                                    System.out.println((i+1)+"- "+musteri.getHesaplar().get(i));
                                }
                            }
                            int aliciHesapSecimi = input.nextInt(); 
                            //Alıcı hesabın geçerli olup olmadığını kontrol eder
                            if (aliciHesapSecimi < 1 || aliciHesapSecimi > musteri.getHesaplar().size() || aliciHesapSecimi == gonderenHesapSecimi) {
                                System.out.println("Tekrarden Deneyin!");
                            }
                            System.out.print("Transfer Edelecek miktarı giriniz: ");
                            double transferMiktar = input.nextDouble();
                            BankaHesabi gonderenHesap = musteri.getHesaplar().get(gonderenHesapSecimi-1);
                            BankaHesabi aliciHesap = musteri.getHesaplar().get(aliciHesapSecimi-1);
                            if(gonderenHesap ==aliciHesap ) {// Kaynak ve hedef hesabın aynı olup olmadığını kontrol eder
                            	 System.out.println("Kaynak ve hedef hesap aynı olamazdır!");
                                 break;}
                            if (gonderenHesap.getBakiye() < transferMiktar) {
                            	 System.out.println(" Girdiğiniz Miktar Bakiyenizden Daha Fazladır! ");
                            }
                            else {// Transfer işlemini gerçekleştirir ve bakiyeleri günceller
                                double newGonderenBakiye = gonderenHesap.getBakiye() - transferMiktar;
                                gonderenHesap.setBakiye(newGonderenBakiye);
                                aliciHesap.setBakiye(aliciHesap.getBakiye()+transferMiktar);
                                System.out.println("Transfer başarıyla Tamamlandı ");
                            }
                    break;
                case  5:// Kredi kartı ekleme işleme
                    if(musteri == null){
                        System.out.println("Müşteri Oluşturmanız Gerekir!");
                        break;
                    }
                    System.out.print("Kredi karti limiti: ");
                    double limit = input.nextDouble();
                    musteri.krediKartEkle(limit);
                    break;
                case 6:
                    if(musteri == null ){// müşteri olup olmadığını kontrol eder
                        System.out.println("Müşteri Oluşturmanız Gerekir!");
                        break;
                    }
                    if(musteri.getKrediKartlari().isEmpty()) {// kredi kartı olup olmadığını kontrol eder
                    	 System.out.println("Tanımlı bir kredi kartı bulunmadı");
                    	 break;
                    }
                    System.out.println("Kredi kartina borc ödeyecek hesabı seçiniz: ");
                    for (int i = 0; i < musteri.getKrediKartlari().size(); i++) {
                        System.out.println((i+1)+"- "+musteri.getKrediKartlari().get(i));
                    }
                    int kartSecimi = input.nextInt();
                 // Kullanıcının geçersiz bir kart numarası girip girmediğini kontrol eder
                    if (kartSecimi < 1 || kartSecimi > musteri.getKrediKartlari().size()) {
                        System.out.println("Tekrarden Deneyin!");
                        break;
                    }
                    KrediKarti secilenKart = musteri.getKrediKartlari().get(kartSecimi-1);
                    System.out.print("Lütfen borç ödenecek kredi kartını seçiniz:");
                    double odemeMiktar = input.nextDouble();
                    if (odemeMiktar <= 0){ // geçersiz bir miktar uyarısı
                        System.out.println("Tekrarden Deneyin!");
                    }
                    else if (secilenKart.getGuncelBorc() < odemeMiktar) {
                    //Ödenmek istenen miktarın mevcut borçtan fazla olup olmadığını kontrol eder
                        System.out.println("ödenecek mikta borçtan fazla olamaz!");
                    }
                    else{ //Ödeme yapılabilecek uygun hesabı arama işlemi
                        BankaHesabi odemeHesabi = null;
                        for (BankaHesabi hesap : musteri.getHesaplar()) {
                            if (hesap.getBakiye() >= odemeMiktar) {
                                odemeHesabi = hesap;
                                break;
                            }
                        }
                        if (odemeHesabi == null) {
                            System.out.println("Yetersiz bakiye!!");
                        }
                        else{   
                        	((VadesizHesap) odemeHesabi).krediKartiBorcOdeme(secilenKart, odemeMiktar);
                            System.out.println(" Borcu Ödemesi Başarılı ");
                        }
                    }
                    break;
                    
                case 7:// Hesap siımek için
                    if(musteri == null){
                        System.out.println("Müşteri Oluşturmanız Gerekir!");
                        break;
                    }
                    if(musteri.getHesaplar().isEmpty()) {// bir hesap yoksa uyarı verir
                    	 System.out.println("Selenecek hesap bulunmadı");
                    	 break;
                    }
                    System.out.println("Silmek istediğiniz hesabı saçaniz: ");
                    for (int i = 0; i < musteri.getHesaplar().size(); i++) {
                        System.out.println((i+1)+"- "+musteri.getHesaplar().get(i));
                    }
                    int silinecekHesapSecim = input.nextInt();
                    // Kullanıcının listeden geçerli bir hesap seçip seçmediğini kontrol eder
                    if (silinecekHesapSecim < 1 || silinecekHesapSecim > musteri.getHesaplar().size()) {
                        System.out.println("Lütfen tekrar deneyin!");
                        break;
                    }
                    BankaHesabi silinecekHesap = musteri.getHesaplar().get(silinecekHesapSecim-1);// Silinmek istenen hesap nesnesini listeden getirir
                    musteri.hesapSil(silinecekHesap);// Belirlenen hesabı müşterinin hesap listesinden tamamen siler
                    break;
                
                case 8:// Çıkış yapmak için
                    System.out.println("İyi Günler..");
                    break;
                default:
                    System.out.println("Hatalı seçim yaptınız, lütfen tekaradan deneyin!");
            }
        }while (s != 8);

    
    }
}