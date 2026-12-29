import java.util.Scanner;

public class SıcaklıkTakibi {
	static void menuYaz() {
		System.out.println("1-listele 2-ortalama 3-sicak gün sayısı 0-çıkış");
		System.out.print("Seçiminiz:");
	}
	static void listele(int[]dizi) {
		for(int i = 1;i<dizi.length;i++) {
			System.out.println((i + 1)+"gün:" + dizi[i]+"derece");
		}
	}
	static double ortalamaBul(int[]dizi) {
		int toplam = 0;
		for(int i = 0;i<dizi.length;i++) {
			toplam = toplam+dizi[i];
		}
		return (double)toplam/dizi.length;
	}
	static int sicakGünSayisi(int [] dizi) {
		int sayac = 0;
		for (int i = 0;i<dizi.length;i++) {
			if (dizi[i]>25) {
		}
	}
		return sayac;
	}

	public static void main(String[] args) {
		Scanner giris = new Scanner(System.in);
		int [] sicakliklar = {22,28,30,15,27,14,19};
		int secim;
		do{
			menuYaz();
			secim = giris.nextInt();
			if(secim == 1) {
				listele(sicakliklar);
			}else if(secim ==2) {
				System.out.println("Ortalama sıcaklık:"+ ortalamaBul(sicakliklar));
			}else if(secim == 3) {
				System.out.println("25 derece üstü gün sayısı:" + sicakGünSayisi(sicakliklar));
			}else if(secim != 0) {
				System.out.println("Geçersiz seçim.");
			}
		}while(secim !=0);
		System.out.println("Program bitti.");
		}

}
