package labaKurs;

public class Islem {

        public static double bolmeYap(double sayi1, double sayi2) throws Odev9 {
            if (sayi2 == 0) {
                throw new Odev9 ("Sıfıra bölme işlemi hatası");
            }
            return sayi1 / sayi2;
        }
    }

