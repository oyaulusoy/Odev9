package labaKurs;

public class Bolme {
        public static void main(String[] args) {
            try {
                double sonuc = Islem.bolmeYap(5, 0);
                System.out.println("Bölme sonucu: " + sonuc);
            } catch (Odev9 e) {
                System.out.println("Hata yakalandı: " + e.getMessage());
            }
            finally {
                System.out.println("test sonuç getirme adımı başarılı");
            }
        }
    }

