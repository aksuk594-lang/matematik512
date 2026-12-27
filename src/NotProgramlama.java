import java.util.Scanner;

public class NotProgramlama {
	static void menuYaz() {
		System.out.println("1-listele 2-ortalama 3-En yüksek 0-Cikis");
		
		System.out.print("Seçiminiz:");
	}
	static void listele(int[] dizi) {
		for (int i = 0;i< dizi.length;i++) {
			System.out.println((i + 1) + ".öğrenci:" + dizi[i]);
		}
	}
	static double ortalamaBul(int[]dizi) {
		int toplam = 0;
		for(int i = 0;i<dizi.length;i++) {
			toplam = toplam + dizi[i];
		}
		return (double) toplam / dizi.length;
	}
	static int enYüksekBul(int []dizi) {
		int enYüksek = dizi[0];
		for(int i = 1; i<dizi.length;i++) {
			if(dizi[i] > enYüksek) {
				enYüksek = dizi[i];
				
			}
		}
		return enYüksek;
	}

	public static void main(String[] args) {
		Scanner giris = new Scanner(System.in);
		int[] notlar = {50,60,80,90,40,70};
		int secim;
		do {
			menuYaz();
			secim = giris.nextInt();
			if(secim ==1) {
				listele(notlar);
			}else if(secim == 2) {
				System.out.println("Ortalam:" + ortalamaBul(notlar));
			}else if (secim == 3) {
				System.out.println("En yüksek:" + enYüksekBul(notlar));
			}else if (secim !=0) {
				System.out.println("Geçersiz secim.");
			}
		}while (secim !=0);
		System.out.println("Program bitti.");
	}
	

}
