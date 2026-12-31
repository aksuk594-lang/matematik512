import java.util.Scanner;



public class StokProgramı {
	static void menuYaz(){
		System.out.println("1-Listele 2-Toplam Stok 3-Kritik Stok 0-Çıkış ");
		System.out.print("Seçiminiz:");
	}
	static void listele(int []dizi) {
		for(int i = 0;i<dizi.length;i++) {
			System.out.println((i + 1) + ".ürün stoğu:" + dizi[i]+ " adet var.");
			}
		}
	static int toplamStok(int[] dizi) {
		int toplam = 0;
		for(int i = 0;i<dizi.length;i++) {
			toplam = toplam+dizi[i];
		}
		return toplam;
	}
	static int kritikstokSayısı(int[]dizi) {
		int sayac = 0;
		for(int i = 0;i<dizi.length;i++) {
			if(dizi[i]<10) {
				sayac++;
			}
		}
		return sayac;
	}
		
	

	public static void main(String[] args) {
		Scanner giriş = new Scanner(System.in);
		int []stoklar={20,  30,  25,  38,  15, 40};
		int seçim;
		do {
			menuYaz();
			seçim = giriş.nextInt();
			if(seçim ==1) {
				listele(stoklar);
			}else if(seçim == 2) {
				System.out.println("Toplam stok:" + toplamStok(stoklar));
			}else if(seçim == 3) {
				System.out.println("Kritik stoktaki ürün sayısı:"+kritikstokSayısı(stoklar));
			}else if(seçim!= 0) {
				System.out.println("Geçersiz seçim.");
			}
			
		}while (seçim != 0);
		System.out.println("Program bitti.");

	}
	

}
