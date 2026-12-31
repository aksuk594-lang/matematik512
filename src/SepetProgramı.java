import java.util.Scanner;

public class SepetProgramı {
	static void menuYaz() {
		System.out.println("1-Listele 2-Toplam tutar 3-En ucuz 0-Çıkış");
		System.out.println("Geçersiz seçim.");
	}
	static void fiyatlariListele(double[]dizi) {
		for(int i = 0; i<dizi.length;i++) {
			System.out.println((i + 1)+ ".urun:" +dizi[i]+ "TL");		
	}
}
static double toplamBul(double[]dizi) {
	double toplam = 0;
	for(int i = 0;i<dizi.length;i++) {
		toplam = toplam + dizi[i];
	}
	return toplam;
}
static double enUcuzuBul(double[]dizi) {
	double enUcuz = dizi[0];
	for(int i = 1; i<dizi.length; i++) {
		if(dizi[i] < enUcuz) {
			enUcuz = dizi[i];
		}
	}
	return enUcuz;

}


	public static void main(String[] args) {
		Scanner giriş = new Scanner(System.in);
		double[] fiyatlar = {30,45,68,38.25,46.9,60};
		int secim;
		do {
			menuYaz();
			secim = giriş.nextInt();
			if (secim ==1) {
				fiyatlariListele(fiyatlar);
			}else if(secim ==2) {
				System.out.println("Toplam tutar:"+toplamBul(fiyatlar)+"TL");
			}else if(secim == 3) {
				System.out.println("En ucuz ürün:" + enUcuzuBul(fiyatlar)+ "TL");
			}else if(secim != 0) {
				System.out.println("Geçersiz seçim.");
			}
		}while(secim!=0);
		System.out.println("Program bitti");
	}
		
	}
	


